package com.example.domain.model

data class Article(
    val id: Int,
    val title: String,
    val category: String, // Akidah, Fiqih, Adab, Sejarah, Motivasi
    val excerpt: String,
    val content: String,
    val author: String = "Redaksi Muslim Daily"
)

object IslamicArticles {
    val list = listOf(
        Article(
            1,
            "Sempurnakan Wudhu agar Sholat Diterima",
            "Fiqih",
            "Wudhu adalah syarat sah sholat paling mendasar. Seringkali kita tergesa-gesa tanpa memperhatikan rukunnya.",
            "Wudhu merupakan kunci utama diterimanya sholat seorang hamba. Rasulullah SAW bersabda, 'Tidak diterima sholat seorang di antara kalian jika ia berhadats hingga ia berwudhu' (HR. Bukhari). Memperhatikan detail seperti membasuh air hingga siku secara merata, menyela jari-jari tangan dan kaki, dan menyempurnakan basuhan wajah adalah rukun penting yang tidak boleh diabaikan. Lakukan wudhu dengan tenang dan tulus mengharap ridha Allah.",
            "Ust. Muhammad Amin"
        ),
        Article(
            2,
            "Pentingnya Menjaga Tauhid di Era Modern",
            "Akidah",
            "Menjaga kesucian iman dari segala bentuk kemusyrikan adalah prioritas utama setiap Muslim.",
            "Tauhid adalah pondasi agama yang paling kokoh. Di tengah kemajuan teknologi dan globalisasi modern, tantangan akidah kian beragam. Mulai dari mempercayai ramalan nasib digital hingga bergantung penuh pada makhluk, hal-hal tersebut perlahan mengikis kemurnian tauhid kita. Mari senantiasa memperbaharui syahadat, memurnikan ibadah hanya untuk Allah, serta bertawakal penuh kepada-Nya dalam setiap sendi kehidupan.",
            "Dr. Alawi Rahman"
        ),
        Article(
            3,
            "Adab Berbicara dan Menjaga Lisan",
            "Adab",
            "Lisan bisa menjadi sebab masuk surga, namun sebaliknya juga bisa menggelincirkan ke neraka.",
            "Rasulullah SAW bersabda: 'Barangsiapa yang beriman kepada Allah dan hari akhir, hendaklah ia berkata baik atau diam.' (HR. Bukhari). Menjaga lisan di era sosial media berarti juga menjaga ketikan kita dari ghibah, fitnah dan perkataan kasar. Menghargai lawan bicara, tidak memotong pembicaraan, dan selalu memverifikasi info (tabayyun) adalah adab fundamental bertutur kata islami.",
            "Ustazah Khadijah Siregar"
        ),
        Article(
            4,
            "Meneladani Akhlak Mulia Rasulullah SAW",
            "Sejarah",
            "Mengenal kepribadian sempurna Nabi Muhammad SAW sebagai rahmat bagi semesta alam.",
            "Nabi Muhammad SAW dilahirkan membawa misi penyempurnaan akhlak bagi manusia. Beliau adalah teladan dalam kejujuran (Al-Amin), kasih sayang kepada keluarga, keadilan terhadap musuh, hingga kepeduliannya pada fakir miskin. Mempelajari sirah nabawiyah membantu kita mengaplikasikan ajaran beliau di kehidupan sehari-hari.",
            "K.H. Fakhruddin"
        ),
        Article(
            5,
            "Membangun Konsistensi dalam Beribadah",
            "Motivasi",
            "Kiat menjaga keistiqomahan ibadah harian meskipun di tengah kesibukan duniawi.",
            "Ibadah yang paling dicintai Allah adalah yang berkelanjutan (istiqomah) walaupun porsinya sedikit. Mulailah menetapkan resolusi ibadah harian yang realistis, seperti sholat dhuha 2 rakaat setiap pagi atau membaca Al-Qur'an 1 lembar setelah sholat fardhu. Sukses spiritual diraih dengan kedisiplinan harian yang istiqomah.",
            "Ahmad Fauzy, M.Psi"
        )
    )
}
