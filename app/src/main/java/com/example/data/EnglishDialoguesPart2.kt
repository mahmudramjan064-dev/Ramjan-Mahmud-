package com.example.data

internal val englishDialoguesPart2: List<SpeakingScenario> = listOf(
    // 6. বাজার ও কেনাকাটা — Dialogue 6 (10 lines)
    SpeakingScenario(
        id = "en_conv_06",
        language = StudyLanguage.ENGLISH,
        categoryBn = "বাজার ও কেনাকাটা",
        titleBn = "বই ও প্রয়োজনীয় কেনাকাটা",
        subtitleBn = "দাম জিজ্ঞাসা ও ভদ্র অনুরোধের অনুশীলন",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c6_1", TEACHER_NAME_BN, false, "Welcome to the bookstore! How can I help you today?", "ওয়েলকাম টু দ্য বুকস্টোর! হাউ ক্যান আই হেল্প ইউ টুডে?", "বইয়ের দোকানে স্বাগতম! আজ কীভাবে সাহায্য করতে পারি?"),
            DialogueLine("en_c6_2", "শিক্ষার্থী", true, "Hello, I am looking for a beginner English workbook.", "হ্যালো, আই অ্যাম লুকিং ফর আ বিগিনার ইংলিশ ওয়ার্কবুক।", "হ্যালো, আমি সহজ ইংরেজি অনুশীলন বই খুঁজছি।"),
            DialogueLine("en_c6_3", TEACHER_NAME_BN, false, "Right here! This edition includes audio practice exercises.", "রাইট হিয়ার! দিস এডিশন ইনক্লুডস অডিও প্র্যাকটিস এক্সারসাইজেস।", "এই যে এখানে! এই সংস্করণে অডিও অনুশীলনও আছে।"),
            DialogueLine("en_c6_4", "শিক্ষার্থী", true, "That sounds very helpful. How much does it cost?", "দ্যাট সাউন্ডস ভেরি হেল্পফুল। হাউ মাচ ডাজ ইট কস্ট?", "খুবই উপকারী মনে হচ্ছে। এটার দাম কত?"),
            DialogueLine("en_c6_5", TEACHER_NAME_BN, false, "It is two hundred and fifty taka.", "ইট ইজ টু হান্ড্রেড অ্যান্ড ফিফটি টাকা।", "এটার দাম দুই শত পঞ্চাশ টাকা।"),
            DialogueLine("en_c6_6", "শিক্ষার্থী", true, "Is there any student discount available today?", "ইজ দেয়ার এনি স্টুডেন্ট ডিসকাউন্ট অ্যাভেইলেবল টুডে?", "আজ শিক্ষার্থীদের জন্য কোনো ছাড় আছে কি?"),
            DialogueLine("en_c6_7", TEACHER_NAME_BN, false, "Yes, you can have it for two hundred taka.", "ইয়েস, ইউ ক্যান হ্যাভ ইট ফর টু হান্ড্রেড টাকা।", "জি, আপনি দুই শত টাকায় নিতে পারবেন।"),
            DialogueLine("en_c6_8", "শিক্ষার্থী", true, "Thank you! I will also take two notebooks and a blue pen.", "থ্যাংক ইউ! আই উইল অলসো টেক টু নোটবুকস অ্যান্ড আ ব্লু পেন।", "ধন্যবাদ! আমি দুটি খাতা এবং একটি নীল কলমও নেব।"),
            DialogueLine("en_c6_9", TEACHER_NAME_BN, false, "Your total comes to three hundred taka.", "ইয়োর টোটাল কামস টু থ্রি হান্ড্রেড টাকা।", "আপনার মোট বিল তিন শত টাকা হয়েছে।"),
            DialogueLine("en_c6_10", "শিক্ষার্থী", true, "Here is the payment. Thank you for your kindness!", "হিয়ার ইজ দ্য পেমেন্ট। থ্যাংক ইউ ফর ইয়োর কাইন্ডনেস!", "এই নিন টাকা। আপনার আন্তরিকতার জন্য ধন্যবাদ!")
        )
    ),
    // 7. ভ্রমণ ও দিকনির্দেশনা — Dialogue 7 (10 lines)
    SpeakingScenario(
        id = "en_conv_07",
        language = StudyLanguage.ENGLISH,
        categoryBn = "ভ্রমণ ও দিকনির্দেশনা",
        titleBn = "স্টেশন ও মসজিদের পথ জানা",
        subtitleBn = "রাস্তা জিজ্ঞাসা ও দিকনির্দেশনা বোঝা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine("en_c7_1", "শিক্ষার্থী", true, "Excuse me, is the train station far from here?", "এক্সকিউজ মি, ইজ দ্য ট্রেন স্টেশন ফার ফ্রম হিয়ার?", "ক্ষমা করবেন, রেলস্টেশন কি এখান থেকে দূরে?"),
            DialogueLine("en_c7_2", TEACHER_NAME_BN, false, "Not too far. It is about a ten-minute walk.", "নট টু ফার। ইট ইজ অ্যাবাউট আ টেন-মিনিট ওয়াক।", "খুব দূরে নয়। প্রায় দশ মিনিটের হাঁটা পথ।"),
            DialogueLine("en_c7_3", "শিক্ষার্থী", true, "Could you please tell me the easiest way to reach it?", "কুড ইউ প্লিজ টেল মি দ্য ইজিয়েস্ট ওয়ে টু রিচ ইট?", "দয়া করে যাওয়ার সবচেয়ে সহজ পথটি বলবেন?"),
            DialogueLine("en_c7_4", TEACHER_NAME_BN, false, "Walk straight ahead until you reach the central mosque.", "ওয়াক স্ট্রেট অ্যাহেড আনটিল ইউ রিচ দ্য সেন্ট্রাল মস্ক।", "কেন্দ্রীয় মসজিদ পর্যন্ত সোজা হেঁটে যান।"),
            DialogueLine("en_c7_5", "শিক্ষার্থী", true, "After the mosque, should I turn left or right?", "আফটার দ্য মস্ক, শুড আই টার্ন লেফট অর রাইট?", "মসজিদের পর কি বামে ঘুরব না ডানে?"),
            DialogueLine("en_c7_6", TEACHER_NAME_BN, false, "Turn right at the traffic light and walk two blocks.", "টার্ন রাইট অ্যাট দ্য ট্রাফিক লাইট অ্যান্ড ওয়াক টু ব্লকস।", "ট্রাফিক সিগন্যালে ডানে ঘুরে দুই ব্লক সামনে হাঁটুন।"),
            DialogueLine("en_c7_7", "শিক্ষার্থী", true, "Is there a bus stop nearby in case it rains?", "ইজ দেয়ার আ বাস স্টপ নিয়ারবাই ইন কেস ইট রেইনস?", "বৃষ্টি হলে আশেপাশে কোনো বাসস্টপ আছে কি?"),
            DialogueLine("en_c7_8", TEACHER_NAME_BN, false, "Yes, bus number five stops right beside the pharmacy.", "ইয়েস, বাস নাম্বার ফাইভ স্টপস রাইট বিসাইড দ্য ফার্মেসি।", "জি, পাঁচ নম্বর বাস ফার্মেসির পাশেই থামে।"),
            DialogueLine("en_c7_9", "শিক্ষার্থী", true, "Thank you so much for your clear directions!", "থ্যাংক ইউ সো মাচ ফর ইয়োর ক্লিয়ার ডিরেকশনস!", "পরিষ্কার দিকনির্দেশনার জন্য আপনাকে অনেক ধন্যবাদ!"),
            DialogueLine("en_c7_10", TEACHER_NAME_BN, false, "You are very welcome! Have a safe and pleasant journey.", "ইউ আর ভেরি ওয়েলকাম! হ্যাভ আ সেইফ অ্যান্ড প্লেজ্যান্ট জার্নি।", "আপনাকে স্বাগতম! আপনার যাত্রা নিরাপদ ও আনন্দদায়ক হোক।")
        )
    ),
    // 8. রেস্তোরাঁ ও খাবার — Dialogue 8 (10 lines)
    SpeakingScenario(
        id = "en_conv_08",
        language = StudyLanguage.ENGLISH,
        categoryBn = "রেস্তোরাঁ ও খাবার",
        titleBn = "রেস্তোরাঁয় খাবার অর্ডার",
        subtitleBn = "মেনু দেখা, খাবার চাওয়া ও বিল পরিশোধ",
        difficulty = Difficulty.BEGINNER,
        lines = listOf(
            DialogueLine("en_c8_1", TEACHER_NAME_BN, false, "Good afternoon! Welcome to our restaurant. Table for one?", "গুড আফটারনুন! ওয়েলকাম টু আওয়ার রেস্টুরেন্ট। টেবিল ফর ওয়ান?", "শুভ অপরাহ্ণ! আমাদের রেস্তোরাঁয় স্বাগতম। একজনের জন্য টেবিল?"),
            DialogueLine("en_c8_2", "শিক্ষার্থী", true, "Yes, please. May I look at the menu first?", "ইয়েস, প্লিজ। মে আই লুক অ্যাট দ্য মেনু ফার্স্ট?", "জি দয়া করে। আমি কি প্রথমে মেনুটি দেখতে পারি?"),
            DialogueLine("en_c8_3", TEACHER_NAME_BN, false, "Of course! Today's special is grilled chicken with rice.", "অব কোর্স! টুডেজ স্পেশাল ইজ গ্রিলড চিকেন উইথ রাইস।", "অবশ্যই! আজকের বিশেষ খাবার ভাত ও গ্রিলড মুরগি।"),
            DialogueLine("en_c8_4", "শিক্ষার্থী", true, "I would like grilled chicken, rice, and fresh salad.", "আই উড লাইক গ্রিলড চিকেন, রাইস, অ্যান্ড ফ্রেশ সালাদ।", "আমি গ্রিলড মুরগি, ভাত এবং তাজা সালাদ নেব।"),
            DialogueLine("en_c8_5", TEACHER_NAME_BN, false, "Would you like anything to drink with your meal?", "উড ইউ লাইক এনিথিং টু ড্রিঙ্ক উইথ ইয়োর মিল?", "খাবারের সাথে কি কিছু পান করতে চান?"),
            DialogueLine("en_c8_6", "শিক্ষার্থী", true, "A glass of cold water and tea without sugar, please.", "আ গ্লাস অব কোল্ড ওয়াটার অ্যান্ড টি উইদাউট সুগার, প্লিজ।", "দয়া করে এক গ্লাস ঠান্ডা পানি ও চিনি ছাড়া চা দিন।"),
            DialogueLine("en_c8_7", TEACHER_NAME_BN, false, "Coming right up! How was your meal?", "কামিং রাইট আপ! হাউ ওয়াজ ইয়োর মিল?", "এখনই নিয়ে আসছি! আপনার খাবার কেমন ছিল?"),
            DialogueLine("en_c8_8", "শিক্ষার্থী", true, "It was truly delicious and fresh, Alhamdulillah.", "ইট ওয়াজ ট্রুলি ডিলিশিয়াস অ্যান্ড ফ্রেশ, আলহামদুলিল্লাহ।", "এটি সত্যিই খুব সুস্বাদু ও তাজা ছিল, আলহামদুলিল্লাহ।"),
            DialogueLine("en_c8_9", TEACHER_NAME_BN, false, "I am happy to hear that. Shall I bring the bill?", "আই অ্যাম হ্যাপি টু হিয়ার দ্যাট। শ্যাল আই ব্রিং দ্য বিল?", "শুনে খুব খুশি হলাম। আমি কি বিলটি নিয়ে আসব?"),
            DialogueLine("en_c8_10", "শিক্ষার্থী", true, "Yes, thank you for your wonderful hospitality!", "ইয়েস, থ্যাংক ইউ ফর ইয়োর ওয়ান্ডারফুল হসপিটালিটি!", "জি, আপনার চমৎকার আতিথেয়তার জন্য ধন্যবাদ!")
        )
    ),
    // 9. ডাক্তার ও স্বাস্থ্য — Dialogue 9 (10 lines)
    SpeakingScenario(
        id = "en_conv_09",
        language = StudyLanguage.ENGLISH,
        categoryBn = "ডাক্তার ও স্বাস্থ্য",
        titleBn = "অসুস্থতা ও স্বাস্থ্য পরামর্শ",
        subtitleBn = "রোগের লক্ষণ বলা ও বিশ্রামের পরামর্শ",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine("en_c9_1", TEACHER_NAME_BN, false, "You look a little tired today. Are you feeling well?", "ইউ লুক আ লিটল টায়ার্ড টুডে। আর ইউ ফিলিং ওয়েল?", "আজ আপনাকে একটু ক্লান্ত দেখাচ্ছে। আপনি কি সুস্থ বোধ করছেন?"),
            DialogueLine("en_c9_2", "শিক্ষার্থী", true, "I have had a mild fever and headache since yesterday.", "আই হ্যাভ হ্যাড আ মাইল্ড ফিভার অ্যান্ড হেডেইক সিন্স ইয়েস্টারডে।", "গতকাল থেকে আমার হালকা জ্বর এবং মাথাব্যথা আছে।"),
            DialogueLine("en_c9_3", TEACHER_NAME_BN, false, "I am sorry to hear that. Have you seen a doctor yet?", "আই অ্যাম সরি টু হিয়ার দ্যাট। হ্যাভ ইউ সিন আ ডক্টর ইয়েট?", "শুনে দুঃখিত হলাম। আপনি কি ডাক্তার দেখিয়েছেন?"),
            DialogueLine("en_c9_4", "শিক্ষার্থী", true, "Yes, the doctor checked me and gave me some medicine.", "ইয়েস, দ্য ডক্টর চেকড মি অ্যান্ড গেভ মি সাম মেডিসিন।", "জি, ডাক্তার আমাকে পরীক্ষা করেছেন ও কিছু ওষুধ দিয়েছেন।"),
            DialogueLine("en_c9_5", TEACHER_NAME_BN, false, "How often do you need to take the medicine?", "হাউ অফেন ডু ইউ নিড টু টেক দ্য মেডিসিন?", "আপনাকে কতবার ওষুধ খেতে হবে?"),
            DialogueLine("en_c9_6", "শিক্ষার্থী", true, "Three times a day after meals with plenty of water.", "থ্রি টাইমস আ ডে আফটার মিলস উইথ প্লেন্টি অব ওয়াটার।", "খাবারের পর দিনে তিনবার পর্যাপ্ত পানিসহ।"),
            DialogueLine("en_c9_7", TEACHER_NAME_BN, false, "Make sure you get enough rest and avoid cold drinks.", "মেক শিওর ইউ গেট এনাফ রেস্ট অ্যান্ড অ্যাভয়েড কোল্ড ড্রিঙ্কস।", "যথেষ্ট বিশ্রাম নেবেন এবং ঠান্ডা পানীয় এড়িয়ে চলবেন।"),
            DialogueLine("en_c9_8", "শিক্ষার্থী", true, "Please keep me in your prayers for a quick recovery.", "প্লিজ কিপ মি ইন ইয়োর প্রেয়ার্স ফর আ কুইক রিকভারি।", "দয়া করে আমার দ্রুত সুস্থতার জন্য দোয়া করবেন।"),
            DialogueLine("en_c9_9", TEACHER_NAME_BN, false, "May Allah grant you complete healing very soon.", "মে আল্লাহ গ্রান্ট ইউ কমপ্লিট হিলিং ভেরি সুন।", "আল্লাহ আপনাকে খুব দ্রুত পূর্ণ সুস্থতা দান করুন।"),
            DialogueLine("en_c9_10", "শিক্ষার্থী", true, "Ameen, thank you so much for caring, Sir.", "আমিন, থ্যাংক ইউ সো মাচ ফর কেয়ারিং, স্যার।", "আমিন, এত খোঁজ নেওয়ার জন্য অনেক ধন্যবাদ স্যার।")
        )
    ),
    // 10. ফোনালাপ — Dialogue 10 (10 lines)
    SpeakingScenario(
        id = "en_conv_10",
        language = StudyLanguage.ENGLISH,
        categoryBn = "ফোনালাপ",
        titleBn = "ফোনে কুশল ও সময় নির্ধারণ",
        subtitleBn = "শিক্ষকের সাথে সাক্ষাতের সময় ঠিক করা",
        difficulty = Difficulty.INTERMEDIATE,
        lines = listOf(
            DialogueLine("en_c10_1", TEACHER_NAME_BN, false, "Assalamu alaikum, hello! Who is speaking?", "আসসালামু আলাইকুম, হ্যালো! হু ইজ স্পিকিং?", "আসসালামু আলাইকুম, হ্যালো! কে বলছেন?"),
            DialogueLine("en_c10_2", "শিক্ষার্থী", true, "Wa alaikumus salam, Sir. This is your student calling.", "ওয়া আলাইকুমুস সালাম, স্যার। দিস ইজ ইয়োর স্টুডেন্ট কলিং।", "ওয়া আলাইকুমুস সালাম স্যার। আমি আপনার শিক্ষার্থী বলছি।"),
            DialogueLine("en_c10_3", TEACHER_NAME_BN, false, "Oh hello! Can you hear my voice clearly?", "ওহ হ্যালো! ক্যান ইউ হিয়ার মাই ভয়েস ক্লিয়ারলি?", "ওহ হ্যালো! আপনি কি আমার কণ্ঠ পরিষ্কার শুনতে পাচ্ছেন?"),
            DialogueLine("en_c10_4", "শিক্ষার্থী", true, "Yes, the line is very clear. Are you free tomorrow?", "ইয়েস, দ্য লাইন ইজ ভেরি ক্লিয়ার। আর ইউ ফ্রি টুমরো?", "জি, লাইন খুব পরিষ্কার। আগামীকাল আপনি কি ফ্রি আছেন?"),
            DialogueLine("en_c10_5", TEACHER_NAME_BN, false, "Yes, I am free at four o'clock in the afternoon.", "ইয়েস, আই অ্যাম ফ্রি অ্যাট ফোর ও'ক্লক ইন দ্য আফটারনুন।", "জি, আমি বিকেল চারটায় ফ্রি আছি।"),
            DialogueLine("en_c10_6", "শিক্ষার্থী", true, "I would like to practice our new speaking lesson.", "আই উড লাইক টু প্র্যাকটিস আওয়ার নিউ স্পিকিং লেসন।", "আমি আমাদের নতুন কথোপকথন পাঠটি চর্চা করতে চাই।"),
            DialogueLine("en_c10_7", TEACHER_NAME_BN, false, "Perfect! Please meet me in the classroom at four.", "পারফেক্ট! প্লিজ মিট মি ইন দ্য ক্লাসরুম অ্যাট ফোর।", "দারুণ! বিকেল চারটায় ক্লাসরুমে দেখা করবেন।"),
            DialogueLine("en_c10_8", "শিক্ষার্থী", true, "I will be there right on time, InshaAllah.", "আই উইল বি দেয়ার রাইট অন টাইম, ইনশাআল্লাহ।", "ইনশাআল্লাহ আমি ঠিক সময়ে সেখানে থাকব।"),
            DialogueLine("en_c10_9", TEACHER_NAME_BN, false, "See you tomorrow then. Take care!", "সি ইউ টুমরো দেন। টেক কেয়ার!", "তাহলে আগামীকাল দেখা হবে। ভালো থাকবেন!"),
            DialogueLine("en_c10_10", "শিক্ষার্থী", true, "Thank you, Sir. Assalamu alaikum!", "থ্যাংক ইউ, স্যার। আসসালামু আলাইকুম!", "ধন্যবাদ স্যার। আসসালামু আলাইকুম!")
        )
    )
)
