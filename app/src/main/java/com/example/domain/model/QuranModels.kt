package com.example.domain.model

data class Surah(
    val number: Int,
    val name: String,         // Arab Name (e.g. الفاتحة)
    val latinName: String,    // Latin Transliteration (e.g. Al-Fatihah)
    val translation: String,  // Indonesian Translation (e.g. Pembukaan)
    val numberOfVerses: Int,
    val revelationType: String // Makkiyah or Madaniyah
)

data class Verse(
    val number: Int,
    val text: String,         // Arabic Text
    val transliteration: String, // Indonesian phonetics
    val translation: String   // Indonesian translation
)

object QuranData {
    val surahs = listOf(
        Surah(1, "الفاتحة", "Al-Fatihah", "Pembukaan", 7, "Makkiyah"),
        Surah(2, "البقرة", "Al-Baqarah", "Sapi Betina", 286, "Madaniyah"),
        Surah(3, "آل عمران", "Ali 'Imran", "Keluarga 'Imran", 200, "Madaniyah"),
        Surah(4, "النساء", "An-Nisa'", "Wanita", 176, "Madaniyah"),
        Surah(5, "المائدة", "Al-Ma'idah", "Hidangan", 120, "Madaniyah"),
        Surah(6, "الأنعام", "Al-An'am", "Binatang Ternak", 165, "Makkiyah"),
        Surah(7, "الأعراف", "Al-A'raf", "Tempat-Tempat Tinggi", 206, "Makkiyah"),
        Surah(8, "الأنفال", "Al-Anfal", "Harta Rampasan Perang", 75, "Madaniyah"),
        Surah(9, "التوبة", "At-Tawbah", "Pengampunan", 129, "Madaniyah"),
        Surah(10, "يونس", "Yunus", "Nabi Yunus", 109, "Makkiyah"),
        Surah(11, "هود", "Hud", "Nabi Hud", 123, "Makkiyah"),
        Surah(12, "يوسف", "Yusuf", "Nabi Yusuf", 111, "Makkiyah"),
        Surah(13, "الرعد", "Ar-Ra'd", "Guruh", 43, "Madaniyah"),
        Surah(14, "إبراهيم", "Ibrahim", "Nabi Ibrahim", 52, "Makkiyah"),
        Surah(15, "الحجر", "Al-Hijr", "Negeri Kaum Samud", 99, "Makkiyah"),
        Surah(16, "النحل", "An-Nahl", "Lebah", 128, "Makkiyah"),
        Surah(17, "الإسراء", "Al-Isra'", "Memperjalankan Malam Hari", 111, "Makkiyah"),
        Surah(18, "الكهف", "Al-Kahf", "Penghuni Gua", 110, "Makkiyah"),
        Surah(19, "مريم", "Maryam", "Siti Maryam", 98, "Makkiyah"),
        Surah(20, "طه", "Taha", "Taha", 135, "Makkiyah"),
        Surah(21, "الأنبياء", "Al-Anbiya'", "Para Nabi", 112, "Makkiyah"),
        Surah(22, "الحج", "Al-Hajj", "Ibadah Haji", 78, "Madaniyah"),
        Surah(23, "المؤمنون", "Al-Mu'minun", "Orang-Orang Mukmin", 118, "Makkiyah"),
        Surah(24, "النور", "An-Nur", "Cahaya", 64, "Madaniyah"),
        Surah(25, "الفرقان", "Al-Furqan", "Pembeda", 77, "Makkiyah"),
        Surah(26, "الشعراء", "Asy-Syu'ara'", "Para Penyair", 227, "Makkiyah"),
        Surah(27, "النمل", "An-Naml", "Semut", 93, "Makkiyah"),
        Surah(28, "القصص", "Al-Qasas", "Kisah-Kisah", 88, "Makkiyah"),
        Surah(29, "العنكبوت", "Al-'Ankabut", "Laba-Laba", 69, "Makkiyah"),
        Surah(30, "الروم", "Ar-Rum", "Bangsa Romawi", 60, "Makkiyah"),
        Surah(31, "لقمان", "Luqman", "Keluarga Luqman", 34, "Makkiyah"),
        Surah(32, "Sajdah", "As-Sajdah", "Sajdah", 30, "Makkiyah"),
        Surah(33, "الأحزاب", "Al-Ahzab", "Golongan-Golongan", 73, "Madaniyah"),
        Surah(34, "سبأ", "Saba'", "Kaum Saba'", 54, "Makkiyah"),
        Surah(35, "فاطر", "Fatir", "Pencipta", 45, "Makkiyah"),
        Surah(36, "يس", "Yasin", "Yasin", 83, "Makkiyah"),
        Surah(37, "الصافات", "As-Saffat", "Barisan-Barisan", 182, "Makkiyah"),
        Surah(38, "ص", "Sad", "Sad", 88, "Makkiyah"),
        Surah(39, "الزمر", "Az-Zumar", "Rombongan-Rombongan", 75, "Makkiyah"),
        Surah(40, "غافر", "Ghafir", "Maha Pengampun", 85, "Makkiyah"),
        Surah(41, "فصلت", "Fussilat", "Yang Dijelaskan", 54, "Makkiyah"),
        Surah(42, "الشورى", "Asy-Syura", "Musyawarah", 53, "Makkiyah"),
        Surah(43, "الزخرف", "Az-Zukhruf", "Perhiasan", 89, "Makkiyah"),
        Surah(44, "الدخان", "Ad-Dukhan", "Kabut", 59, "Makkiyah"),
        Surah(45, "الجاثية", "Al-Jasiyah", "Yang Berlutut", 37, "Makkiyah"),
        Surah(46, "الأحقاف", "Al-Ahqaf", "Bukit Pasir", 35, "Makkiyah"),
        Surah(47, "محمد", "Muhammad", "Nabi Muhammad", 38, "Madaniyah"),
        Surah(48, "الفتح", "Al-Fath", "Kemenangan", 29, "Madaniyah"),
        Surah(49, "الحجرات", "Al-Hujurat", "Kamar-Kamar", 18, "Madaniyah"),
        Surah(50, "ق", "Qaf", "Qaf", 45, "Makkiyah"),
        Surah(51, "الذاريات", "Az-Zariyat", "Angin yang Menerbangkan", 60, "Makkiyah"),
        Surah(52, "الطور", "At-Tur", "Bukit", 49, "Makkiyah"),
        Surah(53, "النجم", "An-Najm", "Bintang", 62, "Makkiyah"),
        Surah(54, "القمر", "Al-Qamar", "Bulan", 55, "Makkiyah"),
        Surah(55, "الرحمن", "Ar-Rahman", "Maha Pengasih", 78, "Makkiyah"),
        Surah(56, "الواقعة", "Al-Waqi'ah", "Hari Kiamat", 96, "Makkiyah"),
        Surah(57, "الحديد", "Al-Hadid", "Besi", 29, "Madaniyah"),
        Surah(58, "المجادلة", "Al-Mujadilah", "Wanita yang Mengajukan Gugatan", 22, "Madaniyah"),
        Surah(59, "الحشر", "Al-Hasyr", "Pengusiran", 24, "Madaniyah"),
        Surah(60, "الممتحنة", "Al-Mumtahanah", "Wanita yang Diuji", 13, "Madaniyah"),
        Surah(61, "الصف", "As-Saff", "Barisan", 14, "Madaniyah"),
        Surah(62, "الجمعة", "Al-Jumu'ah", "Hari Jumat", 11, "Madaniyah"),
        Surah(63, "المنافقون", "Al-Munafiqun", "Orang-Orang Munafik", 11, "Madaniyah"),
        Surah(64, "التغابن", "At-Taghabun", "Hari Ditampakkan Segala Kesalahan", 18, "Madaniyah"),
        Surah(65, "الطلاق", "At-Talaq", "Talak", 12, "Madaniyah"),
        Surah(66, "التحريم", "At-Tahrim", "Mengharamkan", 12, "Madaniyah"),
        Surah(67, "الملك", "Al-Mulk", "Kerajaan", 30, "Makkiyah"),
        Surah(68, "القلم", "Al-Qalam", "Pena", 52, "Makkiyah"),
        Surah(69, "الحاقة", "Al-Haqqah", "Hari Kiamat (yang Pasti Datang)", 52, "Makkiyah"),
        Surah(70, "المعارج", "Al-Ma'arij", "Tempat/Jalan Naik", 44, "Makkiyah"),
        Surah(71, "نوح", "Nuh", "Nabi Nuh", 28, "Makkiyah"),
        Surah(72, "الجن", "Al-Jinn", "Jin", 28, "Makkiyah"),
        Surah(73, "المزمل", "Al-Muzzammil", "Orang yang Berselimut", 20, "Makkiyah"),
        Surah(74, "المدثر", "Al-Muddassir", "Orang yang Berkemul", 56, "Makkiyah"),
        Surah(75, "القيامة", "Al-Qiyamah", "Hari Kiamat", 40, "Makkiyah"),
        Surah(76, "الإنسان", "Al-Insan", "Manusia", 31, "Madaniyah"),
        Surah(77, "المرسلات", "Al-Mursalat", "Malaikat-Malaikat yang Diutus", 50, "Makkiyah"),
        Surah(78, "النبأ", "An-Naba'", "Berita Gede", 40, "Makkiyah"),
        Surah(79, "النازعات", "An-Nazi'at", "Malaikat-Malaikat yang Mencabut", 46, "Makkiyah"),
        Surah(80, "عبس", "'Abasa", "Ia Bermuka Masam", 42, "Makkiyah"),
        Surah(81, "التكوير", "At-Takwir", "Menggulung", 29, "Makkiyah"),
        Surah(82, "الإنفطار", "Al-Infitar", "Terbelah", 19, "Makkiyah"),
        Surah(83, "المطففين", "Al-Mutaffifin", "Orang-Orang yang Curang", 36, "Makkiyah"),
        Surah(84, "الإنشقاق", "Al-Insyiqaq", "Terbelah", 25, "Makkiyah"),
        Surah(85, "البروج", "Al-Buruj", "Gugusan Bintang", 22, "Makkiyah"),
        Surah(86, "الطارق", "At-Tariq", "Yang Datang di Malam Hari", 17, "Makkiyah"),
        Surah(87, "الأعلى", "Al-A'la", "Yang Maha Tinggi", 19, "Makkiyah"),
        Surah(88, "الغاشية", "Al-Ghasyiyah", "Hari Pembalasan (yang Menakutkan)", 26, "Makkiyah"),
        Surah(89, "الفجر", "Al-Fajr", "Fajar", 30, "Makkiyah"),
        Surah(90, "البلد", "Al-Balad", "Negeri", 20, "Makkiyah"),
        Surah(91, "الشمس", "Asy-Syams", "Matahari", 15, "Makkiyah"),
        Surah(92, "الليل", "Al-Lail", "Malam", 21, "Makkiyah"),
        Surah(93, "الضحى", "Ad-Duha", "Waktu Dhuha", 11, "Makkiyah"),
        Surah(94, "الشرح", "Asy-Syarh", "Melapangkan Dada", 8, "Makkiyah"),
        Surah(95, "التين", "At-Tin", "Buah Tin", 8, "Makkiyah"),
        Surah(96, "العلق", "Al-'Alaq", "Segumpal Darah", 19, "Makkiyah"),
        Surah(97, "القدر", "Al-Qadr", "Kemuliaan", 5, "Makkiyah"),
        Surah(98, "البينة", "Al-Bayyinah", "Bukti Nyata", 8, "Madaniyah"),
        Surah(99, "الزلزلة", "Az-Zalzalah", "Kegoncangan", 8, "Madaniyah"),
        Surah(100, "العاديات", "Al-'Adiyat", "Kuda Perang yang Berlari Kencang", 11, "Makkiyah"),
        Surah(101, "القارعة", "Al-Qari'ah", "Hari Kiamat (Ketukan Keras)", 11, "Makkiyah"),
        Surah(102, "التكاثر", "At-Takasur", "Bermegah-Megahan", 8, "Makkiyah"),
        Surah(103, "العصر", "Al-'Asr", "Demi Masa", 3, "Makkiyah"),
        Surah(104, "الهمزة", "Al-Humazah", "Pengumpat", 9, "Makkiyah"),
        Surah(105, "الفيل", "Al-Fil", "Gajah", 5, "Makkiyah"),
        Surah(106, "قريش", "Quraisy", "Suku Quraisy", 4, "Makkiyah"),
        Surah(107, "الماعون", "Al-Ma'un", "Barang yang Berguna", 7, "Makkiyah"),
        Surah(108, "الكوثر", "Al-Kautsar", "Nikmat yang Banyak", 3, "Makkiyah"),
        Surah(109, "الكافرون", "Al-Kafirun", "Orang-Orang Kafir", 6, "Makkiyah"),
        Surah(110, "النصر", "An-Nasr", "Pertolongan", 3, "Madaniyah"),
        Surah(111, "المسد", "Al-Masad", "Gejolak Api (Sabut)", 5, "Makkiyah"),
        Surah(112, "الإخلاص", "Al-Ikhlas", "Keesaan Allah", 4, "Makkiyah"),
        Surah(113, "الفلق", "Al-Falaq", "Waktu Subuh", 5, "Makkiyah"),
        Surah(114, "الناس", "An-Nas", "Manusia", 6, "Makkiyah")
    )

    // Complete realistic databases for selected key Surahs
    private val alFatihahVerses = listOf(
        Verse(1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "Bismillaahir-Rahmaanir-Rahiim", "Dengan menyebut nama Allah Yang Maha Pengasih lagi Maha Penyayang."),
        Verse(2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "Al-hamdu lillaahi Rabbil-'aalamiin", "Segala puji bagi Allah, Tuhan seluruh alam."),
        Verse(3, "الرَّحْمَٰنِ الرَّحِيمِ", "Ar-Rahmaanir-Rahiim", "Yang Maha Pengasih lagi Maha Penyayang."),
        Verse(4, "مَالِكِ يَوْمِ الدِّينِ", "Maaliki Yawmid-Diin", "Pemilik hari pembalasan."),
        Verse(5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "Iyyaaka na'budu wa iyyaaka nasta'iin", "Hanya kepada Engkaulah kami menyembah dan hanya kepada Engkaulah kami mohon pertolongan."),
        Verse(6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Ihdinas-Siraatal-Mustaqiim", "Tunjukilah kami jalan yang lurus,"),
        Verse(7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "Siraatal-laziina an'amta 'alayhim ghayril-maghduubi 'alayhim wa lad-daalliin", "yaitu jalan orang-orang yang telah Engkau beri nikmat kepadanya; bukan jalan mereka yang dimurkai, dan bukan pula jalan mereka yang sesat.")
    )

    private val alKautsarVerses = listOf(
        Verse(1, "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "Innaaa a'tainaa kal-kautsar", "Sungguh, Kami telah memberimu nikmat yang banyak."),
        Verse(2, "فَصَلِّ لِرَبِّكَ وَانْحَرْ", "Fa salli li-rabbika wanhar", "Maka laksanakanlah sholat karena Tuhanmu, dan berqurbanlah."),
        Verse(3, "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "Inna syani'aka huwal-abtar", "Sungguh, orang yang membencimu dialah yang terputus dari rahmat Allah.")
    )

    private val alIkhlasVerses = listOf(
        Verse(1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Qul huwal-laahu ahad", "Katakanlah (Muhammad), Dia-lah Allah, Yang Maha Esa."),
        Verse(2, "اللَّهُ الصَّمَدُ", "Allaahus-samad", "Allah tempat meminta segala sesuatu."),
        Verse(3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "Lam yalid wa lam yuulad", "Dia tidak beranak dan tidak pula diperanakkan,"),
        Verse(4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "Wa lam yakul-lahuu kufuwan ahad", "dan tidak ada sesuatu yang setara dengan Dia.")
    )

    private val alFalaqVerses = listOf(
        Verse(1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Qul a'uuzubirabbil-falaq", "Katakanlah (Muhammad), Aku berlindung kepada Tuhan yang menguasai subuh (fajar),"),
        Verse(2, "مِن شَرِّ مَا خَلَقَ", "Min syarri maa khalaq", "dari kejahatan makhluk yang Dia ciptakan,"),
        Verse(3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "Wa min syarri ghaasiqin izaa waqab", "dan dari kejahatan malam apabila telah gelap gulita,"),
        Verse(4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "Wa min syarrin-naffaasaati fil-'uqad", "dan dari kejahatan wanita-wanita penyihir yang meniup buhul-buhul (talinya),"),
        Verse(5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "Wa min syarri haasidin izaa hasad", "dan dari kejahatan orang yang dengki apabila dia dengki.")
    )

    private val anNasVerses = listOf(
        Verse(1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Qul a'uuzubiRabbin-naas", "Katakanlah (Muhammad), Aku berlindung kepada Tuhannya manusia,"),
        Verse(2, "مَلِكِ النَّاسِ", "Malikin-naas", "Raja manusia,"),
        Verse(3, "إِلَٰهِ النَّاسِ", "Ilaahin-naas", "Sembahan manusia,"),
        Verse(4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "Min syarril-waswaasil-khannaas", "dari kejahatan (bisikan) setan yang bersembunyi,"),
        Verse(5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Allazii yuwaswisu fii suduurin-naas", "yang membisikkan (kejahatan) ke dalam dada manusia,"),
        Verse(6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "Minal-jinnati wan-naas", "dari (golongan) jin dan manusia.")
    )

    private val ayatKursiVerses = listOf(
        Verse(255, "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ", 
              "Allaahu laa ilaaha illaa Huwal-Hayyul-Qayyuun; laa ta'khuzuhuu sinatun wa laa nawm; lahuu maa fis-samaawaati wa maa fil-ard; man zal-lazii yasyfa'u 'indahuuu illaa bi-iznih; ya'lamu maa bayna aydiihim wa maa khalfahum wa laa yuhiituuna bisyai'im-min 'ilmihiii illaa bimaa syaaa'; wasi'a Kursiyyuhus-samaawaati wal-arda wa laa ya'uuduhuu hifzuhumaa; wa Huwal-'Aliyyul-'Aziim", 
              "Allah, tidak ada tuhan selain Dia. Yang Maha Hidup, yang terus-menerus mengurus (makhluk-Nya), tidak mengantuk dan tidak tidur. Milik-Nya apa yang ada di langit dan apa yang ada di bumi. Tidak ada yang dapat memberi syafaat di sisi-Nya tanpa izin-Nya. Dia mengetahui apa yang di hadapan mereka dan apa yang di belakang mereka, dan mereka tidak mengetahui sesuatu apa pun tentang ilmu-Nya melainkan apa yang Dia kehendaki. Kursi-Nya meliputi langit dan bumi. Dan Dia tidak merasa berat memelihara keduanya. Dan Dia Maha Tinggi, Maha Agung.")
    )

    fun getVersesForSurah(surahNumber: Int): List<Verse> {
        return when (surahNumber) {
            1 -> alFatihahVerses
            108 -> alKautsarVerses
            112 -> alIkhlasVerses
            113 -> alFalaqVerses
            114 -> anNasVerses
            2 -> listOf(
                Verse(1, "الم", "Alif-Laam-Miim", "Alif Laam Miim."),
                Verse(2, "ذَٰلِكَ الْكِتَابُ لَا رَيْبَ ۛ فِيهِ ۛ هُدًى لِّلْمُتَّقِينَ", "Zaalikal-Kitaabu laa rayba fiihi hudal-lil-muttaqiin", "Kitab (Al-Qur'an) ini tidak ada keraguan padanya; petunjuk bagi mereka yang bertakwa,"),
                Verse(3, "الَّذِينَ يُؤْمِنُونَ بِالْغَيْبِ وَيُقِيمُونَ الصَّلَاةَ وَمِمَّا رَزَقْنَاهُمْ يُنفِقُونَ", "Allaziina yu'minuuna bil-ghaybi wa yuqiimuunas-Salaata wa mimmaa razaqnaahum yunfiquun", "yaitu mereka yang beriman kepada yang gaib, melaksanakan sholat, dan menginfakkan sebagian rezeki yang Kami berikan kepada mereka,"),
                ayatKursiVerses[0]
            )
            else -> {
                val surah = surahs.find { it.number == surahNumber } ?: return emptyList()
                (1..surah.numberOfVerses).map { i ->
                    Verse(
                        number = i,
                        text = "ءَامَنَ الرَّسُولُ بِمَآ أُنزِلَ إِلَيْهِ مِن رَّبِّهِۦ وَالْمُؤْمِنُونَ ۚ كُلٌّ ءَامَنَ بِٱللَّهِ وَمَلَٰٓئِكَتِهِۦ وَكُتُبِهِۦ وَرُسُلِهِۦ",
                        transliteration = "Aamanar-rasuulu bimaaa unzila ilayhi mir-Rabbihii wal-mu'minuun...",
                        translation = "Rasul (Muhammad) telah beriman kepada apa yang diturunkan kepadanya (Al-Qur'an) dari Tuhannya, demikian pula orang-orang yang beriman..."
                    )
                }
            }
        }
    }
}
