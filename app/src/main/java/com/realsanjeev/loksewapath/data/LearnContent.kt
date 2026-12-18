package com.realsanjeev.loksewapath.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class LearnSyllabus(
    val exam: String,
    val post: String,
    val approvedDate: String,
    val papers: List<LearnPaper>,
) {
    fun findPaper(paperId: String): LearnPaper? = papers.firstOrNull { it.id == paperId }

    fun findUnit(paperId: String, unitId: String): UnitLocation? {
        val paper = findPaper(paperId) ?: return null
        paper.sections.forEach { section ->
            section.units.firstOrNull { it.id == unitId }?.let { unit ->
                return UnitLocation(paper = paper, section = section, unit = unit)
            }
        }
        return null
    }
}

data class LearnPaper(
    val id: String,
    val title: String,
    val marks: Int,
    val duration: String,
    val sections: List<LearnSection>,
)

data class LearnSection(
    val id: String,
    val title: String,
    val type: String,
    val units: List<LearnUnit>,
)

data class LearnUnit(
    val id: String,
    val title: String,
    val marks: Int?,
    val mcqs: Int?,
    val topics: List<String>,
)

data class UnitLocation(
    val paper: LearnPaper,
    val section: LearnSection,
    val unit: LearnUnit,
)

data class QuestionContent(
    val id: String,
    val type: String,
    val marks: Int,
    val paperId: String,
    val unitIds: List<String>,
    val prompt: String,
    val points: List<ModelAnswerPoint>,
    val rubric: List<RubricCriterion>,
    val markingNotes: String,
    val source: String,
    val reviewStatus: String,
    val legacy: Boolean,
)

data class ModelAnswerPoint(
    val heading: String,
    val text: String,
)

data class RubricCriterion(
    val label: String,
    val max: Int,
)

data class LegacyPaper(
    val id: String,
    val title: String,
    val yearBs: String,
    val paper: String,
    val legacy: Boolean,
    val patternVersion: String,
    val status: String,
    val durationMinutes: Int,
    val totalMarks: Int,
    val source: String,
    val sourceUrl: String,
    val notes: String,
    val sections: List<LegacyPaperSection>,
)

data class LegacyPaperSection(
    val id: String,
    val title: String,
    val type: String,
    val questionCount: Int,
    val marksEach: Int?,
    val questionRefs: List<PaperQuestionRef>,
)

data class PaperQuestionRef(
    val questionId: String,
    val number: Int,
    val marks: Int,
)

class LearnContent(
    val syllabus: LearnSyllabus,
    val questions: List<QuestionContent>,
    val papers: List<LegacyPaper>,
) {
    fun questionsFor(paperId: String, unitId: String): List<QuestionContent> {
        val key = "$paperId:$unitId"
        return questions.filter { key in it.unitIds }
    }

    fun hasQuestions(paperId: String, unitId: String): Boolean =
        questionsFor(paperId, unitId).isNotEmpty()

    fun findPaperRecord(paperId: String): LegacyPaper? =
        papers.firstOrNull { it.id == paperId }
}

object LearnContentLoader {
    private const val SYLLABUS_ASSET = "ntc-level7/syllabus.json"
    private const val QUESTIONS_ASSET = "ntc-level7/questions.json"
    private const val PAPERS_ASSET = "ntc-level7/papers.json"

    fun load(context: Context): LearnContent {
        val syllabus = parseSyllabus(readAsset(context, SYLLABUS_ASSET))
        val questions = parseQuestions(readAsset(context, QUESTIONS_ASSET))
        val papers = parsePapers(readAsset(context, PAPERS_ASSET))
        return LearnContent(syllabus = syllabus, questions = questions, papers = papers)
    }

    private fun readAsset(context: Context, path: String): String =
        context.assets.open(path).readBytes().toString(Charsets.UTF_8)

    private fun parseSyllabus(raw: String): LearnSyllabus {
        val root = JSONObject(raw)
        val papers = root.getJSONArray("papers").objects().map { paperJson ->
            val sections = paperJson.getJSONArray("sections").objects().map { sectionJson ->
                val units = sectionJson.getJSONArray("units").objects().map { unitJson ->
                    LearnUnit(
                        id = unitJson.getString("id"),
                        title = unitJson.getString("title"),
                        marks = unitJson.optionalInt("marks"),
                        mcqs = unitJson.optionalInt("mcqs"),
                        topics = unitJson.getJSONArray("topics").strings(),
                    )
                }
                LearnSection(
                    id = sectionJson.getString("id"),
                    title = sectionJson.getString("title"),
                    type = sectionJson.optString("type"),
                    units = units,
                )
            }
            LearnPaper(
                id = paperJson.getString("id"),
                title = paperJson.getString("title"),
                marks = paperJson.optInt("marks"),
                duration = paperJson.optString("duration"),
                sections = sections,
            )
        }
        return LearnSyllabus(
            exam = root.optString("exam"),
            post = root.optString("post"),
            approvedDate = root.optString("approved_date_bs"),
            papers = papers,
        )
    }

    private fun parseQuestions(raw: String): List<QuestionContent> {
        val root = JSONObject(raw)
        return root.getJSONArray("items").objects().map { item ->
            val points = item.optJSONArray("points")?.objects().orEmpty().map { point ->
                ModelAnswerPoint(
                    heading = point.optString("heading"),
                    text = point.optString("text"),
                )
            }
            val rubric = item.optJSONArray("rubric")?.objects().orEmpty().map { criterion ->
                RubricCriterion(
                    label = criterion.optString("label"),
                    max = criterion.optInt("max", 1),
                )
            }
            QuestionContent(
                id = item.getString("id"),
                type = item.optString("type"),
                marks = item.optInt("marks"),
                paperId = item.optString("paperId"),
                unitIds = item.optJSONArray("unitIds")?.strings().orEmpty(),
                prompt = item.optString("prompt"),
                points = points,
                rubric = rubric,
                markingNotes = item.optString("markingNotes"),
                source = item.optString("source"),
                reviewStatus = item.optString("reviewStatus"),
                legacy = item.optBoolean("legacy", false),
            )
        }
    }

    private fun parsePapers(raw: String): List<LegacyPaper> {
        val root = JSONObject(raw)
        return root.getJSONArray("items").objects().map { paper ->
            val sections = paper.optJSONArray("sections")?.objects().orEmpty().map { section ->
                val refs = section.optJSONArray("questionRefs")?.objects().orEmpty().map { ref ->
                    PaperQuestionRef(
                        questionId = ref.optString("questionId"),
                        number = ref.optInt("number"),
                        marks = ref.optInt("marks"),
                    )
                }
                LegacyPaperSection(
                    id = section.optString("id"),
                    title = section.optString("title"),
                    type = section.optString("type"),
                    questionCount = section.optInt("questionCount"),
                    marksEach = section.optionalInt("marksEach"),
                    questionRefs = refs,
                )
            }
            LegacyPaper(
                id = paper.getString("id"),
                title = paper.optString("title"),
                yearBs = paper.optString("yearBs"),
                paper = paper.optString("paper"),
                legacy = paper.optBoolean("legacy", false),
                patternVersion = paper.optString("patternVersion"),
                status = paper.optString("status"),
                durationMinutes = paper.optInt("durationMinutes"),
                totalMarks = paper.optInt("totalMarks"),
                source = paper.optString("source"),
                sourceUrl = paper.optString("sourceUrl"),
                notes = paper.optString("notes"),
                sections = sections,
            )
        }
    }

    private fun JSONArray.objects(): List<JSONObject> =
        (0 until length()).map { getJSONObject(it) }

    private fun JSONArray.strings(): List<String> =
        (0 until length()).map { getString(it) }

    private fun JSONObject.optionalInt(name: String): Int? =
        if (has(name) && !isNull(name)) optInt(name) else null
}
