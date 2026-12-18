package com.realsanjeev.loksewapath.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Core light tokens
val Paper = Color(0xFFF3EFE5)
val Paper2 = Color(0xFFEAE2D3)
val Surface = Color(0xFFFFFCF4)
val Ink = Color(0xFF17212B)
val Ink2 = Color(0xFF3D4A56)
val Muted = Color(0xFF5E6A76)
val Line = Color(0xFFDED6C6)
val LineSoft = Color(0xFFECE5D8)
val Brand = Color(0xFFAE2337)
val BrandDeep = Color(0xFF86172A)
val BrandSoft = Color(0xFFF7E4E5)
val BrandInk = Color(0xFF7C1427)
val Gold = Color(0xFFB4862F)
val GoldInk = Color(0xFF74531A)
val GoldSoft = Color(0xFFF2E7CE)
val Green = Color(0xFF2C6B50)
val GreenSoft = Color(0xFFDFEDE5)
val Red = Color(0xFFB42318)
val RedSoft = Color(0xFFFBE9E7)
val Blue = Color(0xFF2B5F7E)
val BlueSoft = Color(0xFFE4EEF4)
val Hero = Color(0xFF17212B)
val Hero2 = Color(0xFF0D141C)
val HeroInk = Color(0xFFFCF7EC)
val HeroMuted = Color(0xFFC4BEB2)

// Core night tokens
val NightPaper = Color(0xFF11171D)
val NightPaper2 = Color(0xFF1B242D)
val NightSurface = Color(0xFF171F27)
val NightInk = Color(0xFFF2ECDF)
val NightInk2 = Color(0xFFCBD3D8)
val NightMuted = Color(0xFF96A3AD)
val NightLine = Color(0xFF2B3742)
val NightLineSoft = Color(0xFF242F39)
val NightBrand = Color(0xFFF06F80)
val NightBrandDeep = Color(0xFFFF8D9B)
val NightBrandSoft = Color(0xFF3A1F27)
val NightBrandInk = Color(0xFFFFB4BE)
val NightGold = Color(0xFFE3B968)
val NightGoldInk = Color(0xFFE7C17C)
val NightGoldSoft = Color(0xFF332B1B)
val NightGreen = Color(0xFF7AC6A5)
val NightGreenSoft = Color(0xFF193129)
val NightRed = Color(0xFFFF8A80)
val NightRedSoft = Color(0xFF3B211E)
val NightBlue = Color(0xFF8EC5E2)
val NightBlueSoft = Color(0xFF1B2E3A)
val NightHero = Color(0xFF080E14)
val NightHero2 = Color(0xFF14202A)
val NightHeroInk = Color(0xFFF8F1E2)
val NightHeroMuted = Color(0xFFAEB8BF)

@Immutable
data class LokSewaColors(
    val paper: Color,
    val paper2: Color,
    val surface: Color,
    val ink: Color,
    val ink2: Color,
    val muted: Color,
    val line: Color,
    val lineSoft: Color,
    val brand: Color,
    val brandDeep: Color,
    val brandSoft: Color,
    val brandInk: Color,
    val gold: Color,
    val goldInk: Color,
    val goldSoft: Color,
    val green: Color,
    val greenSoft: Color,
    val red: Color,
    val redSoft: Color,
    val blue: Color,
    val blueSoft: Color,
    val hero: Color,
    val hero2: Color,
    val heroInk: Color,
    val heroMuted: Color,
)

val LightLokSewaColors = LokSewaColors(
    paper = Paper,
    paper2 = Paper2,
    surface = Surface,
    ink = Ink,
    ink2 = Ink2,
    muted = Muted,
    line = Line,
    lineSoft = LineSoft,
    brand = Brand,
    brandDeep = BrandDeep,
    brandSoft = BrandSoft,
    brandInk = BrandInk,
    gold = Gold,
    goldInk = GoldInk,
    goldSoft = GoldSoft,
    green = Green,
    greenSoft = GreenSoft,
    red = Red,
    redSoft = RedSoft,
    blue = Blue,
    blueSoft = BlueSoft,
    hero = Hero,
    hero2 = Hero2,
    heroInk = HeroInk,
    heroMuted = HeroMuted,
)

val DarkLokSewaColors = LokSewaColors(
    paper = NightPaper,
    paper2 = NightPaper2,
    surface = NightSurface,
    ink = NightInk,
    ink2 = NightInk2,
    muted = NightMuted,
    line = NightLine,
    lineSoft = NightLineSoft,
    brand = NightBrand,
    brandDeep = NightBrandDeep,
    brandSoft = NightBrandSoft,
    brandInk = NightBrandInk,
    gold = NightGold,
    goldInk = NightGoldInk,
    goldSoft = NightGoldSoft,
    green = NightGreen,
    greenSoft = NightGreenSoft,
    red = NightRed,
    redSoft = NightRedSoft,
    blue = NightBlue,
    blueSoft = NightBlueSoft,
    hero = NightHero,
    hero2 = NightHero2,
    heroInk = NightHeroInk,
    heroMuted = NightHeroMuted,
)

val LocalLokSewaColors = staticCompositionLocalOf { LightLokSewaColors }
