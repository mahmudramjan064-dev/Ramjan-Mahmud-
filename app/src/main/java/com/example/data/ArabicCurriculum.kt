package com.example.data

object ArabicCurriculum {

    val readingLessons: List<ReadingLesson> = listOf(
        ReadingLesson(
            id = "ar_read_1",
            language = StudyLanguage.ARABIC,
            titleBn = "পাঠ ১: সকালের অভিবাদন ও পরিচয়",
            titleTarget = "تَحِيَّةُ الصَّبَاحِ وَالتَّعَارُفُ",
            difficulty = Difficulty.BEGINNER,
            xpReward = 15,
            sentences = listOf(
                ReadingSentence(
                    targetText = "اَلسَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللهِ وَبَرَكَاتُهُ.",
                    pronunciationBn = "আস-সালামু আলাইকুম ওয়া রাহমাতুল্লাহি ওয়া বারাকাতুহু।",
                    meaningBn = "আপনার ওপর শান্তি, আল্লাহর রহমত ও বরকত বর্ষিত হোক।"
                ),
                ReadingSentence(
                    targetText = "صَبَاحُ الْخَيْرِ، كَيْفَ حَالُكَ الْيَوْمَ؟",
                    pronunciationBn = "সাবাহুল খাইরি, কাইফা হালুকাল ইয়াওমা?",
                    meaningBn = "সুপ্রভাত, আজ আপনি কেমন আছেন?"
                ),
                ReadingSentence(
                    targetText = "أَنَا بِخَيْرٍ، اَلْحَمْدُ لِلّٰهِ. شُكْرًا جَزِيلًا.",
                    pronunciationBn = "আনা বিখাইরিন, আলহামদুলিল্লাহি। শুকরান জাজিলান।",
                    meaningBn = "আমি ভালো আছি, সমস্ত প্রশংসা আল্লাহর। অনেক ধন্যবাদ।"
                ),
                ReadingSentence(
                    targetText = "اِسْمِي طَارِقٌ، أَنَا طَالِبٌ مِنْ بَنْغْلَادِيشَ.",
                    pronunciationBn = "ইসমি তারিকুন, আনা তালিবুন মিন বাংলাদেশ।",
                    meaningBn = "আমার নাম তারিক, আমি বাংলাদেশের একজন শিক্ষার্থী।"
                )
            )
        ),
        ReadingLesson(
            id = "ar_read_2",
            language = StudyLanguage.ARABIC,
            titleBn = "পাঠ ২: আমার পরিবার ও ঘর",
            titleTarget = "أُسْرَتِي وَبَيْتِي",
            difficulty = Difficulty.BEGINNER,
            xpReward = 15,
            sentences = listOf(
                ReadingSentence(
                    targetText = "هٰذِهِ أُسْرَتِي الصَّغِيرَةُ، أُحِبُّ أُسْرَتِي كَثِيرًا.",
                    pronunciationBn = "হাজিহি উসরাতিস সাগিরাতু, উহিব্বু উসরাতি কাসিরান।",
                    meaningBn = "এটি আমার ছোট পরিবার, আমি আমার পরিবারকে অনেক ভালোবাসি।"
                ),
                ReadingSentence(
                    targetText = "أَبِي مُعَلِّمٌ نَشِيطٌ وَأُمِّي طَبِيبَةٌ مَاهِرَةٌ.",
                    pronunciationBn = "আবি মুআল্লিমুন নাশিতুন ওয়া উম্মি তাবিবাতুন মাহিরাতুন।",
                    meaningBn = "আমার বাবা একজন পরিশ্রমী শিক্ষক এবং আমার মা একজন দক্ষ চিকিৎসক।"
                ),
                ReadingSentence(
                    targetText = "نَسْكُنُ فِي بَيْتٍ جَمِيلٍ وَنَظِيفٍ قُرْبَ الْمَسْجِدِ.",
                    pronunciationBn = "নাসকুনু ফি বাইতিন জামিলিন ওয়া নাজিফিন কুরবাল মাসজিদি।",
                    meaningBn = "আমরা মসজিদের কাছে একটি সুন্দর ও পরিষ্কার বাড়িতে বাস করি।"
                ),
                ReadingSentence(
                    targetText = "نَجْلِسُ مَعًا عَلَى الْمَائِدَةِ كُلَّ مَسَاءٍ.",
                    pronunciationBn = "নাজলিসু মাআন আলাল মায়িদাতি কুল্লা মাসায়িন।",
                    meaningBn = "আমরা প্রতিদিন সন্ধ্যায় একসাথে খাবারের টেবিলে বসি।"
                )
            )
        ),
        ReadingLesson(
            id = "ar_read_3",
            language = StudyLanguage.ARABIC,
            titleBn = "পাঠ ৩: পড়াশোনা ও প্রতিদিনের জীবন",
            titleTarget = "طَلَبُ الْعِلْمِ وَالْحَيَاةُ الْيَوْمِيَّةُ",
            difficulty = Difficulty.INTERMEDIATE,
            xpReward = 20,
            sentences = listOf(
                ReadingSentence(
                    targetText = "أَسْتَيْقِظُ مُبَكِّرًا كُلَّ صَبَاحٍ لِأَدَاءِ الصَّلَاةِ.",
                    pronunciationBn = "আস্তাইকিজু মুবাক্কিরান কুল্লা সাবাহিন লি-আদায়িস সালাতি।",
                    meaningBn = "আমি নামাজ আদায়ের জন্য প্রতিদিন সকালে তাড়াতাড়ি ঘুম থেকে উঠি।"
                ),
                ReadingSentence(
                    targetText = "أَقْرَأُ كِتَابًا مُفِيدًا لِمُدَّةِ سَاعَةٍ كُلَّ يَوْمٍ.",
                    pronunciationBn = "আকরাউ কিতাবান মুফিদান লিমুদ্দাতি সাআতিন কুল্লা ইয়াওমিন।",
                    meaningBn = "আমি প্রতিদিন এক ঘণ্টা একটি উপকারী বই পড়ি।"
                ),
                ReadingSentence(
                    targetText = "طَلَبُ الْعِلْمِ يَفْتَحُ لِلْإِنْسَانِ أَبْوَابَ الْخَيْرِ.",
                    pronunciationBn = "তালাবুল ইলমি ইয়াফতাহু লিল-ইনসানি আবওয়াবাল খাইরি।",
                    meaningBn = "জ্ঞান অর্জন মানুষের জন্য কল্যাণের দরজা খুলে দেয়।"
                ),
                ReadingSentence(
                    targetText = "مَنْ تَعَلَّمَ لُغَةً جَدِيدَةً، فَهَمَ ثَقَافَةً جَدِيدَةً.",
                    pronunciationBn = "মান তাআল্লামা লুগাতান জাদিদাতান, ফাহিমা সাকাফাতান জাদিদাতান।",
                    meaningBn = "যে ব্যক্তি একটি নতুন ভাষা শেখে, সে একটি নতুন সংস্কৃতিকে বোঝে।"
                )
            )
        )
    )

    val speakingScenarios: List<SpeakingScenario> = arabicDialoguesPart1 + arabicDialoguesPart2

    val vocabulary: List<VocabWord> = listOf(
        VocabWord(
            id = "ar_v1", language = StudyLanguage.ARABIC, categoryBn = "অভিবাদন",
            targetWord = "مَرْحَبًا", pronunciationBn = "মারহাবান", meaningBn = "স্বাগতম / হ্যালো",
            exampleTarget = "مَرْحَبًا بِكَ فِي بَيْتِنَا.", exampleBn = "আমাদের বাড়িতে আপনাকে স্বাগতম।"
        ),
        VocabWord(
            id = "ar_v2", language = StudyLanguage.ARABIC, categoryBn = "অভিবাদন",
            targetWord = "شُكْرًا", pronunciationBn = "শুকরান", meaningBn = "ধন্যবাদ",
            exampleTarget = "شُكْرًا عَلَى مُسَاعَدَتِكَ.", exampleBn = "আপনার সাহায্যের জন্য ধন্যবাদ।"
        ),
        VocabWord(
            id = "ar_v3", language = StudyLanguage.ARABIC, categoryBn = "অভিবাদন",
            targetWord = "عَفْوًا", pronunciationBn = "আফওয়ান", meaningBn = "ক্ষমা করবেন / স্বাগতম",
            exampleTarget = "عَفْوًا، أَيْنَ الْمَكْتَبَةُ؟", exampleBn = "ক্ষমা করবেন, পাঠাগারটি কোথায়?"
        ),
        VocabWord(
            id = "ar_v4", language = StudyLanguage.ARABIC, categoryBn = "দৈনন্দিন",
            targetWord = "كِتَابٌ", pronunciationBn = "কিতাবুন", meaningBn = "বই",
            exampleTarget = "هٰذَا كِتَابٌ جَدِيدٌ.", exampleBn = "এটি একটি নতুন বই।"
        ),
        VocabWord(
            id = "ar_v5", language = StudyLanguage.ARABIC, categoryBn = "দৈনন্দিন",
            targetWord = "قَلَمٌ", pronunciationBn = "কালামুন", meaningBn = "কলম",
            exampleTarget = "أَكْتُبُ بِالْقَلَمِ الْأَزْرَقِ.", exampleBn = "আমি নীল কলম দিয়ে লিখি।"
        ),
        VocabWord(
            id = "ar_v6", language = StudyLanguage.ARABIC, categoryBn = "দৈনন্দিন",
            targetWord = "مَدْرَسَةٌ", pronunciationBn = "মাদরাসাতুন", meaningBn = "বিদ্যালয়",
            exampleTarget = "أَذْهَبُ إِلَى الْمَدْرَسَةِ صَبَاحًا.", exampleBn = "আমি সকালে বিদ্যালয়ে যাই।"
        ),
        VocabWord(
            id = "ar_v7", language = StudyLanguage.ARABIC, categoryBn = "পরিবার",
            targetWord = "أُمٌّ", pronunciationBn = "উম্মুন", meaningBn = "মা",
            exampleTarget = "أُحِبُّ أُمِّي كَثِيرًا.", exampleBn = "আমি আমার মাকে অনেক ভালোবাসি।"
        ),
        VocabWord(
            id = "ar_v8", language = StudyLanguage.ARABIC, categoryBn = "পরিবার",
            targetWord = "أَبٌ", pronunciationBn = "আবুন", meaningBn = "বাবা",
            exampleTarget = "أَبِي رَجُلٌ كَرِيمٌ.", exampleBn = "আমার বাবা একজন উদার মানুষ।"
        ),
        VocabWord(
            id = "ar_v9", language = StudyLanguage.ARABIC, categoryBn = "পরিবার",
            targetWord = "صَدِيقٌ", pronunciationBn = "সাদিকুন", meaningBn = "বন্ধু",
            exampleTarget = "هُوَ صَدِيقِي الْمُخْلِصُ.", exampleBn = "তিনি আমার বিশ্বস্ত বন্ধু।"
        ),
        VocabWord(
            id = "ar_v10", language = StudyLanguage.ARABIC, categoryBn = "খাবার",
            targetWord = "مَاءٌ", pronunciationBn = "মাউন", meaningBn = "পানি",
            exampleTarget = "أَشْرَبُ مَاءً نَقِيًّا.", exampleBn = "আমি বিশুদ্ধ পানি পান করি।"
        ),
        VocabWord(
            id = "ar_v11", language = StudyLanguage.ARABIC, categoryBn = "খাবার",
            targetWord = "خُبْزٌ", pronunciationBn = "খুবজুন", meaningBn = "রুটি",
            exampleTarget = "اَلْخُبْزُ طَازَجٌ وَلَذِيذٌ.", exampleBn = "রুটিটি তাজা এবং সুস্বাদু।"
        ),
        VocabWord(
            id = "ar_v12", language = StudyLanguage.ARABIC, categoryBn = "খাবার",
            targetWord = "تَمْرٌ", pronunciationBn = "তামরুন", meaningBn = "খেজুর",
            exampleTarget = "آكُلُ التَّمْرَ فِي الصَّبَاحِ.", exampleBn = "আমি সকালে খেজুর খাই।"
        )
    )
}
