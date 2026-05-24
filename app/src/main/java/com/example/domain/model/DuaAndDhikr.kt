package com.example.domain.model

data class Dua(
    val id: Int,
    val title: String,
    val category: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val reference: String = ""
)

data class DhikrItem(
    val id: Int,
    val text: String,
    val transliteration: String,
    val translation: String,
    val target: Int
)

object IslamicSupplications {
    val dailyDuas = listOf(
        Dua(
            1, 
            "Doa Bangun Tidur", 
            "Harian", 
            "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", 
            "Alhamdu lillahil-ladzi ahyana ba'da ma amatana wa ilaihin-nusyur", 
            "Segala puji bagi Allah yang telah menghidupkan kami setelah menidurkan kami, dan hanya kepada-Nya kami kembali.",
            "HR. Bukhari & Muslim"
        ),
        Dua(
            2, 
            "Doa Sebelum Tidur", 
            "Harian", 
            "بِاسْمِكَ اللَّهُمَّ أَحْيَا وَأَمُوتُ", 
            "Bismika allahumma ahya wa amut", 
            "Dengan nama-Mu ya Allah aku hidup dan aku mati.",
            "HR. Bukhari"
        ),
        Dua(
            3, 
            "Doa Sebelum Makan", 
            "Makanan", 
            "اللَّهُمَّ بَارِكْ لَنَا فِيمَا رَزَقْتَنَا وَقِنَا عَذَابَ النَّارِ", 
            "Allahumma barik lana fima razaqtana waqina 'azaban-nar", 
            "Ya Allah berkatilah rezeki yang Engkau berikan kepada kami, dan peliharalah kami dari siksa api neraka.",
            "HR. Al-Muwatta"
        ),
        Dua(
            4, 
            "Doa Setelah Makan", 
            "Makanan", 
            "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ", 
            "Alhamdu lillahil-ladzi ath'amana wa saqana wa ja'alana muslimin", 
            "Segala puji bagi Allah yang telah memberi kami makan dan minum, serta menjadikan kami golongan orang-orang muslim.",
            "HR. Abu Dawud"
        ),
        Dua(
            5, 
            "Doa Masuk Masjid", 
            "Masjid", 
            "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ", 
            "Allahummaf-tah lii abwaaba rahmatik", 
            "Ya Allah, bukakanlah bagiku pintu-pintu rahmat-Mu.",
            "HR. Muslim"
        ),
        Dua(
            6, 
            "Doa Keluar Masjid", 
            "Masjid", 
            "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ", 
            "Allahumma innii as'aluka min fadlik", 
            "Ya Allah, sesungguhnya aku memohon keutamaan dari-Mu.",
            "HR. Muslim"
        ),
        Dua(
            7, 
            "Doa Keluar Rumah", 
            "Perjalanan", 
            "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ", 
            "Bismillahi tawakkaltu 'alallahi laa hawla wa laa quwwata illa billah", 
            "Dengan nama Allah, aku berserah diri kepada Allah, tiada daya dan upaya melainkan dengan pertolongan Allah.",
            "HR. Abu Dawud & Tirmidzi"
        ),
        Dua(
            8, 
            "Doa Masuk Rumah", 
            "Perjalanan", 
            "بِسْمِ اللَّهِ وَلَجْنَا، وَبِسْمِ اللَّهِ خَرَجْنَا، وَعَلَى رَبِّنَا تَوَكَّلْنَا", 
            "Bismillahi walajnaa, wa bismillahi kharajnaa, wa 'alaa Rabbinaa tawakkalnaa", 
            "Dengan nama Allah kami masuk (rumah), dengan nama Allah kami keluar (darinya), dan kepada Tuhan kami, kami berserah diri.",
            "HR. Abu Dawud"
        )
    )

    val morningDhikr = listOf(
        DhikrItem(
            1,
            "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ (آيَةُ الْكُرْسِيِّ)",
            "A'uzu billahi minasy-syaitanir-rajim (Ayat Kursi)",
            "Aku berlindung kepada Allah dari godaan setan yang terkutuk (Membaca Ayat Kursi). Siapa yang membacanya di pagi hari akan dilindungi dari jin hingga petang.",
            1
        ),
        DhikrItem(
            2,
            "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ",
            "Asbahna wa asbahal-mulku lillah, wal-hamdu lillah, la ilaha illallahu wahdahu la syarika lah",
            "Kami memasuki pagi hari dan kerajaan hanya milik Allah, segala puji bagi Allah. Tidak ada tuhan yang berhak disembah selain Allah, Yang Maha Esa, tiada sekutu bagi-Nya.",
            1
        ),
        DhikrItem(
            3,
            "سُبْحَانَ اللهِ وَبِحَمْدِهِ عَدَدَ خَلْقِهِ، وَرِضَا نَفْسِهِ، وَزِنَةَ عَرْشِهِ، وَمِدَادَ كَلِمَاتِهِ",
            "Subhanallahi wa bihamdih, 'adada khalqih, wa rida nafsih, wa zinata 'arsyih, wa midada kalimatih",
            "Maha Suci Allah, aku memuji-Nya sebanyak bilangan makhluk-Nya, sejauh keridhaan-Nya, seberat timbangan 'Arasy-Nya, dan sebanyak tinta kalimat-Nya.",
            3
        ),
        DhikrItem(
            4,
            "يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ، أَصْلِحْ لِي شَأْنِي كُلَّهُ وَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ",
            "Ya Hayyu Ya Qayyum, bi-rahmatika astaghis, aslih li sya'ni kullahu wa la takilni ila nafsi tarfata 'ain",
            "Wahai Rabb Yang Maha Hidup, Rabb Yang Maha Berdiri Sendiri, dengan rahmat-Mu aku meminta pertolongan, perbaikilah seluruh urusanku dan janganlah Engkau serahkan aku kepada diriku sendiri walau sekejap mata.",
            1
        )
    )

    val eveningDhikr = listOf(
        DhikrItem(
            1,
            "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ",
            "Amsayna wa amsal-mulku lillah, wal-hamdu lillah, la ilaha illallahu wahdahu la syarika lah",
            "Kami memasuki waktu petang dan kerajaan hanya milik Allah, segala puji bagi Allah. Tidak ada tuhan yang berhak disembah selain Allah, Yang Maha Esa, tiada sekutu bagi-Nya.",
            1
        ),
        DhikrItem(
            2,
            "اللَّهُمَّ بِكَ أَمْسَيْنَا، وَبِكَ أَصْبَحْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ الْمَصِيرُ",
            "Allahumma bika amsayna, wa bika asbahna, wa bika nahya, wa bika namut, wa ilaikal-masir",
            "Ya Allah, dengan-Mu kami memasuki waktu petang dan dengan-Mu kami memasuki waktu pagi, dengan-Mu kami hidup dan dengan-Mu kami mati, dan hanya kepada-Mu kami kembali.",
            1
        ),
        DhikrItem(
            3,
            "بِسْمِ اللهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            "Bismillahillazi la yadurru ma'as-mihi syai'un fil-ardi wa la fis-sama'i wa huwas-sami'ul-'alim",
            "Dengan nama Allah yang bila disebut, segala sesuatu di bumi dan langit tidak akan membahayakan, dan Dia Maha Mendengar lagi Maha Mengetahui.",
            3
        )
    )
}
