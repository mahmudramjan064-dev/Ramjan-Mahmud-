package com.example.data

internal val englishDialoguesPart1: List<SpeakingScenario> = listOf(
    // 1. পরিচিতি ও সালাম — Dialogue 1 (10 lines)
    SpeakingScenario(
        id = "en_conv_01",
        language = StudyLanguage.ENGLISH,
        categoryBn = "পরিচিতি ও সালাম",
        titleBn = "প্রথম সালাম ও পরিচিতি",
        subtitleBn = "আত্মপরিচয় ও কুশল বিনিময়",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c1_1", TEACHER_NAME_BN, false, "Assalamu alaikum! Welcome to our speaking class.", "আসসালামু আলাইকুম! ওয়েলকাম টু আওয়ার স্পিকিং ক্লাস।", "আসসালামু আলাইকুম! আমাদের কথোপকথন ক্লাসে স্বাগতম।"),
            DialogueLine("en_c1_2", "শিক্ষার্থী", true, "Wa alaikumus salam, Sir! Thank you so much.", "ওয়া আলাইকুমুস সালাম, স্যার! থ্যাংক ইউ সো মাচ।", "ওয়া আলাইকুমুস সালাম, স্যার! আপনাকে অনেক ধন্যবাদ।"),
            DialogueLine("en_c1_3", TEACHER_NAME_BN, false, "How are you doing today?", "হাউ আর ইউ ডুয়িং টুডে?", "আজ আপনি কেমন আছেন?"),
            DialogueLine("en_c1_4", "শিক্ষার্থী", true, "I am doing very well, Alhamdulillah. How about you?", "আই অ্যাম ডুয়িং ভেরি ওয়েল, আলহামদুলিল্লাহ। হাউ অ্যাবাউট ইউ?", "আমি খুব ভালো আছি, আলহামদুলিল্লাহ। আপনি কেমন আছেন?"),
            DialogueLine("en_c1_5", TEACHER_NAME_BN, false, "I am great, thank you. Where are you from?", "আই অ্যাম গ্রেট, থ্যাংক ইউ। হোয়্যার আর ইউ ফ্রম?", "আমি ভালো আছি, ধন্যবাদ। আপনি কোথা থেকে এসেছেন?"),
            DialogueLine("en_c1_6", "শিক্ষার্থী", true, "I am from Bangladesh, and I live in Dhaka.", "আই অ্যাম ফ্রম বাংলাদেশ, অ্যান্ড আই লিভ ইন ঢাকা।", "আমি বাংলাদেশ থেকে এসেছি এবং ঢাকায় থাকি।"),
            DialogueLine("en_c1_7", TEACHER_NAME_BN, false, "That is wonderful! Why do you want to learn English?", "দ্যাট ইজ ওয়ান্ডারফুল! হোয়াই ডু ইউ ওয়ান্ট টু লার্ন ইংলিশ?", "দারুণ! আপনি কেন ইংরেজি শিখতে চান?"),
            DialogueLine("en_c1_8", "শিক্ষার্থী", true, "I want to read better and speak with confidence.", "আই ওয়ান্ট টু রিড বেটার অ্যান্ড স্পিক উইথ কনফিডেন্স।", "আমি ভালোভাবে পড়তে এবং আত্মবিশ্বাসের সাথে কথা বলতে চাই।"),
            DialogueLine("en_c1_9", TEACHER_NAME_BN, false, "You have a great goal. Let us practice together every day.", "ইউ হ্যাভ আ গ্রেট গোল। লেট আস প্র্যাকটিস টুগেদার এভরি ডে।", "আপনার লক্ষ্য খুব সুন্দর। চলুন প্রতিদিন একসাথে অনুশীলন করি।"),
            DialogueLine("en_c1_10", "শিক্ষার্থী", true, "Yes, Sir! I am excited to learn from you.", "ইয়েস, স্যার! আই অ্যাম এক্সাইটেড টু লার্ন ফ্রম ইউ।", "জি স্যার! আপনার কাছ থেকে শেখার জন্য আমি খুবই উৎসাহী।")
        )
    ),
    // 2. পরিচিতি ও সালাম — Dialogue 2 (10 lines)
    SpeakingScenario(
        id = "en_conv_02",
        language = StudyLanguage.ENGLISH,
        categoryBn = "পরিচিতি ও সালাম",
        titleBn = "সকালের কুশল ও খোঁজখবর",
        subtitleBn = "পরিবার ও নতুন দিনের প্রস্তুতি নিয়ে কথা",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c2_1", TEACHER_NAME_BN, false, "Good morning! Did you sleep well last night?", "গুড মর্নিং! ডিড ইউ স্লিপ ওয়েল লাস্ট নাইট?", "সুপ্রভাত! গত রাতে কি ভালো ঘুম হয়েছে?"),
            DialogueLine("en_c2_2", "শিক্ষার্থী", true, "Good morning, Sir! Yes, I slept very peacefully.", "গুড মর্নিং, স্যার! ইয়েস, আই স্লেপ্ট ভেরি পিসফুলি।", "সুপ্রভাত স্যার! জি, খুব শান্তিতে ঘুম হয়েছে।"),
            DialogueLine("en_c2_3", TEACHER_NAME_BN, false, "How is everyone in your family?", "হাউ ইজ এভরিওয়ান ইন ইয়োর ফ্যামিলি?", "আপনার পরিবারের সবাই কেমন আছেন?"),
            DialogueLine("en_c2_4", "শিক্ষার্থী", true, "Everyone is healthy and sends you their warm greetings.", "এভরিওয়ান ইজ হেলদি অ্যান্ড সেন্ডস ইউ দেয়ার ওয়ার্ম গ্রিটিংস।", "সবাই সুস্থ আছেন এবং আপনাকে আন্তরিক সালাম জানিয়েছেন।"),
            DialogueLine("en_c2_5", TEACHER_NAME_BN, false, "Please give them my best regards as well.", "প্লিজ গিভ দেম মাই বেস্ট রিগার্ডস অ্যাজ ওয়েল।", "দয়া করে তাদেরকেও আমার সালাম পৌঁছে দেবেন।"),
            DialogueLine("en_c2_6", "শিক্ষার্থী", true, "I certainly will, Sir. Thank you for asking.", "আই সার্টেনলি উইল, স্যার। থ্যাংক ইউ ফর আস্কিং।", "অবশ্যই স্যার। খোঁজ নেওয়ার জন্য ধন্যবাদ।"),
            DialogueLine("en_c2_7", TEACHER_NAME_BN, false, "Did you review yesterday's vocabulary?", "ডিড ইউ রিভিউ ইয়েস্টারডেজ ভোকাবুলারি?", "আপনি কি গতকালের শব্দগুলো রিভিশন দিয়েছেন?"),
            DialogueLine("en_c2_8", "শিক্ষার্থী", true, "Yes, I practiced reading them aloud this morning.", "ইয়েস, আই প্র্যাকটিসড রিডিং দেম অ্যালাউড দিস মর্নিং।", "জি, আজ সকালে আমি সেগুলো জোরে পড়ে চর্চা করেছি।"),
            DialogueLine("en_c2_9", TEACHER_NAME_BN, false, "Excellent habit! Let us begin today's conversation.", "এক্সেলেন্ট হ্যাবিট! লেট আস বিগিন টুডেজ কনভারসেশন।", "চমৎকার অভ্যাস! চলুন আজকের কথোপকথন শুরু করি।"),
            DialogueLine("en_c2_10", "শিক্ষার্থী", true, "I am completely ready to start now.", "আই অ্যাম কমপ্লিটলি রেডি টু স্টার্ট নাউ।", "আমি এখন শুরু করার জন্য সম্পূর্ণ প্রস্তুত।")
        )
    ),
    // 3. মাদ্রাসা ও ক্লাসরুম — Dialogue 3 (12 lines)
    SpeakingScenario(
        id = "en_conv_03",
        language = StudyLanguage.ENGLISH,
        categoryBn = "মাদ্রাসা ও ক্লাসরুম",
        titleBn = "ক্লাসে নতুন পাঠ ও প্রশ্নোত্তর",
        subtitleBn = "অর্থ জানতে চাওয়া ও বাড়ির কাজ নেওয়া",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c3_1", TEACHER_NAME_BN, false, "Please open your textbook to page twelve.", "প্লিজ ওপেন ইয়োর টেক্সটবুক টু পেজ টুয়েলভ।", "দয়া করে আপনার পাঠ্যবইয়ের বারো নম্বর পৃষ্ঠা খুলুন।"),
            DialogueLine("en_c3_2", "শিক্ষার্থী", true, "Excuse me, Sir. Could you repeat the page number?", "এক্সকিউজ মি, স্যার। কুড ইউ রিপিট দ্য পেজ নাম্বার?", "ক্ষমা করবেন স্যার, পৃষ্ঠা নম্বরটা কি আবার বলবেন?"),
            DialogueLine("en_c3_3", TEACHER_NAME_BN, false, "Sure, it is page twelve. The topic is Respecting Time.", "শিওর, ইট ইজ পেজ টুয়েলভ। দ্য টপিক ইজ রেসপেক্টিং টাইম।", "অবশ্যই, বারো নম্বর পৃষ্ঠা। আজকের বিষয় হলো সময়ের মূল্যায়ন।"),
            DialogueLine("en_c3_4", "শিক্ষার্থী", true, "I found it. What does the word valuable mean?", "আই ফাউন্ড ইট। হোয়াট ডাজ দ্য ওয়ার্ড ভ্যালুয়েবল মিন?", "পেয়েছি। 'ভ্যালুয়েবল' শব্দের অর্থ কী?"),
            DialogueLine("en_c3_5", TEACHER_NAME_BN, false, "It means something very precious and useful.", "ইট মিনস সামথিং ভেরি প্রেশাস অ্যান্ড ইউজফুল।", "এর অর্থ খুব মূল্যবান ও উপকারী কিছু।"),
            DialogueLine("en_c3_6", "শিক্ষার্থী", true, "Thank you, now it is crystal clear to me.", "থ্যাংক ইউ, নাউ ইট ইজ ক্রিস্টাল ক্লিয়ার টু মি।", "ধন্যবাদ, এখন আমার কাছে একদম পরিষ্কার।"),
            DialogueLine("en_c3_7", TEACHER_NAME_BN, false, "Could you read the first sentence aloud, please?", "কুড ইউ রিড দ্য ফার্স্ট সেন্টেন্স অ্যালাউড, প্লিজ?", "দয়া করে প্রথম বাক্যটি কি জোরে পড়বেন?"),
            DialogueLine("en_c3_8", "শিক্ষার্থী", true, "Time is valuable, so we must use every hour wisely.", "টাইম ইজ ভ্যালুয়েবল, সো উই মাস্ট ইউজ এভরি আওয়ার ওয়াইজলি।", "সময় মূল্যবান, তাই আমাদের প্রতিটি ঘণ্টা বুদ্ধিমানের মতো কাজে লাগাতে হবে।"),
            DialogueLine("en_c3_9", TEACHER_NAME_BN, false, "Well done! Your pronunciation was very clear.", "ওয়েল ডান! ইয়োর প্রোনাউন্সিয়েশন ওয়াজ ভেরি ক্লিয়ার।", "সাবাশ! আপনার উচ্চারণ খুব স্পষ্ট ছিল।"),
            DialogueLine("en_c3_10", "শিক্ষার্থী", true, "Do we have any homework for tomorrow?", "ডু উই হ্যাভ এনি হোমওয়ার্ক ফর টুমরো?", "আগামীকালের জন্য কি কোনো বাড়ির কাজ আছে?"),
            DialogueLine("en_c3_11", TEACHER_NAME_BN, false, "Yes, please write five short sentences about your day.", "ইয়েস, প্লিজ রাইট ফাইভ শর্ট সেন্টেন্সেস অ্যাবাউট ইয়োর ডে।", "জি, আপনার দিনটি নিয়ে পাঁচটি ছোট বাক্য লিখে আনবেন।"),
            DialogueLine("en_c3_12", "শিক্ষার্থী", true, "I will finish it carefully before our next class.", "আই উইল ফিনিশ ইট কেয়ারফুলি বিফোর আওয়ার নেক্সট ক্লাস।", "পরবর্তী ক্লাসের আগে আমি যত্নসহকারে শেষ করব।")
        )
    ),
    // 4. মাদ্রাসা ও ক্লাসরুম — Dialogue 4 (10 lines)
    SpeakingScenario(
        id = "en_conv_04",
        language = StudyLanguage.ENGLISH,
        categoryBn = "মাদ্রাসা ও ক্লাসরুম",
        titleBn = "পরীক্ষার প্রস্তুতি ও পরামর্শ",
        subtitleBn = "শব্দ মনে রাখার সহজ কৌশল শেখা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine("en_c4_1", TEACHER_NAME_BN, false, "Our monthly test is next week. How is your preparation?", "আওয়ার মান্থলি টেস্ট ইজ নেক্সট উইক। হাউ ইজ ইয়োর প্রিপারেশন?", "আগামী সপ্তাহে আমাদের মাসিক পরীক্ষা। প্রস্তুতি কেমন চলছে?"),
            DialogueLine("en_c4_2", "শিক্ষার্থী", true, "I study every evening, but I sometimes forget new words.", "আই স্টাডি এভরি ইভনিং, বাট আই সামটাইমস ফরগেট নিউ ওয়ার্ডস।", "আমি প্রতিদিন সন্ধ্যায় পড়ি, কিন্তু মাঝে মাঝে নতুন শব্দ ভুলে যাই।"),
            DialogueLine("en_c4_3", TEACHER_NAME_BN, false, "That is normal. Try using each new word in a real sentence.", "দ্যাট ইজ নরমাল। ট্রাই ইউজিং ইচ নিউ ওয়ার্ড ইন আ রিয়েল সেন্টেন্স।", "এটি স্বাভাবিক। প্রতিটি নতুন শব্দ বাস্তব বাক্যে ব্যবহার করুন।"),
            DialogueLine("en_c4_4", "শিক্ষার্থী", true, "Should I also keep a small vocabulary notebook?", "শুড আই অলসো কিপ আ স্মল ভোকাবুলারি নোটবুক?", "আমার কি একটি ছোট শব্দভাণ্ডার খাতাও রাখা উচিত?"),
            DialogueLine("en_c4_5", TEACHER_NAME_BN, false, "Absolutely! Writing by hand strengthens your memory.", "অ্যাবসোলিউটলি! রাইটিং বাই হ্যান্ড স্ট্রেংদেনস ইয়োর মেমোরি।", "অবশ্যই! হাতে লিখলে স্মৃতিশক্তি আরও মজবুত হয়।"),
            DialogueLine("en_c4_6", "শিক্ষার্থী", true, "How many words should I aim to learn daily?", "হাউ মেনি ওয়ার্ডস শুড আই এইম টু লার্ন ডেইলি?", "প্রতিদিন কয়টি শব্দ শেখার লক্ষ্য রাখা উচিত?"),
            DialogueLine("en_c4_7", TEACHER_NAME_BN, false, "Five words a day with regular review works wonders.", "ফাইভ ওয়ার্ডস আ ডে উইথ রেগুলার রিভিউ ওয়ার্কস ওয়ান্ডার্স।", "নিয়মিত রিভিশনসহ দিনে পাঁচটি শব্দ দারুণ কাজ করে।"),
            DialogueLine("en_c4_8", "শিক্ষার্থী", true, "Thank you for this practical advice, Sir.", "থ্যাংক ইউ ফর দিস প্র্যাকটিক্যাল অ্যাডভাইস, স্যার।", "এই বাস্তবসম্মত পরামর্শের জন্য ধন্যবাদ স্যার।"),
            DialogueLine("en_c4_9", TEACHER_NAME_BN, false, "Stay calm and keep practicing. You will do very well.", "স্টে কাম অ্যান্ড কিপ প্র্যাকটিসিং। ইউ উইল ডু ভেরি ওয়েল।", "শান্ত থাকুন এবং অনুশীলন চালিয়ে যান। আপনি খুব ভালো করবেন।"),
            DialogueLine("en_c4_10", "শিক্ষার্থী", true, "I will follow your plan starting tonight.", "আই উইল ফলো ইয়োর প্ল্যান স্টার্টিং টুনাইট।", "আজ রাত থেকেই আমি আপনার পরিকল্পনা মেনে চলব।")
        )
    ),
    // 5. দৈনন্দিন জীবন ও পরিবার — Dialogue 5 (10 lines)
    SpeakingScenario(
        id = "en_conv_05",
        language = StudyLanguage.ENGLISH,
        categoryBn = "দৈনন্দিন জীবন ও পরিবার",
        titleBn = "সকাল থেকে রাতের রুটিন",
        subtitleBn = "পরিবার ও প্রতিদিনের অভ্যাসের বর্ণনা",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c5_1", TEACHER_NAME_BN, false, "What time do you usually wake up in the morning?", "হোয়াট টাইম ডু ইউ ইউজুয়ালি ওয়েক আপ ইন দ্য মর্নিং?", "আপনি সাধারণত সকালে কয়টায় ঘুম থেকে ওঠেন?"),
            DialogueLine("en_c5_2", "শিক্ষার্থী", true, "I wake up early at dawn for Fajr prayer.", "আই ওয়েক আপ আর্লি অ্যাট ডন ফর ফজর প্রেয়ার।", "আমি ফজরের নামাজের জন্য ভোরে ঘুম থেকে উঠি।"),
            DialogueLine("en_c5_3", TEACHER_NAME_BN, false, "That is a blessed start! What do you do next?", "দ্যাট ইজ আ ব্লেসড স্টার্ট! হোয়াট ডু ইউ ডু নেক্সট?", "খুবই বরকতময় শুরু! এরপর আপনি কী করেন?"),
            DialogueLine("en_c5_4", "শিক্ষার্থী", true, "I read for thirty minutes and have breakfast with my family.", "আই রিড ফর থার্টি মিনিটস অ্যান্ড হ্যাভ ব্রেকফাস্ট উইথ মাই ফ্যামিলি।", "আমি ত্রিশ মিনিট পড়ি এবং পরিবারের সাথে নাস্তা করি।"),
            DialogueLine("en_c5_5", TEACHER_NAME_BN, false, "Do you help your parents at home?", "ডু ইউ হেল্প ইয়োর প্যারেন্টস অ্যাট হোম?", "আপনি কি বাড়িতে বাবা-মাকে সাহায্য করেন?"),
            DialogueLine("en_c5_6", "শিক্ষার্থী", true, "Yes, I help tidy up and buy groceries with my father.", "ইয়েস, আই হেল্প টাইডি আপ অ্যান্ড বাই গ্রোসারিজ উইথ মাই ফাদার।", "জি, আমি ঘর গোছাতে সাহায্য করি ও বাবার সাথে বাজার করি।"),
            DialogueLine("en_c5_7", TEACHER_NAME_BN, false, "Serving parents brings peace and happiness to the home.", "সার্ভিং প্যারেন্টস ব্রিংস পিস অ্যান্ড হ্যাপিনেস টু দ্য হোম।", "বাবা-মায়ের সেবা ঘরে শান্তি ও আনন্দ নিয়ে আসে।"),
            DialogueLine("en_c5_8", TEACHER_NAME_BN, false, "And what time do you go to sleep at night?", "অ্যান্ড হোয়াট টাইম ডু ইউ গো টু স্লিপ অ্যাট নাইট?", "আর আপনি রাতে কয়টায় ঘুমাতে যান?"),
            DialogueLine("en_c5_9", "শিক্ষার্থী", true, "I try to sleep before ten thirty so I wake up fresh.", "আই ট্রাই টু স্লিপ বিফোর টেন থার্টি সো আই ওয়েক আপ ফ্রেশ।", "আমি সাড়ে দশটার আগে ঘুমানোর চেষ্টা করি যাতে সতেজ হয়ে উঠি।"),
            DialogueLine("en_c5_10", TEACHER_NAME_BN, false, "A disciplined routine truly makes every day peaceful.", "আ ডিসিপ্লিনড রুটিন ট্রুলি মেকস এভরি ডে পিসফুল।", "শৃঙ্খলাবদ্ধ রুটিন সত্যিই প্রতিটি দিনকে শান্তিপূর্ণ করে তোলে।")
        )
    )
)
