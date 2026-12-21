package com.example.data

internal val arabicExtraDialogues: List<SpeakingScenario> = listOf(
    SpeakingScenario(
        id = "ar_conv_qasas_ibrahim",
        language = StudyLanguage.ARABIC,
        categoryBn = "কাসাসুন নাবিয়্যিন",
        titleBn = "গল্পের আলোকে সংলাপ: ইবরাহিম (আ.)-এর সততা",
        subtitleBn = "সহজ প্রশ্নোত্তর ও ফায়েল-মাফউল চর্চা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine(
                id = "ar_qi_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "مَاذَا تَعَلَّمْتَ مِنْ قِصَّةِ إِبْرَاهِيمَ عَلَيْهِ السَّلَامُ؟",
                pronunciationBn = "মাজা তাআল্লামতা মিন কিসসাতি ইবরাহিমা আলাইহিস সালাম?",
                meaningBn = "ইবরাহিম (আ.)-এর কাহিনী থেকে তুমি কী শিখেছ?"
            ),
            DialogueLine(
                id = "ar_qi_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "تَعَلَّمْتُ أَنَّ اللّٰهَ هُوَ الْخَالِقُ وَحْدَهُ وَلَا نَعْبُدُ غَيْرَهُ.",
                pronunciationBn = "তাআল্লামতু আন্নাল্লাহা হুয়াল খালিকু ওয়াহদাহু ওয়া লা না'বুদু গাইরাহু।",
                meaningBn = "আমি শিখেছি যে একমাত্র আল্লাহই সৃষ্টিকর্তা এবং আমরা তাঁকে ছাড়া কারও ইবাদত করি না।"
            ),
            DialogueLine(
                id = "ar_qi_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "أَحْسَنْتَ! كَيْفَ دَعَا إِبْرَاهِيمُ أَبَاهُ إِلَى الْحَقِّ؟",
                pronunciationBn = "আহসানতা! কাইফা দাআ ইবরাহিমু আবাহু ইলাল হাক্কি?",
                meaningBn = "শাবাশ! ইবরাহিম কীভাবে তাঁর বাবাকে সত্যের দিকে ডেকেছিলেন?"
            ),
            DialogueLine(
                id = "ar_qi_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "دَعَاهُ بِاللِّينِ وَالْحِكْمَةِ وَالْأَدَبِ الْجَمِيلِ.",
                pronunciationBn = "দাআহু বিল-লিনি ওয়াল হিকমাতি ওয়াল আদাবিল জামিলি।",
                meaningBn = "তিনি নম্রতা, প্রজ্ঞা ও সুন্দর আচরণের মাধ্যমে তাঁকে ডেকেছিলেন।"
            )
        )
    ),
    SpeakingScenario(
        id = "ar_conv_rawzatul_adab",
        language = StudyLanguage.ARABIC,
        categoryBn = "রওজাতুল আদব",
        titleBn = "সাহিত্যিক সংলাপ: সত্যবাদিতা ও সময়ের মূল্য",
        subtitleBn = "প্রবাদ ও বাগধারা ব্যবহার করে কথা বলা",
        difficulty = Difficulty.ADVANCED,
        lines = listOf(
            DialogueLine(
                id = "ar_ra_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "مَا أَجْمَلَ الْكَلَامَ إِذَا خَرَجَ مِنْ قَلْبٍ صَادِقٍ! مَا رَأْيُكَ؟",
                pronunciationBn = "মা আজমালাল কালামা ইজা খারাজা মিন কালবিন সাদিকিন! মা রা'ইউকা?",
                meaningBn = "কথা কতই না সুন্দর হয় যখন তা সত্যবাদী হৃদয় থেকে আসে! তোমার মত কী?"
            ),
            DialogueLine(
                id = "ar_ra_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "نَعَمْ يَا أُسْتَاذِي، إِنَّ الصِّدْقَ يَهْدِي إِلَى الْبِرِّ وَيَرْفَعُ قَدْرَ الْإِنْسَانِ.",
                pronunciationBn = "নাআম ইয়া উস্তাজি, ইন্নাস সিদকা ইয়াহদি ইলাল বিররি ওয়া ইয়ারফাউ কাদরাল ইনসানি।",
                meaningBn = "জি উস্তাদ, নিশ্চয়ই সত্যবাদিতা কল্যাণের পথ দেখায় এবং মানুষের মর্যাদা বাড়ায়।"
            ),
            DialogueLine(
                id = "ar_ra_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "وَكَيْفَ تَحْفَظُ وَقْتَكَ كُلَّ يَوْمٍ؟",
                pronunciationBn = "ওয়া কাইফা তাহফাযু ওয়াক্তাকা কুল্লা ইয়াওমিন?",
                meaningBn = "এবং তুমি প্রতিদিন কীভাবে তোমার সময় সংরক্ষণ করো?"
            ),
            DialogueLine(
                id = "ar_ra_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "لَا أُؤَخِّرُ عَمَلَ الْيَوْمِ إِلَى الْغَدِ، لِأَنَّ الْوَقْتَ كَالسَّيْفِ.",
                pronunciationBn = "লা উআখখিরু আমালাল ইয়াওমি ইলাল গাদি, লিআন্নাল ওয়াক্তা কাস-সাইফি।",
                meaningBn = "আমি আজকের কাজ আগামীকালের জন্য ফেলে রাখি না, কারণ সময় তরবারির মতো।"
            )
        )
    ),
    SpeakingScenario(
        id = "ar_conv_modern_news",
        language = StudyLanguage.ARABIC,
        categoryBn = "আধুনিক গল্প ও সংবাদ",
        titleBn = "আধুনিক আলোচনা: ডিজিটাল শিক্ষা ও পরিবেশ",
        subtitleBn = "ধ্রুপদি ব্যাকরণে সমসাময়িক কথাবার্তা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine(
                id = "ar_mn_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "هَلْ تَرَى أَنَّ التَّطْبِيقَاتِ الذَّكِيَّةَ تُسَاعِدُ فِي تَعَلُّمِ الْعَرَبِيَّةِ؟",
                pronunciationBn = "হাল তারা আন্নাত-তাতবিকাতিয যাকিয়্যাতা তুসাঈদু ফি তাআল্লুমিল আরাবিয়্যাতি?",
                meaningBn = "তুমি কি মনে করো স্মার্ট অ্যাপগুলো আরবি শেখায় সাহায্য করে?"
            ),
            DialogueLine(
                id = "ar_mn_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "بِالتَّأْكِيدِ، لٰكِنَّ الْمُحَادَثَةَ الْمُبَاشِرَةَ أَهَمُّ مِنَ الْحِفْظِ فَقَطْ.",
                pronunciationBn = "বিত-তা'কিদি, লাকিন্নাল মুহাদাসাতাল মুবাশিরাতা আহাম্মু মিনাল হিফযি ফাকাত।",
                meaningBn = "নিশ্চয়ই, তবে শুধু মুখস্থ করার চেয়ে সরাসরি কথোপকথন বেশি গুরুত্বপূর্ণ।"
            ),
            DialogueLine(
                id = "ar_mn_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "وَمَاذَا عَنْ حِمَايَةِ الْبِيئَةِ فِي مَدِينَتِكُمْ؟",
                pronunciationBn = "ওয়া মাজা আন হিমায়াতিল বিআতি ফি মাদিনাতিকুম?",
                meaningBn = "আর তোমাদের শহরে পরিবেশ রক্ষার বিষয়ে কী বলবে?"
            ),
            DialogueLine(
                id = "ar_mn_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "حِمَايَةُ الْبِيئَةِ مَسْؤُولِيَّةُ الْجَمِيعِ، وَنَحْنُ نُشَجِّعُ عَلَى زِرَاعَةِ الْأَشْجَارِ.",
                pronunciationBn = "হিমায়াতুল বিআতি মাসউলিয়্যাতুল জামিই, ওয়া নাহনু নুশাজ্জিউ আলা যিরাআতিল আশজারি।",
                meaningBn = "পরিবেশ রক্ষা সবার দায়িত্ব, এবং আমরা বৃক্ষরোপণে উৎসাহিত করি।"
            )
        )
    )
)
