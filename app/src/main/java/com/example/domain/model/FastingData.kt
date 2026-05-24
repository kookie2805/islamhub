package com.example.domain.model

data class FastingItem(
    val id: Int,
    val name: String,
    val dateText: String,
    val description: String,
    val reward: String,
    val status: String // "Mendatang" or "Sunnah"
)

object FastingData {
    val list = listOf(
        FastingItem(
            1,
            "Puasa Senin & Kamis",
            "Setiap hari Senin & Kamis",
            "Fasting on Mondays and Thursdays is highly recommended by the Prophet SAW, as deeds of servants are presented to Allah on these days.",
            "Pintu surga Ar-Rayyan terbuka bagi yang berpuasa dan amal diangkat pada hari tersebut.",
            "Rutin"
        ),
        FastingItem(
            2,
            "Puasa Ayyamul Bidh",
            "Setiap tgl 13, 14, 15 Hijriyah (Pertengahan Bulan)",
            "Voluntary fasting during the middle three days of every lunar month when the moon is full.",
            "Pahala puasa sepanjang tahun jika rutin dilaksanakan tiap bulannya.",
            "Bulanan"
        ),
        FastingItem(
            3,
            "Puasa Enam Hari Syawal",
            "Bulan Syawal (Setelah Idul Fitri)",
            "Six sunnah fasting days that can be completed consecutively or separately throughout the month of Shawwal.",
            "Mendapat pahala berpuasa selama satu tahun penuh.",
            "Tahunan"
        ),
        FastingItem(
            4,
            "Puasa Hari Arafah",
            "9 Dzulhijjah",
            "Voluntary fast for those not performing Hajj, observed during the day pilgrim stand on Mount Arafat.",
            "Menggugurkan dosa satu tahun yang lalu dan satu tahun yang akan datang.",
            "Tahunan"
        ),
        FastingItem(
            5,
            "Puasa Hari Asyura",
            "10 Muharram",
            "Fasting the tenth day of Muharram, commemorating Allah saving Moses and the children of Israel.",
            "Menghapus dosa satu tahun yang telah berlalu.",
            "Tahunan"
        )
    )
}
