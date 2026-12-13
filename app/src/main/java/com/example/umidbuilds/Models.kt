package com.example.umidbuilds

enum class PropertyType(val label: String) {
    HOME("Uy"),
    VILLA("Villa"),
    APARTMENT("Kvartira")
}

data class Listing(
    val id: Int,
    val title: String,
    val price: String,
    val location: String,
    val type: PropertyType,
    val rooms: Int,
    val area: Int,
    val extra: String,
    val description: String,
    val phone: String,
    val rating: Int,
    val style: Int
)

// Namuna ma’lumotlar. Haqiqiy e’lonlar bilan almashtiring.
val sampleListings = listOf(
    Listing(
        1, "Zamonaviy villa", "230 565 $", "Toshkent, Yunusobod tumani", PropertyType.VILLA,
        5, 320, "Garaj",
        "Ikki qavatli zamonaviy uy: keng hovli, yangi ta’mir va yopiq garaj. Maktab va bozor yaqin.",
        "+998 90 123 45 67", 4, 0
    ),
    Listing(
        2, "Hovuzli villa", "185 000 $", "Toshkent, Mirzo Ulug’bek tumani", PropertyType.VILLA,
        4, 280, "Hovuz",
        "Ochiq terrasa va hovuzli chiroyli uy. Tinch hudud, ko’kalamzor hovli.",
        "+998 91 765 43 21", 5, 1
    ),
    Listing(
        3, "Shinam uy", "98 500 $", "Samarqand, Registon yaqinida", PropertyType.HOME,
        4, 150, "Hovli",
        "Markazga yaqin, ixcham va shinam uy. Barcha kommunikatsiyalar bor.",
        "+998 93 555 12 34", 4, 0
    ),
    Listing(
        4, "Yangi kvartira", "62 000 $", "Toshkent, Chilonzor tumani", PropertyType.APARTMENT,
        3, 85, "9-qavat",
        "Yangi qurilgan uyda 3 xonali kvartira. Ta’mirlangan, metro yaqin.",
        "+998 94 222 33 44", 4, 2
    ),
    Listing(
        5, "Oilaviy uy", "120 000 $", "Buxoro, markaz", PropertyType.HOME,
        5, 200, "Bog’",
        "Katta bog’li oilaviy uy. Tinch mahalla, maktab va bog’cha yaqinida.",
        "+998 97 800 90 10", 5, 1
    ),
    Listing(
        6, "Zamonaviy kvartira", "75 000 $", "Toshkent, Shayxontohur tumani", PropertyType.APARTMENT,
        2, 64, "Lift",
        "Markazdagi zamonaviy 2 xonali kvartira. Lift, xavfsiz hovli va to’xtash joyi bor.",
        "+998 88 333 44 55", 3, 2
    )
)
