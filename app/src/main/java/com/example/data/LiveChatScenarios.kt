package com.example.data

object LiveChatScenarios {
    val all: List<LiveChatScenario> = listOf(
        LiveChatScenario(
            id = "sc_qasas_rawzatul",
            titleBn = "কাসাসুন নাবিয়্যিন ও রওজাতুল আদব",
            subtitleBn = "ধ্রুপদি গল্প থেকে কথোপকথন ও সরফ-নাহু",
            openingPromptAr = "আমাকে কাসাসুন নাবিয়্যিন অথবা রওজাতুল আদব ধাঁচের একটি ছোট হরকত ছাড়া আরবি বাক্য বা গল্পের অংশ বলো, তারপর সেই বিষয়ে সহজ আরবিতে প্রশ্ন করো।",
            openingPromptEn = "Let's discuss a timeless moral story about honesty, patience, and wise speech using natural English storytelling phrases."
        ),
        LiveChatScenario(
            id = "sc_modern_news",
            titleBn = "আধুনিক গল্প ও সংবাদ আলোচনা",
            subtitleBn = "সমসাময়িক বিষয়ে সাবলীল মতামত",
            openingPromptAr = "আধুনিক শিক্ষা, প্রযুক্তি বা পরিবেশ নিয়ে একটি সংক্ষিপ্ত সংবাদ-ধাঁচের প্রশ্ন আরবিতে (হরকতসহ) করে আমাকে মতামত প্রকাশ করতে উৎসাহিত করো।",
            openingPromptEn = "Share a short, interesting headline about modern technology, learning, or the environment, and ask for my opinion using 'From my perspective' or 'The way I see it'."
        ),
        LiveChatScenario(
            id = "sc_biz_meeting",
            titleBn = "মিটিং ও ক্লায়েন্ট নেগোসিয়েশন",
            subtitleBn = "বাজেট, সময়সীমা ও ভদ্র সমঝোতা",
            openingPromptAr = "তুমি একজন ক্লায়েন্ট। একটি প্রজেক্টের সময়সীমা ও মূল্য নিয়ে ভদ্রভাবে আরবিতে আলোচনা শুরু করো।",
            openingPromptEn = "You are a business client in a meeting. Discuss our project budget and timeline politely so I can practice negotiation phrases like 'We appreciate your offer, though...' and 'a fair compromise'."
        ),
        LiveChatScenario(
            id = "sc_email_to_speech",
            titleBn = "ইমেইল থেকে স্পোকেন ও প্রেজেন্টেশন",
            subtitleBn = "অফিসিয়াল ফলো-আপ ও মূল বক্তব্য বলা",
            openingPromptAr = "আমি একটি অফিসিয়াল বার্তাকে স্বাভাবিক আরবি কথাবার্তায় বলতে চাই। আমাকে একটি পরিস্থিতি দিয়ে শুরু করো।",
            openingPromptEn = "Help me turn stiff office emails into natural spoken English—start by asking me to follow up on a proposal or walk you through a recent update."
        ),
        LiveChatScenario(
            id = "sc_nahw_practice",
            titleBn = "নাহু-সরফ ও এবারত অনুশীলন",
            subtitleBn = "হরকত ছাড়া বাক্য ও এরাব যাচাই",
            openingPromptAr = "তুমি আমাকে একটি ছোট হরকত ছাড়া আরবি বাক্য (নাহু-সরফের ফায়েল/মাফউল/হরফে জারসহ) দাও এবং আমি এর শেষ অক্ষরের হরকত (পেশ/যবর/যের) বললে তার মূল্যায়ন করো। শুরুতে সালাম দিয়ে প্রথম বাক্যটি দাও।",
            openingPromptEn = "Give me a natural daily situation in 1 short sentence and challenge me to respond using connectors like Actually, In my opinion, or Because."
        ),
        LiveChatScenario(
            id = "sc_connectors",
            titleBn = "কানেক্টর দিয়ে বাক্য জোড়া",
            subtitleBn = "লম্বা ও সাবলীল বাক্য বলা চর্চা",
            openingPromptAr = "আমার সাথে এমন একটি আরবি কথোপকথন শুরু করো যেখানে আমাকে لِأَنَّ, لٰكِنْ, عِنْدَمَا অথবা أُرِيدُ أَنْ ব্যবহার করে পূর্ণ বাক্যে উত্তর দিতে হবে।",
            openingPromptEn = "Let's practice building longer spoken English sentences using 'Actually', 'In my opinion', 'I'm trying to...', and 'Could you please...'. Ask me an easy warm-up question."
        ),
        LiveChatScenario(
            id = "sc_thought_bridge",
            titleBn = "ভাবনা থেকে অনর্গল বলা",
            subtitleBn = "দ্বিধা ভেঙে সরাসরি কথা বলা",
            openingPromptAr = "চলো আমরা আজকের পড়াশোনা ও দৈনন্দিন লক্ষ্য নিয়ে দ্বিধা ছাড়াই পূর্ণ আরবি বাক্যে কথা বলি। আমাকে সহজ একটি প্রশ্ন করে শুরু করো।",
            openingPromptEn = "I can read English well but freeze when speaking. Give me a warm, low-pressure conversation question about my day so I can practice answering out loud without hesitation."
        ),
        LiveChatScenario(
            id = "sc_opinion_debate",
            titleBn = "মতামত প্রকাশ ও যুক্তি",
            subtitleBn = "নিজের চিন্তা গুছিয়ে বলা",
            openingPromptAr = "বই পড়া বনাম বাস্তব অভিজ্ঞতা — এই বিষয়ে আমার মতামত জানতে চেয়ে আরবিতে কথোপকথন শুরু করো এবং আমাকে কারণ বলতে উৎসাহিত করো।",
            openingPromptEn = "Start a friendly discussion asking my opinion on learning from books versus practicing with people. Encourage me to give a reason using 'because' or 'in my opinion'."
        ),
        LiveChatScenario(
            id = "sc_cultural_emergency",
            titleBn = "ভ্রমণে জরুরি সহায়তা ও সংস্কৃতি",
            subtitleBn = "ব্যাগ হারানো ও আন্তর্জাতিক বন্ধুত্ব",
            openingPromptAr = "তুমি বিদেশি শহরের তথ্যকেন্দ্রের কর্মকর্তা। আমার ব্যাগ হারিয়ে গেছে—শান্তভাবে সাহায্য করো এবং আমাকে আরবিতে বর্ণনা দিতে বলো।",
            openingPromptEn = "First help me calmly report a misplaced bag at an airport, or ask me about my hometown culture and traditions like an international friend."
        ),
        LiveChatScenario(
            id = "sc_teacher",
            titleBn = "শিক্ষকের সাথে পরামর্শ",
            subtitleBn = "এবারত পড়া ও ফ্লুয়েন্সি টিপস",
            openingPromptAr = "তুমি একজন সদয় শিক্ষক। আমি হরকত ছাড়া আরবি এবারত পড়া ও বলার উন্নতির জন্য তোমার পরামর্শ নিতে এসেছি। আমাকে স্বাগত জানিয়ে শুরু করো।",
            openingPromptEn = "You are a supportive speaking coach. I am asking how to turn my passive English reading into fluent speaking. Welcome me and ask one question."
        ),
        LiveChatScenario(
            id = "sc_friends",
            titleBn = "বন্ধুদের সাথে প্রাণবন্ত আড্ডা",
            subtitleBn = "সপ্তাহের গল্প ও মতামত",
            openingPromptAr = "চলো আমরা দুই বন্ধুর মতো আজকের দিন ও শখ নিয়ে স্বাভাবিক আধুনিক আরবিতে গল্প করি। আমাকে প্রশ্ন করে শুরু করো।",
            openingPromptEn = "Let's chat like two supportive friends catching up about our week, hobbies, and goals in natural everyday English."
        ),
        LiveChatScenario(
            id = "sc_interview",
            titleBn = "চাকরির ইন্টারভিউ",
            subtitleBn = "আত্মবিশ্বাসী ও গোছানো উত্তর",
            openingPromptAr = "তুমি একজন সাক্ষাৎকার গ্রহণকারী। আমাকে নিজের দক্ষতা ও ভবিষ্যৎ লক্ষ্য নিয়ে পূর্ণ আরবি বাক্যে বলার সুযোগ দাও।",
            openingPromptEn = "You are conducting a friendly job interview. Greet me and ask me to tell you about myself and what I'm currently trying to improve."
        ),
        LiveChatScenario(
            id = "sc_airport",
            titleBn = "বিমানবন্দরে কথা বলা",
            subtitleBn = "চেক-ইন, বোর্ডিং ও ইমিগ্রেশন",
            openingPromptAr = "তুমি বিমানবন্দরের চেক-ইন অফিসার। আমি ভ্রমণ করছি। পাসপোর্ট ও টিকিট চেয়ে আরবিতে কথোপকথন শুরু করো।",
            openingPromptEn = "You are an airport check-in officer and I am a traveler. Ask for my passport and politely check my travel details."
        ),
        LiveChatScenario(
            id = "sc_doctor",
            titleBn = "ডাক্তারের সাথে পরামর্শ",
            subtitleBn = "উপসর্গ বর্ণনা ও প্রশ্ন করা",
            openingPromptAr = "তুমি একজন যত্নশীল ডাক্তার। আমি ক্লিনিকে এসেছি। আরবিতে আমাকে জিজ্ঞাসা করো আমার কী সমস্যা হচ্ছে এবং কবে থেকে।",
            openingPromptEn = "You are a caring doctor at a clinic. Ask me what symptoms I've been feeling and how long it has lasted."
        ),
        LiveChatScenario(
            id = "sc_restaurant",
            titleBn = "রেস্তোরাঁয় অর্ডার ও আলাপ",
            subtitleBn = "ভদ্র অনুরোধ ও পছন্দ জানানো",
            openingPromptAr = "তুমি একটি রেস্তোরাঁর ভদ্র ওয়েটার। আমাকে স্বাগত জানিয়ে আরবিতে জানতে চাও আমি কী অর্ডার করতে চাই।",
            openingPromptEn = "You are a polite waiter at a restaurant. Welcome me and let me practice polite requests like 'Could you please...'."
        ),
        LiveChatScenario(
            id = "sc_bookfair",
            titleBn = "বইমেলায় বই আলোচনা",
            subtitleBn = "পছন্দের বই ও সুপারিশ",
            openingPromptAr = "তুমি বইমেলার একজন বিক্রেতা। আমি একটি উপকারী আরবি বই খুঁজছি। আমার আগ্রহ জেনে বই সুপারিশ করো।",
            openingPromptEn = "You are a friendly bookseller at a book fair. Ask me what topics I enjoy reading and why."
        ),
        LiveChatScenario(
            id = "sc_hotel",
            titleBn = "হোটেল বুকিং ও সুবিধা",
            subtitleBn = "রুম রিজার্ভেশন ও অনুরোধ",
            openingPromptAr = "তুমি হোটেলের রিসেপশনিস্ট। আমি একটি রুম নিতে চাই। আরবিতে কয় রাত থাকব তা জিজ্ঞাসা করে শুরু করো।",
            openingPromptEn = "You are a hotel receptionist. Welcome me and ask about my stay preferences so I can practice polite questions."
        ),
        LiveChatScenario(
            id = "sc_station",
            titleBn = "ভ্রমণের টিকিট ও সময়",
            subtitleBn = "গন্তব্য, সময় ও পরিকল্পনা",
            openingPromptAr = "তুমি রেলস্টেশনের টিকিট কাউন্টারে আছ। আমি কোথায় যেতে চাই এবং কখন যাত্রা করব তা আরবিতে জিজ্ঞাসা করো।",
            openingPromptEn = "You work at a train station ticket counter. Ask me where I'm heading and when I prefer to leave."
        ),
        LiveChatScenario(
            id = "sc_bank",
            titleBn = "ব্যাংকে প্রয়োজনীয় আলোচনা",
            subtitleBn = "হিসাব খোলা ও তথ্য জানা",
            openingPromptAr = "তুমি ব্যাংকের কর্মকর্তা। আমি নতুন হিসাব খুলতে এসেছি। ভদ্রভাবে আরবিতে প্রয়োজনীয় তথ্য জিজ্ঞাসা করো।",
            openingPromptEn = "You are a bank officer helping me open a new account. Greet me professionally and ask how you can help."
        ),
        LiveChatScenario(
            id = "sc_travel_plan",
            titleBn = "ভ্রমণ পরিকল্পনা",
            subtitleBn = "ঘোরাঘুরির জায়গা ও কারণ বলা",
            openingPromptAr = "আমরা একসাথে একটি ভ্রমণের পরিকল্পনা করছি। আমি কোথায় যেতে চাই এবং কেন, তা আরবিতে জানতে চাও।",
            openingPromptEn = "We're planning a weekend trip together. Ask me where I'd love to go and why I think it's a good choice."
        ),
        LiveChatScenario(
            id = "sc_future_goals",
            titleBn = "ভবিষ্যৎ লক্ষ্য ও স্বপ্ন",
            subtitleBn = "আত্মউন্নয়ন ও ক্যারিয়ার",
            openingPromptAr = "ভবিষ্যতের লক্ষ্য, জ্ঞান অর্জন ও স্বপ্ন নিয়ে আরবিতে আমার সাথে উৎসাহমূলক কথোপকথন শুরু করো।",
            openingPromptEn = "Start an encouraging conversation about my learning goals and what I'm going to achieve over the next six months."
        )
    )
}
