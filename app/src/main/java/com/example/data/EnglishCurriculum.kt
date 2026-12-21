package com.example.data

object EnglishCurriculum {

    val readingLessons: List<ReadingLesson> = listOf(
        ReadingLesson(
            id = "en_read_1",
            language = StudyLanguage.ENGLISH,
            titleBn = "পাঠ ১: সকালের অভিবাদন ও পরিচয়",
            titleTarget = "Morning Greeting & Introduction",
            difficulty = Difficulty.BEGINNER,
            xpReward = 15,
            sentences = listOf(
                ReadingSentence(
                    targetText = "Good morning! How are you doing today?",
                    pronunciationBn = "গুড মর্নিং! হাউ আর ইউ ডুয়িং টুডে?",
                    meaningBn = "সুপ্রভাত! আজ আপনি কেমন আছেন?"
                ),
                ReadingSentence(
                    targetText = "I am doing great, thank you for asking.",
                    pronunciationBn = "আই অ্যাম ডুয়িং গ্রেট, থ্যাংক ইউ ফর আস্কিং।",
                    meaningBn = "আমি খুব ভালো আছি, জিজ্ঞাসা করার জন্য ধন্যবাদ।"
                ),
                ReadingSentence(
                    targetText = "My name is Karim, and I am from Bangladesh.",
                    pronunciationBn = "মাই নেইম ইজ করিম, অ্যান্ড আই অ্যাম ফ্রম বাংলাদেশ।",
                    meaningBn = "আমার নাম করিম, এবং আমি বাংলাদেশ থেকে এসেছি।"
                ),
                ReadingSentence(
                    targetText = "It is a pleasure to meet you today.",
                    pronunciationBn = "ইট ইজ আ প্লেজার টু মিট ইউ টুডে।",
                    meaningBn = "আজ আপনার সাথে পরিচিত হতে পেরে আনন্দিত হলাম।"
                )
            )
        ),
        ReadingLesson(
            id = "en_read_2",
            language = StudyLanguage.ENGLISH,
            titleBn = "পাঠ ২: আমার পরিবার ও দৈনন্দিন রুটিন",
            titleTarget = "My Family & Daily Routine",
            difficulty = Difficulty.BEGINNER,
            xpReward = 15,
            sentences = listOf(
                ReadingSentence(
                    targetText = "I live in a warm and caring family.",
                    pronunciationBn = "আই লিভ ইন আ ওয়ার্ম অ্যান্ড কেয়ারিং ফ্যামিলি।",
                    meaningBn = "আমি একটি আন্তরিক ও যত্নশীল পরিবারে বাস করি।"
                ),
                ReadingSentence(
                    targetText = "My father is a teacher and my mother is a doctor.",
                    pronunciationBn = "মাই ফাদার ইজ আ টিচার অ্যান্ড মাই মাদার ইজ আ ডক্টর।",
                    meaningBn = "আমার বাবা একজন শিক্ষক এবং আমার মা একজন চিকিৎসক।"
                ),
                ReadingSentence(
                    targetText = "Every morning we eat breakfast together before school.",
                    pronunciationBn = "এভরি মর্নিং উই ইট ব্রেকফাস্ট টুগেদার বিফোর স্কুল।",
                    meaningBn = "প্রতিদিন সকালে আমরা স্কুলের আগে একসাথে নাস্তা করি।"
                ),
                ReadingSentence(
                    targetText = "We talk happily about our day every evening.",
                    pronunciationBn = "উই টক হ্যাপিলি অ্যাবাউট আওয়ার ডে এভরি ইভনিং।",
                    meaningBn = "প্রতিদিন সন্ধ্যায় আমরা আনন্দের সাথে সারাদিনের গল্প করি।"
                )
            )
        ),
        ReadingLesson(
            id = "en_read_3",
            language = StudyLanguage.ENGLISH,
            titleBn = "পাঠ ৩: পাঠাগার ও ভাষা শেখার অভ্যাস",
            titleTarget = "At the Library & Learning Habits",
            difficulty = Difficulty.INTERMEDIATE,
            xpReward = 20,
            sentences = listOf(
                ReadingSentence(
                    targetText = "The city library is a quiet and peaceful place to study.",
                    pronunciationBn = "দ্য সিটি লাইব্রেরি ইজ আ কোয়াইট অ্যান্ড পিসফুল প্লেস টু স্টাডি।",
                    meaningBn = "শহরের পাঠাগার পড়াশোনার জন্য একটি শান্ত ও নিরিবিলি জায়গা।"
                ),
                ReadingSentence(
                    targetText = "Reading aloud every day improves pronunciation and confidence.",
                    pronunciationBn = "রিডিং অ্যালাউড এভরি ডে ইমপ্রুভস প্রোনাউন্সিয়েশন অ্যান্ড কনফিডেন্স।",
                    meaningBn = "প্রতিদিন জোরে পড়লে উচ্চারণ ও আত্মবিশ্বাস উন্নত হয়।"
                ),
                ReadingSentence(
                    targetText = "Listening carefully helps you speak more naturally.",
                    pronunciationBn = "লিসেনিং কেয়ারফুলি হেল্পস ইউ স্পিক মোর ন্যাচারালি।",
                    meaningBn = "মনোযোগ দিয়ে শুনলে আপনি আরও স্বাভাবিকভাবে কথা বলতে পারবেন।"
                ),
                ReadingSentence(
                    targetText = "Small daily habits always lead to lasting progress.",
                    pronunciationBn = "স্মল ডেইলি হ্যাবিটস অলওয়েজ লিড টু লাস্টিং প্রোগ্রেস।",
                    meaningBn = "প্রতিদিনের ছোট অভ্যাস সবসময় দীর্ঘস্থায়ী উন্নতির দিকে নিয়ে যায়।"
                )
            )
        )
    )

    val speakingScenarios: List<SpeakingScenario> = englishDialoguesPart1 + englishDialoguesPart2

    val vocabulary: List<VocabWord> = listOf(
        VocabWord(
            id = "en_v1", language = StudyLanguage.ENGLISH, categoryBn = "অভিবাদন",
            targetWord = "Welcome", pronunciationBn = "ওয়েলকাম", meaningBn = "স্বাগতম",
            exampleTarget = "Welcome to our learning sanctuary.", exampleBn = "আমাদের শেখার অঙ্গনে আপনাকে স্বাগতম।"
        ),
        VocabWord(
            id = "en_v2", language = StudyLanguage.ENGLISH, categoryBn = "অভিবাদন",
            targetWord = "Grateful", pronunciationBn = "গ্রেটফুল", meaningBn = "কৃতজ্ঞ",
            exampleTarget = "I am grateful for your kind help.", exampleBn = "আপনার সদয় সাহায্যের জন্য আমি কৃতজ্ঞ।"
        ),
        VocabWord(
            id = "en_v3", language = StudyLanguage.ENGLISH, categoryBn = "অভিবাদন",
            targetWord = "Polite", pronunciationBn = "পোলাইট", meaningBn = "ভদ্র / বিনয়ী",
            exampleTarget = "A polite tone makes every talk warm.", exampleBn = "ভদ্র সুর প্রতিটি কথাকে আন্তরিক করে।"
        ),
        VocabWord(
            id = "en_v4", language = StudyLanguage.ENGLISH, categoryBn = "দৈনন্দিন",
            targetWord = "Confidence", pronunciationBn = "কনফিডেন্স", meaningBn = "আত্মবিশ্বাস",
            exampleTarget = "Practice builds confidence quickly.", exampleBn = "চর্চা দ্রুত আত্মবিশ্বাস গড়ে তোলে।"
        ),
        VocabWord(
            id = "en_v5", language = StudyLanguage.ENGLISH, categoryBn = "দৈনন্দিন",
            targetWord = "Journey", pronunciationBn = "জার্নি", meaningBn = "যাত্রা / ভ্রমণ",
            exampleTarget = "Every skill is a rewarding journey.", exampleBn = "প্রতিটি দক্ষতা একটি আনন্দদায়ক যাত্রা।"
        ),
        VocabWord(
            id = "en_v6", language = StudyLanguage.ENGLISH, categoryBn = "দৈনন্দিন",
            targetWord = "Library", pronunciationBn = "লাইব্রেরি", meaningBn = "পাঠাগার",
            exampleTarget = "She studies at the library each morning.", exampleBn = "সে প্রতিদিন সকালে পাঠাগারে পড়াশোনা করে।"
        ),
        VocabWord(
            id = "en_v7", language = StudyLanguage.ENGLISH, categoryBn = "পরিবার",
            targetWord = "Kindness", pronunciationBn = "কাইন্ডনেস", meaningBn = "দয়া / সহমর্মিতা",
            exampleTarget = "Kindness strengthens family bonds.", exampleBn = "দয়া পরিবারের বন্ধন দৃঢ় করে।"
        ),
        VocabWord(
            id = "en_v8", language = StudyLanguage.ENGLISH, categoryBn = "পরিবার",
            targetWord = "Support", pronunciationBn = "সাপোর্ট", meaningBn = "সহযোগিতা / সমর্থন",
            exampleTarget = "My family gives me constant support.", exampleBn = "আমার পরিবার আমাকে সবসময় সমর্থন দেয়।"
        ),
        VocabWord(
            id = "en_v9", language = StudyLanguage.ENGLISH, categoryBn = "পরিবার",
            targetWord = "Respect", pronunciationBn = "রেসপেক্ট", meaningBn = "সম্মান",
            exampleTarget = "Always speak with respect to elders.", exampleBn = "বড়দের সাথে সবসময় সম্মানের সাথে কথা বলুন।"
        ),
        VocabWord(
            id = "en_v10", language = StudyLanguage.ENGLISH, categoryBn = "খাবার",
            targetWord = "Delicious", pronunciationBn = "ডিলিশিয়াস", meaningBn = "সুস্বাদু",
            exampleTarget = "This homemade meal is delicious.", exampleBn = "ঘরে তৈরি এই খাবারটি খুব সুস্বাদু।"
        ),
        VocabWord(
            id = "en_v11", language = StudyLanguage.ENGLISH, categoryBn = "খাবার",
            targetWord = "Fresh", pronunciationBn = "ফ্রেশ", meaningBn = "তাজা / সতেজ",
            exampleTarget = "I enjoy fresh fruit after breakfast.", exampleBn = "সকালের নাস্তার পর আমি তাজা ফল পছন্দ করি।"
        ),
        VocabWord(
            id = "en_v12", language = StudyLanguage.ENGLISH, categoryBn = "খাবার",
            targetWord = "Breakfast", pronunciationBn = "ব্রেকফাস্ট", meaningBn = "সকালের নাস্তা",
            exampleTarget = "A healthy breakfast gives steady energy.", exampleBn = "স্বাস্থ্যকর নাস্তা স্থির শক্তি দেয়।"
        )
    )
}
