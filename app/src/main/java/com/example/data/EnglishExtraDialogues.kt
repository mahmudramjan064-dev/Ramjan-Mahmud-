package com.example.data

internal val englishExtraDialogues: List<SpeakingScenario> = listOf(
    SpeakingScenario(
        id = "en_conv_biz_meeting",
        language = StudyLanguage.ENGLISH,
        categoryBn = "অফিস ও ব্যবসা",
        titleBn = "টিম মিটিং ও ক্লায়েন্ট নেগোসিয়েশন",
        subtitleBn = "সময়সীমা, বাজেট ও ভদ্র সমঝোতা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine(
                id = "en_bm_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Thanks for joining today. Could we start by reviewing the project timeline?",
                pronunciationBn = "থ্যাংকস ফর জয়েনিং টুডে। কুড উই স্টার্ট বাই রিভিউয়িং দ্য প্রজেক্ট টাইমলাইন?",
                meaningBn = "আজ যোগ দেওয়ার জন্য ধন্যবাদ। আমরা কি প্রজেক্টের সময়সূচি দেখে শুরু করতে পারি?"
            ),
            DialogueLine(
                id = "en_bm_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "Certainly. If we move the deadline by three days, we can guarantee higher quality.",
                pronunciationBn = "সার্টেইনলি। ইফ উই মুভ দ্য ডেডলাইন বাই থ্রি ডেজ, উই ক্যান গ্যারান্টি হায়ার কোয়ালিটি।",
                meaningBn = "অবশ্যই। আমরা যদি সময়সীমা তিন দিন পিছিয়ে দিই, তবে আরও ভালো মান নিশ্চিত করতে পারব।"
            ),
            DialogueLine(
                id = "en_bm_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "I see your point, though our budget and schedule are quite tight this month.",
                pronunciationBn = "আই সি ইয়োর পয়েন্ট, দো আওয়ার বাজেট অ্যান্ড শিডিউল আর কোয়াইট টাইট দিস মান্থ।",
                meaningBn = "আমি আপনার কথা বুঝছি, তবে এই মাসে আমাদের বাজেট ও সময়সূচি বেশ আঁটসাঁট।"
            ),
            DialogueLine(
                id = "en_bm_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "That makes sense. Let's deliver phase one on Friday and follow up by email.",
                pronunciationBn = "দ্যাট মেকস সেন্স। লেটস ডেলিভার ফেজ ওয়ান অন ফ্রাইডে অ্যান্ড ফলো আপ বাই ইমেইল।",
                meaningBn = "যুক্তিযুক্ত কথা। চলুন প্রথম ধাপ শুক্রবারে হস্তান্তর করি এবং ইমেইলে নিশ্চিত করি।"
            )
        )
    ),
    SpeakingScenario(
        id = "en_conv_biz_interview",
        language = StudyLanguage.ENGLISH,
        categoryBn = "অফিস ও ব্যবসা",
        titleBn = "চাকরির ইন্টারভিউ ও প্রেজেন্টেশন",
        subtitleBn = "নিজের শক্তি ও অর্জন আত্মবিশ্বাসে বলা",
        difficulty = Difficulty.ADVANCED,
        lines = listOf(
            DialogueLine(
                id = "en_bi_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Welcome! What sets you apart from other candidates for this role?",
                pronunciationBn = "ওয়েলকাম! হোয়াট সেটস ইউ অ্যাপার্ট ফ্রম আদার ক্যান্ডিডেটস ফর দিস রোল?",
                meaningBn = "স্বাগতম! এই পদের অন্য প্রার্থীদের থেকে আপনাকে কোন বিষয়টি আলাদা করে?"
            ),
            DialogueLine(
                id = "en_bi_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "What sets me apart is staying calm under pressure and solving problems clearly.",
                pronunciationBn = "হোয়াট সেটস মি অ্যাপার্ট ইজ স্টেয়িং কাম আন্ডার প্রেশার অ্যান্ড সলভিং প্রবলেমস ক্লিয়ারলি।",
                meaningBn = "যা আমাকে আলাদা করে তা হলো চাপের মধ্যেও শান্ত থাকা এবং স্পষ্টভাবে সমস্যা সমাধান করা।"
            ),
            DialogueLine(
                id = "en_bi_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Great answer! Could you walk me through one project you are proud of?",
                pronunciationBn = "গ্রেট আনসার! কুড ইউ ওয়াক মি থ্রু ওয়ান প্রজেক্ট ইউ আর প্রাউড অব?",
                meaningBn = "চমৎকার উত্তর! আপনি গর্বিত এমন একটি প্রজেক্ট সম্পর্কে আমাকে ধাপে ধাপে বলবেন কি?"
            ),
            DialogueLine(
                id = "en_bi_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "Sure. In my previous role, I improved client satisfaction by twenty percent.",
                pronunciationBn = "শিওর। ইন মাই প্রিভিয়াস রোল, আই ইমপ্রুভড ক্লায়েন্ট স্যাটিসফ্যাকশন বাই টোয়েন্টি পারসেন্ট।",
                meaningBn = "অবশ্যই। আমার আগের দায়িত্বে আমি গ্রাহক সন্তুষ্টি বিশ শতাংশ বৃদ্ধি করেছিলাম।"
            )
        )
    ),
    SpeakingScenario(
        id = "en_conv_travel_airport",
        language = StudyLanguage.ENGLISH,
        categoryBn = "ভ্রমণ ও আন্তর্জাতিক",
        titleBn = "বিমানবন্দর ইমিগ্রেশন ও হোটেল চেক-ইন",
        subtitleBn = "ভ্রমণের উদ্দেশ্য, সিট ও বুকিং নিশ্চিত করা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine(
                id = "en_ta_1", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "May I see your passport? What is the purpose of your visit?",
                pronunciationBn = "মে আই সি ইয়োর পাসপোর্ট? হোয়াট ইজ দ্য পারপাস অব ইয়োর ভিজিট?",
                meaningBn = "আমি কি আপনার পাসপোর্ট দেখতে পারি? আপনার ভ্রমণের উদ্দেশ্য কী?"
            ),
            DialogueLine(
                id = "en_ta_2", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "Here it is. I'm traveling for a conference and staying for five nights.",
                pronunciationBn = "হিয়ার ইট ইজ। আই অ্যাম ট্রাভেলিং ফর আ কনফারেন্স অ্যান্ড স্টেয়িং ফর ফাইভ নাইটস।",
                meaningBn = "এই নিন। আমি একটি সম্মেলনের জন্য যাচ্ছি এবং পাঁচ রাত থাকব।"
            ),
            DialogueLine(
                id = "en_ta_3", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Enjoy your stay! Do you have a hotel reservation ready?",
                pronunciationBn = "এনজয় ইয়োর স্টে! ডু ইউ হ্যাভ আ হোটেল রিজার্ভেশন রেডি?",
                meaningBn = "আপনার ভ্রমণ শুভ হোক! আপনার কি হোটেল বুকিং করা আছে?"
            ),
            DialogueLine(
                id = "en_ta_4", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "Yes, I have a reservation under my name near the city center.",
                pronunciationBn = "ইয়েস, আই হ্যাভ আ রিজার্ভেশন আন্ডার মাই নেইম নিয়ার দ্য সিটি সেন্টার।",
                meaningBn = "জি, শহরের কেন্দ্রের কাছে আমার নামে একটি বুকিং করা আছে।"
            )
        )
    ),
    SpeakingScenario(
        id = "en_conv_travel_emergency",
        language = StudyLanguage.ENGLISH,
        categoryBn = "ভ্রমণ ও আন্তর্জাতিক",
        titleBn = "জরুরি সহায়তা ও সাংস্কৃতিক আলাপ",
        subtitleBn = "ব্যাগ হারানো ও বিদেশি বন্ধুর সাথে বন্ধুত্ব",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine(
                id = "en_te_1", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "Excuse me, I seem to have misplaced my bag. Could you help me report it?",
                pronunciationBn = "এক্সকিউজ মি, আই সিম টু হ্যাভ মিসপ্লেসড মাই ব্যাগ। কুড ইউ হেল্প মি রিপোর্ট ইট?",
                meaningBn = "মাফ করবেন, মনে হচ্ছে আমার ব্যাগটি হারিয়ে গেছে। এটি রিপোর্ট করতে সাহায্য করবেন কি?"
            ),
            DialogueLine(
                id = "en_te_2", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Of course, stay calm. Where did you last see it?",
                pronunciationBn = "অব কোর্স, স্টে কাম। হোয়্যার ডিড ইউ লাস্ট সি ইট?",
                meaningBn = "অবশ্যই, শান্ত থাকুন। আপনি শেষবার এটি কোথায় দেখেছিলেন?"
            ),
            DialogueLine(
                id = "en_te_3", speakerBn = "শিক্ষার্থী", isStudentTurn = true,
                targetText = "I left it near the waiting lounge. I really appreciate your quick help.",
                pronunciationBn = "আই লেফট ইট নিয়ার দ্য ওয়েটিং লাউঞ্জ। আই রিয়েলি অ্যাপ্রিশিয়েট ইয়োর কুইক হেল্প।",
                meaningBn = "আমি অপেক্ষার লাউঞ্জের কাছে রেখেছিলাম। আপনার দ্রুত সাহায্যের জন্য আন্তরিক ধন্যবাদ।"
            ),
            DialogueLine(
                id = "en_te_4", speakerBn = TEACHER_NAME_BN, isStudentTurn = false,
                targetText = "Glad we found it! I'd love to hear more about your hometown culture too.",
                pronunciationBn = "গ্ল্যাড উই ফাউন্ড ইট! আইড লাভ টু হিয়ার মোর অ্যাবাউট ইয়োর হোমটাউন কালচার টু।",
                meaningBn = "পেয়ে গেছি দেখে ভালো লাগল! আপনার এলাকার সংস্কৃতি সম্পর্কেও আরও শুনতে চাই।"
            )
        )
    )
)
