package com.example.data

object EnglishCurriculum {

    val readingLessons: List<ReadingLesson> = englishDailyLessons + englishBusinessLessons + englishTravelLessons + listOf(
        ReadingLesson(
            id = "en_bridge_1",
            language = StudyLanguage.ENGLISH,
            tierCode = "daily",
            tierTagBn = "দৈনন্দিন কথোপকথন",
            titleBn = "পাঠ ১: প্যাসিভ রিডিং থেকে কথা শুরু করার কানেক্টর",
            titleTarget = "Natural Spoken Connectors",
            difficulty = Difficulty.INTERMEDIATE,
            xpReward = 20,
            discussPrompt = "Let's practice starting sentences smoothly using 'Actually', 'In my opinion', 'Could you please...', and 'I'm trying to...'. Ask me an easy question.",
            lessonDrills = listOf(
                EnglishSpeakingDrill(
                    id = "en_ld_b1",
                    situationBn = "আপনি বলতে চান: \"আসলে আমি ইংরেজি বুঝি, কিন্তু বলার সময় দ্বিধা বোধ করি।\"",
                    connectorTag = "Actually",
                    nativeTargetEn = "Actually I understand English well but I hesitate when speaking",
                    altPhraseEn = "Honestly, my reading is fine, though speaking makes me nervous.",
                    pronunciationBn = "অ্যাকচুয়ালি আই আন্ডারস্ট্যান্ড ইংলিশ ওয়েল, বাট আই হেজিটেট হোয়েন স্পিকিং।",
                    literalTrapBn = "অনেকে বলেন: \"In real I know English but talk stop.\"",
                    feedbackTipBn = "সরাসরি 'Actually' দিয়ে শুরু করুন এবং দ্বিধা বোঝাতে 'hesitate' ব্যবহার করুন।"
                )
            ),
            focusSummaryBn = "চুপ করে ভাবতে ভাবতে আটকে না গিয়ে \"Actually\", \"In my opinion\", \"Could you please...\", \"I'm trying to...\" দিয়ে কথা শুরু করুন।",
            sentences = listOf(
                ReadingSentence(
                    targetText = "Actually, I understand English well, but I hesitate when speaking.",
                    pronunciationBn = "অ্যাকচুয়ালি, আই আন্ডারস্ট্যান্ড ইংলিশ ওয়েল, বাট আই হেজিটেট হোয়েন স্পিকিং।",
                    meaningBn = "আসলে আমি ইংরেজি ভালো বুঝি, কিন্তু বলার সময় দ্বিধা বোধ করি।",
                    structureTagBn = "কানেক্টর: Actually (আসলে)",
                    nahwExplanationBn = "সরাসরি কথা শুরু করতে \"Actually, ...\" ব্যবহার করুন। এতে শ্রোতা বুঝতে পারে আপনি বাস্তব বা সৎ মতামত দিচ্ছেন এবং আপনার ভাবার জন্য ১ সেকেন্ড সময় তৈরি হয়।"
                ),
                ReadingSentence(
                    targetText = "In my opinion, daily speaking practice matters more than memorizing rules.",
                    pronunciationBn = "ইন মাই অপিনিয়ন, ডেইলি স্পিকিং প্র্যাকটিস ম্যাটার্স মোর দ্যান মেমোরাইজিং রুলস।",
                    meaningBn = "আমার মতে, নিয়ম মুখস্থ করার চেয়ে প্রতিদিন কথা বলার চর্চা বেশি জরুরি।",
                    structureTagBn = "ফ্রেম: In my opinion (আমার মতে)",
                    nahwExplanationBn = "মতামত জানাতে \"I think\"-এর বদলে \"In my opinion, ...\" ব্যবহার করলে কথা অনেক পরিণত শোনায়। লক্ষ্য করুন: Present Simple (matters) — অভ্যাস বা সাধারণ সত্য বোঝাতে।"
                ),
                ReadingSentence(
                    targetText = "Could you please speak a little slower so I can follow?",
                    pronunciationBn = "কুড ইউ প্লিজ স্পিক আ লিটল স্লোয়ার সো আই ক্যান ফলো?",
                    meaningBn = "আপনি কি দয়া করে আরেকটু ধীরে বলবেন যাতে আমি বুঝতে পারি?",
                    structureTagBn = "ভদ্র অনুরোধ: Could you please...",
                    nahwExplanationBn = "\"Tell me\" বা \"Speak slow\" বলা রূঢ় শোনায়। যেকোনো ভদ্র অনুরোধে \"Could you please + মূল verb\" গঠনটি ব্যবহার করুন (যেমন: Could you please repeat that?)।"
                ),
                ReadingSentence(
                    targetText = "I'm trying to explain my idea clearly in simple words.",
                    pronunciationBn = "আই অ্যাম ট্রায়িং টু এক্সপ্লেইন মাই আইডিয়া ক্লিয়ারলি ইন সিম্পল ওয়ার্ডস।",
                    meaningBn = "আমি সহজ শব্দে আমার ধারণাটি পরিষ্কারভাবে বোঝানোর চেষ্টা করছি।",
                    structureTagBn = "ফ্রেম: I'm trying to + Verb",
                    nahwExplanationBn = "কথার মাঝখানে ঠিক শব্দ খুঁজে না পেলে থেমে যাবেন না! \"I'm trying to say / explain...\" বলে চালিয়ে যান। এখানে Present Continuous (am trying) বর্তমান চেষ্টা বোঝায়।"
                )
            )
        ),
        ReadingLesson(
            id = "en_bridge_2",
            language = StudyLanguage.ENGLISH,
            tierCode = "daily",
            tierTagBn = "দৈনন্দিন কথোপকথন",
            titleBn = "পাঠ ২: দৈনন্দিন কথায় Tense এর সঠিক প্রয়োগ",
            titleTarget = "Tenses in Real Conversations",
            difficulty = Difficulty.INTERMEDIATE,
            xpReward = 20,
            discussPrompt = "Let's practice switching naturally between daily habits (Present Simple), yesterday's story (Past Simple), and future plans (going to) in English.",
            lessonDrills = listOf(
                EnglishSpeakingDrill(
                    id = "en_ld_b2",
                    situationBn = "আগামী সপ্তাহের পরিকল্পনা বলুন: \"আগামী সপ্তাহে আমি প্রতিদিন পার্টনারের সাথে কথা বলার চর্চা করব।\"",
                    connectorTag = "going to",
                    nativeTargetEn = "Next week I am going to practice speaking every day",
                    altPhraseEn = "I plan to practice speaking daily starting next week.",
                    pronunciationBn = "নেক্সট উইক আই অ্যাম গোয়িং টু প্র্যাকটিস স্পিকিং এভরি ডে।",
                    literalTrapBn = "অনেকে বলেন: \"Next week I do practice daily.\"",
                    feedbackTipBn = "নিজের সিদ্ধান্ত বা পরিকল্পনা বলতে 'I am going to + V1' সবচেয়ে স্বাভাবিক।"
                )
            ),
            focusSummaryBn = "বইয়ের নিয়ম নয়—আজকের কাজ, গতকালের অভিজ্ঞতা ও ভবিষ্যতের পরিকল্পনা বলার ৩টি সহজ স্পোকেন প্যাটার্ন শিখুন।",
            sentences = listOf(
                ReadingSentence(
                    targetText = "I usually read for thirty minutes before going to sleep.",
                    pronunciationBn = "আই ইউজুয়ালি রিড ফর থার্টি মিনিটস বিফোর গোয়িং টু স্লিপ।",
                    meaningBn = "আমি সাধারণত ঘুমানোর আগে ত্রিশ মিনিট পড়ি।",
                    structureTagBn = "Present Simple: অভ্যাস ও রুটিন",
                    nahwExplanationBn = "প্রতিদিনের অভ্যাস বোঝাতে Subject + usually + V1 (read) ব্যবহার করুন। আর before / after এর পর verb এ ing (going) যোগ হয়।"
                ),
                ReadingSentence(
                    targetText = "Yesterday I joined a conversation group and felt much braver.",
                    pronunciationBn = "ইয়েস্টারডে আই জয়েন্ড আ কনভারসেশন গ্রুপ অ্যান্ড ফেল্ট মাচ ব্রেভার।",
                    meaningBn = "গতকাল আমি একটি কথোপকথন গ্রুপে যোগ দিয়েছিলাম এবং অনেক সাহসী অনুভব করেছি।",
                    structureTagBn = "Past Simple: গতকালের ঘটনা",
                    nahwExplanationBn = "গতকাল বা শেষ হওয়া ঘটনা বলতে Verb এর Past form (joined, felt) ব্যবহার হয়। বাংলায় 'করেছিলাম / গিয়েছিলাম' বললেই Past Simple ভাবুন।"
                ),
                ReadingSentence(
                    targetText = "I've been learning English for months, and now I'm starting to speak.",
                    pronunciationBn = "আইভ বিন লার্নিং ইংলিশ ফর মান্থস, অ্যান্ড নাউ আই অ্যাম স্টার্টিং টু স্পিক।",
                    meaningBn = "আমি কয়েক মাস ধরে ইংরেজি শিখছি, এবং এখন কথা বলতে শুরু করছি।",
                    structureTagBn = "Present Perfect Continuous",
                    nahwExplanationBn = "অতীতে শুরু হয়ে এখনো চলছে এমন কাজ বোঝাতে \"I've been + V-ing + for (সময়)\" ব্যবহার হয়। স্পোকেনে \"I have\" এর বদলে \"I've\" বললে দ্রুত ও স্বাভাবিক শোনায়।"
                ),
                ReadingSentence(
                    targetText = "Next week, I'm going to practice speaking with a partner every day.",
                    pronunciationBn = "নেক্সট উইক, আই অ্যাম গোয়িং টু প্র্যাকটিস স্পিকিং উইথ আ পার্টনার এভরি ডে।",
                    meaningBn = "আগামী সপ্তাহ থেকে আমি প্রতিদিন একজন পার্টনারের সাথে কথা বলার চর্চা করব।",
                    structureTagBn = "Future Plan: I'm going to...",
                    nahwExplanationBn = "নিজের সিদ্ধান্ত বা পরিকল্পনা বলতে \"will\" এর চেয়ে \"I'm going to + V1\" বেশি স্বাভাবিক শোনায়।"
                )
            )
        ),
        ReadingLesson(
            id = "en_bridge_3",
            language = StudyLanguage.ENGLISH,
            tierCode = "daily",
            tierTagBn = "দৈনন্দিন কথোপকথন",
            titleBn = "পাঠ ৩: ছোট বাক্যকে বড় ও সাবলীল করার কৌশল",
            titleTarget = "Expanding Short Thoughts",
            difficulty = Difficulty.INTERMEDIATE,
            xpReward = 25,
            discussPrompt = "Challenge me to give longer English answers using 'because', 'even though', 'what I mean is', and 'that's why'.",
            lessonDrills = listOf(
                EnglishSpeakingDrill(
                    id = "en_ld_b3",
                    situationBn = "ভুল নিয়ে ভয় না পাওয়ার কথা বলুন: \"যদিও আমি ছোট ভুল করি, মানুষ আমার কথা বুঝতে পারে।\"",
                    connectorTag = "Even though",
                    nativeTargetEn = "Even though I make small mistakes people still understand me",
                    altPhraseEn = "I make a few mistakes, yet people still follow my point.",
                    pronunciationBn = "ইভেন দো আই মেক স্মল মিস্টেকস পিপল স্টিল আন্ডারস্ট্যান্ড মি।",
                    literalTrapBn = "অনেকে বলেন: \"Although I do mistake but people understand.\"",
                    feedbackTipBn = "'Even though' এর সাথে আলাদা করে 'but' বসাবেন না!"
                )
            ),
            focusSummaryBn = "ছোট ভাঙা বাক্য জোড়া লাগাতে \"because\", \"even though\", \"what I mean is\", এবং \"that's why\" ব্যবহার করুন।",
            sentences = listOf(
                ReadingSentence(
                    targetText = "I paused for a second because I wanted to choose the right word.",
                    pronunciationBn = "আই পজড ফর আ সেকেন্ড বিকজ আই ওয়ান্টেড টু চুজ দ্য রাইট ওয়ার্ড।",
                    meaningBn = "আমি এক মুহূর্ত থেমেছিলাম কারণ আমি সঠিক শব্দটি বেছে নিতে চেয়েছিলাম।",
                    structureTagBn = "কানেক্টর: because (কারণ)",
                    nahwExplanationBn = "বাক্যের সাথে কারণ যোগ করতে \"because\" ব্যবহার করুন: [কাজ] + because + [কারণ]। এতে আপনার উত্তর কখনো এক শব্দের (Yes/No) থাকে না।"
                ),
                ReadingSentence(
                    targetText = "Even though I make small mistakes, people still understand my message.",
                    pronunciationBn = "ইভেন দো আই মেক স্মল মিস্টেকস, পিপল স্টিল আন্ডারস্ট্যান্ড মাই মেসেজ।",
                    meaningBn = "যদিও আমি ছোট ভুল করি, তবুও মানুষ আমার বক্তব্য ঠিকই বুঝতে পারে।",
                    structureTagBn = "কানেক্টর: Even though (যদিও)",
                    nahwExplanationBn = "দুটি বিপরীত ভাবনাকে একটি মসৃণ বাক্যে আনতে শুরুতে \"Even though\" ব্যবহার করুন। লক্ষ্য করুন: এর সাথে আলাদা করে \"but\" বসে না!"
                ),
                ReadingSentence(
                    targetText = "What I mean is that fluency grows when we speak without fear.",
                    pronunciationBn = "হোয়াট আই মিন ইজ দ্যাট ফ্লুয়েন্সি গ্রোজ হোয়েন উই স্পিক উইদাউট ফিয়ার।",
                    meaningBn = "আমি যেটা বোঝাতে চাচ্ছি তা হলো, ভয় ছাড়া কথা বললেই সাবলীলতা বাড়ে।",
                    structureTagBn = "ফ্রেম: What I mean is...",
                    nahwExplanationBn = "কথাটা স্পষ্ট করতে বা ভুল বোঝাবুঝি দূর করতে \"What I mean is...\" অসাধারণ একটি স্পোকেন ব্রিজ!"
                ),
                ReadingSentence(
                    targetText = "I want to stay consistent; that's why I practice for ten minutes daily.",
                    pronunciationBn = "আই ওয়ান্ট টু স্টে কনসিস্টেন্ট; দ্যাটস হোয়াই আই প্র্যাকটিস ফর টেন মিনিটস ডেইলি।",
                    meaningBn = "আমি ধারাবাহিক থাকতে চাই; তাই প্রতিদিন দশ মিনিট অনুশীলন করি।",
                    structureTagBn = "ফ্রেম: That's why (এই কারণেই)",
                    nahwExplanationBn = "আগের বাক্যের ফলাফল বোঝাতে \"So\" এর বদলে \"That's why...\" ব্যবহার করলে কথোপকথন অনেক আকর্ষণীয় হয়।"
                )
            )
        ),
        ReadingLesson(
            id = "en_bridge_4",
            language = StudyLanguage.ENGLISH,
            tierCode = "business",
            tierTagBn = "অফিস ও ব্যবসা",
            titleBn = "পাঠ ৪: অফিস ও বাস্তব আলোচনায় আত্মবিশ্বাসী উত্তর",
            titleTarget = "Confident Workplace & Social Flow",
            difficulty = Difficulty.ADVANCED,
            xpReward = 25,
            discussPrompt = "Let's practice polite disagreement and thoughtful responses in a workplace discussion using 'That's a good point', 'I see what you're saying', and 'Let me think for a moment'.",
            lessonDrills = listOf(
                EnglishSpeakingDrill(
                    id = "en_ld_b4",
                    situationBn = "মিটিংয়ে ভদ্রভাবে দ্বিমত পোষণ করুন: \"আপনি যা বলছেন বুঝছি, তবে অন্য একটি পদ্ধতি ভালো কাজ করবে।\"",
                    connectorTag = "Polite Disagreement",
                    nativeTargetEn = "I see what you are saying though another approach might work better",
                    altPhraseEn = "That makes sense, although we could try a different option.",
                    pronunciationBn = "আই সি হোয়াট ইউ আর সেইং, দো অ্যানাদার অ্যাপ্রোচ মাইট ওয়ার্ক বেটার।",
                    literalTrapBn = "অনেকে বলেন: \"No, your idea wrong, my idea good.\"",
                    feedbackTipBn = "সরাসরি দ্বিমত না করে আগে অন্যের কথা স্বীকার করুন: 'I see what you're saying, though...'।"
                )
            ),
            focusSummaryBn = "ভদ্রভাবে দ্বিমত পোষণ করা, সময় নেওয়া এবং আলোচনা চালিয়ে যাওয়ার স্মার্ট ইংরেজি ফ্রেম।",
            sentences = listOf(
                ReadingSentence(
                    targetText = "That's a good point, and I'd like to add one more thing.",
                    pronunciationBn = "দ্যাটস আ গুড পয়েন্ট, অ্যান্ড আইড লাইক টু অ্যাড ওয়ান মোর থিং।",
                    meaningBn = "এটি খুব ভালো একটি পয়েন্ট, এবং আমি আরও একটি বিষয় যোগ করতে চাই।",
                    structureTagBn = "আলোচনা: I'd like to add...",
                    nahwExplanationBn = "অন্যের কথায় সমর্থন জানিয়ে নিজের কথা শুরু করার সবচেয়ে মার্জিত উপায় হলো \"That's a good point, and I'd like to add...\"।"
                ),
                ReadingSentence(
                    targetText = "I see what you're saying, though I think another approach might work better.",
                    pronunciationBn = "আই সি হোয়াট ইউ আর সেইং, দো আই থিংক অ্যানাদার অ্যাপ্রোচ মাইট ওয়ার্ক বেটার।",
                    meaningBn = "আপনি যা বলছেন আমি বুঝতে পারছি, তবে আমার মনে হয় অন্য একটি পদ্ধতি আরও ভালো কাজ করবে।",
                    structureTagBn = "ভদ্র দ্বিমত: I see what you're saying",
                    nahwExplanationBn = "সরাসরি \"You are wrong\" না বলে \"I see what you're saying, though...\" বললে পেশাদার ও ভদ্র শোনায়।"
                ),
                ReadingSentence(
                    targetText = "Let me think for a moment before I give you an honest answer.",
                    pronunciationBn = "লেট মি থিংক ফর আ মোমেন্ট বিফোর আই গিভ ইউ অ্যান অনেস্ট আনসার।",
                    meaningBn = "সৎ উত্তর দেওয়ার আগে আমাকে এক মুহূর্ত ভাবতে দিন।",
                    structureTagBn = "সময় নেওয়া: Let me think...",
                    nahwExplanationBn = "হঠাৎ প্রশ্ন শুনে চুপ হয়ে যাওয়ার (freeze) বদলে \"Let me think for a moment\" বলে নিন—এটি আত্মবিশ্বাসের লক্ষণ!"
                ),
                ReadingSentence(
                    targetText = "I'm glad we talked about this because it gave me a clearer perspective.",
                    pronunciationBn = "আই অ্যাম গ্ল্যাড উই টকড অ্যাবাউট দিস বিকজ ইট গেভ মি আ ক্লিয়ারার পারসপেক্টিভ।",
                    meaningBn = "আমি আনন্দিত যে আমরা এ বিষয়ে কথা বললাম, কারণ এটি আমাকে আরও পরিষ্কার দৃষ্টিভঙ্গি দিয়েছে।",
                    structureTagBn = "সমাপ্তি: I'm glad we talked...",
                    nahwExplanationBn = "কোনো আলাপ আন্তরিকভাবে শেষ করতে \"I'm glad we talked about this\" ব্যবহার করুন। লক্ষ্য করুন Past tense: talked / gave।"
                )
            )
        )
    )

    val speakingDrills: List<EnglishSpeakingDrill> = listOf(
        EnglishSpeakingDrill(
            id = "en_drill_1",
            situationBn = "আপনি বলতে চান: \"আসলে, আমি ইংরেজি বুঝি কিন্তু কথা বলার সময় আটকে যাই।\"",
            connectorTag = "Actually + but",
            nativeTargetEn = "Actually I understand English well but I freeze when I try to speak",
            altPhraseEn = "Honestly, my reading is fine, though speaking still feels hard.",
            pronunciationBn = "অ্যাকচুয়ালি আই আন্ডারস্ট্যান্ড ইংলিশ ওয়েল, বাট আই ফ্রিজ হোয়েন আই ট্রাই টু স্পিক।",
            literalTrapBn = "অনেকে বলেন: \"In real, I know English reading but talk stop.\"",
            feedbackTipBn = "সরাসরি 'Actually' দিয়ে শুরু করুন এবং আটকে যাওয়ার জন্য 'freeze' বা 'hesitate' ব্যবহার করুন।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_2",
            situationBn = "আপনি ভদ্রভাবে অনুরোধ করতে চান: \"দয়া করে আপনি কি আরেকটু ধীরে বলবেন?\"",
            connectorTag = "Could you please...",
            nativeTargetEn = "Could you please speak a little slower",
            altPhraseEn = "Would you mind slowing down a bit?",
            pronunciationBn = "কুড ইউ প্লিজ স্পিক আ লিটল স্লোয়ার?",
            literalTrapBn = "অনেকে বলেন: \"Please tell slowly.\"",
            feedbackTipBn = "ভদ্র অনুরোধে সবসময় 'Could you please + verb' বলুন। এতে কথা প্রাকৃতিক ও সম্মানজনক শোনায়।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_3",
            situationBn = "আপনি নিজের মতামত দিতে চান: \"আমার মতে, প্রতিদিন অনুশীলন করাই সবচেয়ে ভালো উপায়।\"",
            connectorTag = "In my opinion",
            nativeTargetEn = "In my opinion practicing every day is the best way to improve",
            altPhraseEn = "I believe daily practice makes the biggest difference.",
            pronunciationBn = "ইন মাই অপিনিয়ন প্র্যাকটিসিং এভরি ডে ইজ দ্য বেস্ট ওয়ে টু ইমপ্রুভ।",
            literalTrapBn = "অনেকে বলেন: \"By my think, daily practice best.\"",
            feedbackTipBn = "'In my opinion' এর পর ক্রিয়ার সাথে -ing (practicing) যোগ করে সাবলীল Subject তৈরি করুন।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_4",
            situationBn = "কথার মাঝখানে শব্দ খুঁজছেন: \"আমি আসলে আমার ভাবনাটা সহজভাবে বোঝানোর চেষ্টা করছি।\"",
            connectorTag = "I'm trying to...",
            nativeTargetEn = "I am trying to explain my thought in simple words",
            altPhraseEn = "Let me put that in simpler words.",
            pronunciationBn = "আই অ্যাম ট্রায়িং টু এক্সপ্লেইন মাই থট ইন সিম্পল ওয়ার্ডস।",
            literalTrapBn = "অনেকে বলেন: \"I try tell my mind simple.\"",
            feedbackTipBn = "আটকে না গিয়ে 'I'm trying to explain...' বলে নিজেকে বলার সময় দিন।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_5",
            situationBn = "প্রশ্ন শুনে সময় চাইছেন: \"আমাকে উত্তর দেওয়ার আগে একটু ভাবতে দিন।\"",
            connectorTag = "Let me think...",
            nativeTargetEn = "Let me think for a moment before I answer",
            altPhraseEn = "That's a great question—give me a second to think.",
            pronunciationBn = "লেট মি থিংক ফর আ মোমেন্ট বিফোর আই আনসার।",
            literalTrapBn = "অনেকে চুপ থাকেন বা বলেন: \"Wait I think.\"",
            feedbackTipBn = "'Let me think for a moment' বললে আপনি চুপ থাকার বদলে আত্মবিশ্বাসের সাথে সময় নিতে পারবেন।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_6",
            situationBn = "কারণসহ দেরি বোঝাচ্ছেন: \"যানজটের কারণে আমি দশ মিনিট দেরিতে পৌঁছেছি।\"",
            connectorTag = "because of",
            nativeTargetEn = "I arrived ten minutes late because of the heavy traffic",
            altPhraseEn = "Sorry I'm late—traffic was really bad today.",
            pronunciationBn = "আই অ্যারাইভড টেন মিনিটস লেট বিকজ অব দ্য হেভি ট্রাফিক।",
            literalTrapBn = "অনেকে বলেন: \"I come late for traffic.\"",
            feedbackTipBn = "অতীতের ঘটনায় Past form (arrived) এবং Noun-এর আগে 'because of' (the heavy traffic) ব্যবহার করুন।"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_7",
            situationBn = "কথা স্পষ্ট করতে চান: \"আমি যেটা বোঝাতে চাচ্ছি তা হলো, ভুল করলেও ভয় পাওয়া উচিত নয়।\"",
            connectorTag = "What I mean is",
            nativeTargetEn = "What I mean is we should not be afraid of making mistakes",
            altPhraseEn = "In other words, mistakes are a normal part of learning.",
            pronunciationBn = "হোয়াট আই মিন ইজ উই শুড নট বি অ্যাফ্রেইড অব মেকিং মিস্টেকস।",
            literalTrapBn = "অনেকে বলেন: \"My meaning is no fear mistake.\"",
            feedbackTipBn = "'afraid of + V-ing' (making mistakes) একটি চমৎকার স্পোকেন স্ট্রাকচার!"
        ),
        EnglishSpeakingDrill(
            id = "en_drill_8",
            situationBn = "আন্তরিকভাবে আলাপ শেষ করছেন: \"আপনার সাথে কথা বলে খুব ভালো লাগল, ধন্যবাদ!\"",
            connectorTag = "It was great talking",
            nativeTargetEn = "It was great talking with you thank you so much",
            altPhraseEn = "I really enjoyed our conversation today!",
            pronunciationBn = "ইট ওয়াজ গ্রেট টকিং উইথ ইউ, থ্যাংক ইউ সো মাচ।",
            literalTrapBn = "অনেকে বলেন: \"With you talk very good feel.\"",
            feedbackTipBn = "বিদায় নেওয়ার সময় 'It was great talking with you' বললে খুব স্বাভাবিক ও আন্তরিক শোনায়।"
        )
    )

    val speakingScenarios: List<SpeakingScenario> = englishExtraDialogues + englishDialoguesPart1 + englishDialoguesPart2

    val vocabulary: List<VocabWord> = listOf(
        VocabWord(
            id = "en_v1", language = StudyLanguage.ENGLISH, categoryBn = "কানেক্টর",
            targetWord = "Actually", pronunciationBn = "অ্যাকচুয়ালি", meaningBn = "আসলে / প্রকৃতপক্ষে",
            exampleTarget = "Actually, I prefer speaking with real people.", exampleBn = "আসলে, আমি বাস্তব মানুষের সাথে কথা বলতে পছন্দ করি।"
        ),
        VocabWord(
            id = "en_v2", language = StudyLanguage.ENGLISH, categoryBn = "কানেক্টর",
            targetWord = "In my opinion", pronunciationBn = "ইন মাই অপিনিয়ন", meaningBn = "আমার মতে",
            exampleTarget = "In my opinion, consistency beats speed.", exampleBn = "আমার মতে, ধারাবাহিকতা গতির চেয়ে বেশি কার্যকর।"
        ),
        VocabWord(
            id = "en_v3", language = StudyLanguage.ENGLISH, categoryBn = "কানেক্টর",
            targetWord = "Even though", pronunciationBn = "ইভেন দো", meaningBn = "যদিও / সত্ত্বেও",
            exampleTarget = "Even though I felt nervous, I kept speaking.", exampleBn = "যদিও আমি নার্ভাস ছিলাম, তবুও কথা চালিয়ে গেছি।"
        ),
        VocabWord(
            id = "en_v4", language = StudyLanguage.ENGLISH, categoryBn = "কানেক্টর",
            targetWord = "That's why", pronunciationBn = "দ্যাটস হোয়াই", meaningBn = "এই কারণেই / তাই",
            exampleTarget = "I want to grow; that's why I practice daily.", exampleBn = "আমি উন্নতি করতে চাই; তাই প্রতিদিন চর্চা করি।"
        ),
        VocabWord(
            id = "en_v5", language = StudyLanguage.ENGLISH, categoryBn = "স্পোকেন ফ্রেম",
            targetWord = "Could you please...", pronunciationBn = "কুড ইউ প্লিজ...", meaningBn = "আপনি কি দয়া করে...",
            exampleTarget = "Could you please explain that example again?", exampleBn = "আপনি কি দয়া করে উদাহরণটি আবার বুঝিয়ে দেবেন?"
        ),
        VocabWord(
            id = "en_v6", language = StudyLanguage.ENGLISH, categoryBn = "স্পোকেন ফ্রেম",
            targetWord = "I'm trying to...", pronunciationBn = "আই অ্যাম ট্রায়িং টু...", meaningBn = "আমি ... করার চেষ্টা করছি",
            exampleTarget = "I'm trying to think directly in English.", exampleBn = "আমি সরাসরি ইংরেজিতে ভাবার চেষ্টা করছি।"
        ),
        VocabWord(
            id = "en_v7", language = StudyLanguage.ENGLISH, categoryBn = "স্পোকেন ফ্রেম",
            targetWord = "What I mean is", pronunciationBn = "হোয়াট আই মিন ইজ", meaningBn = "আমি যেটা বোঝাতে চাচ্ছি",
            exampleTarget = "What I mean is we should speak every day.", exampleBn = "আমি বোঝাতে চাচ্ছি আমাদের প্রতিদিন কথা বলা উচিত।"
        ),
        VocabWord(
            id = "en_v8", language = StudyLanguage.ENGLISH, categoryBn = "স্পোকেন ফ্রেম",
            targetWord = "Let me think", pronunciationBn = "লেট মি থিংক", meaningBn = "আমাকে একটু ভাবতে দিন",
            exampleTarget = "Let me think for a second about that question.", exampleBn = "প্রশ্নটি নিয়ে আমাকে এক সেকেন্ড ভাবতে দিন।"
        ),
        VocabWord(
            id = "en_v9", language = StudyLanguage.ENGLISH, categoryBn = "আত্মবিশ্বাস",
            targetWord = "Hesitate", pronunciationBn = "হেজিটেট", meaningBn = "দ্বিধা করা / ইতস্তত করা",
            exampleTarget = "Try not to hesitate when answering aloud.", exampleBn = "জোরে উত্তর দেওয়ার সময় দ্বিধা না করার চেষ্টা করুন।"
        ),
        VocabWord(
            id = "en_v10", language = StudyLanguage.ENGLISH, categoryBn = "আত্মবিশ্বাস",
            targetWord = "Fluency", pronunciationBn = "ফ্লুয়েন্সি", meaningBn = "সাবলীলতা / অনর্গল বলা",
            exampleTarget = "Fluency comes from active speaking, not silence.", exampleBn = "সাবলীলতা আসে সক্রিয়ভাবে কথা বলার মাধ্যমে, নীরবতায় নয়।"
        ),
        VocabWord(
            id = "en_v11", language = StudyLanguage.ENGLISH, categoryBn = "আত্মবিশ্বাস",
            targetWord = "Approach", pronunciationBn = "অ্যাপ্রোচ", meaningBn = "পদ্ধতি / দৃষ্টিভঙ্গি",
            exampleTarget = "This speaking approach feels natural and calm.", exampleBn = "কথা বলার এই পদ্ধতিটি সহজ ও স্বাভাবিক মনে হচ্ছে।"
        ),
        VocabWord(
            id = "en_v12", language = StudyLanguage.ENGLISH, categoryBn = "আত্মবিশ্বাস",
            targetWord = "Consistent", pronunciationBn = "কনসিস্টেন্ট", meaningBn = "ধারাবাহিক / নিয়মিত",
            exampleTarget = "Stay consistent for ten minutes every single day.", exampleBn = "প্রতিদিন মাত্র দশ মিনিট ধারাবাহিক থাকুন।"
        )
    )
}
