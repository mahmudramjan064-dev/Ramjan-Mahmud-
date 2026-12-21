package com.example.data

internal val englishDailyLessons: List<ReadingLesson> = listOf(
    ReadingLesson(
        id = "en_daily_1",
        language = StudyLanguage.ENGLISH,
        tierCode = "daily",
        tierTagBn = "দৈনন্দিন কথোপকথন",
        titleBn = "স্মল টক ও নিজের মতামত প্রকাশ",
        titleTarget = "Small Talk & Expressing Opinions",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 25,
        focusSummaryBn = "পরিচিত-অপরিচিত সবার সাথে স্বচ্ছন্দে আলাপ শুরু করা, আবহাওয়া/কাজ নিয়ে কথা বলা এবং নম্রভাবে নিজের মতামত জানানো।",
        discussPrompt = "Let's practice natural English small talk and expressing opinions using phrases like 'How has your week been?', 'From my perspective', and 'I couldn't agree more'. Ask me an easy opener.",
        sentences = listOf(
            ReadingSentence(
                targetText = "How has your week been going so far?",
                pronunciationBn = "হাউ হ্যাজ ইয়োর উইক বিন গোয়িং সো ফার?",
                meaningBn = "আপনার এই সপ্তাহটি এখন পর্যন্ত কেমন কাটছে?",
                structureTagBn = "স্মল টক ওপেনার",
                nahwExplanationBn = "শুধু \"How are you?\" বলার বদলে \"How has your week been going?\" বললে স্বাভাবিক ও প্রাণবন্ত কথোপকথন শুরু হয়।"
            ),
            ReadingSentence(
                targetText = "To be honest, I've been pretty busy, but things are calming down now.",
                pronunciationBn = "টু বি অনেস্ট, আইভ বিন প্রিটি বিজি, বাট থিংস আর কামিং ডাউন নাউ।",
                meaningBn = "সত্যি বলতে আমি বেশ ব্যস্ত ছিলাম, তবে এখন চাপটা একটু কমছে।",
                structureTagBn = "স্বাভাবিক উত্তর: To be honest",
                nahwExplanationBn = "\"Fine\" বলে শেষ না করে \"To be honest...\" + বর্তমান অবস্থা জুড়ে দিলে অন্যপক্ষ কথা বাড়ানোর সুযোগ পায়।"
            ),
            ReadingSentence(
                targetText = "The way I see it, spending quality time with family matters most.",
                pronunciationBn = "দ্য ওয়ে আই সি ইট, স্পেন্ডিং কোয়ালিটি টাইম উইথ ফ্যামিলি ম্যাটার্স মোস্ট।",
                meaningBn = "আমার দৃষ্টিতে পরিবারের সাথে ভালো সময় কাটানোই সবচেয়ে জরুরি।",
                structureTagBn = "মতামত: The way I see it",
                nahwExplanationBn = "\"I think\" এর স্মার্ট বিকল্প হলো \"The way I see it, ...\" বা \"From my perspective, ...\"।"
            ),
            ReadingSentence(
                targetText = "That makes a lot of sense—I've never thought about it that way.",
                pronunciationBn = "দ্যাট মেকস আ লট অব সেন্স—আইভ নেভার থট অ্যাবাউট ইট দ্যাট ওয়ে।",
                meaningBn = "কথাটা খুব যৌক্তিক—আমি আগে এভাবে ভেবে দেখিনি।",
                structureTagBn = "সমর্থন ও প্রশংসা",
                nahwExplanationBn = "অন্যের মতামতের প্রশংসা করতে \"Yes, good\" না বলে \"That makes a lot of sense\" ব্যবহার করুন।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_daily_1a",
                situationBn = "সহকর্মী বা বন্ধুর সাথে আলাপ শুরু করতে চান: \"আপনার সপ্তাহটি এখন পর্যন্ত কেমন কাটছে?\"",
                connectorTag = "Small Talk",
                nativeTargetEn = "How has your week been going so far",
                altPhraseEn = "How's your week treating you?",
                pronunciationBn = "হাউ হ্যাজ ইয়োর উইক বিন গোয়িং সো ফার?",
                literalTrapBn = "অনেকে বলেন: \"How your week go?\"",
                feedbackTipBn = "চলমান সপ্তাহের খোঁজ নিতে Present Perfect Continuous (How has ... been going) সবচেয়ে প্রাকৃতিক।"
            )
        )
    ),
    ReadingLesson(
        id = "en_daily_2",
        language = StudyLanguage.ENGLISH,
        tierCode = "daily",
        tierTagBn = "দৈনন্দিন কথোপকথন",
        titleBn = "পরিবার, শখ ও ফোনালাপ",
        titleTarget = "Family, Hobbies & Phone Calls",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 25,
        focusSummaryBn = "পরিবারের সদস্য, অবসর সময়ের শখ এবং পেশাদার/ব্যক্তিগত ফোনালাপে সাবলীল ইংরেজি বাক্য গঠন।",
        discussPrompt = "Let's have a friendly phone-call style conversation about family, weekend hobbies, and staying in touch in natural everyday English.",
        sentences = listOf(
            ReadingSentence(
                targetText = "In my free time, I love reading biographies and taking evening walks.",
                pronunciationBn = "ইন মাই ফ্রি টাইম, আই লাভ রিডিং বায়োগ্রাফিস অ্যান্ড টেকিং ইভনিং ওয়াকস।",
                meaningBn = "অবসর সময়ে আমি জীবনী পড়া এবং সন্ধ্যায় হাঁটতে পছন্দ করি।",
                structureTagBn = "শখ: love + V-ing",
                nahwExplanationBn = "নিজের পছন্দ বোঝাতে \"like/love\" এর পর সরাসরি Verb+ing (reading, taking) বসালে বাক্যটি মসৃণ শোনায়।"
            ),
            ReadingSentence(
                targetText = "My family is very supportive, especially when I try something new.",
                pronunciationBn = "মাই ফ্যামিলি ইজ ভেরি সাপোর্টিভ, এস্পেশালি হোয়েন আই ট্রাই সামথিং নিউ।",
                meaningBn = "আমার পরিবার খুবই সহায়ক, বিশেষ করে যখন আমি নতুন কিছু চেষ্টা করি।",
                structureTagBn = "কানেক্টর: especially when",
                nahwExplanationBn = "বাক্যে বাড়তি আন্তরিকতা ও গভীরতা আনতে \"especially when...\" জুড়ে দিন।"
            ),
            ReadingSentence(
                targetText = "Hi, this is Tariq calling—do you have a quick minute to talk?",
                pronunciationBn = "হাই, দিস ইজ তারিক কলিং—ডু ইউ হ্যাভ আ কুইক মিনিট টু টক?",
                meaningBn = "হ্যালো, আমি তারিক বলছি—আপনার কি কথা বলার মতো এক মিনিট সময় হবে?",
                structureTagBn = "ফোনালাপ ওপেনার",
                nahwExplanationBn = "ফোনে নিজের পরিচয় দিতে \"I am Tariq\" নয়, বরং \"This is Tariq calling\" বলা নেটিভ নিয়ম।"
            ),
            ReadingSentence(
                targetText = "I'm losing you a little bit—could you call me right back?",
                pronunciationBn = "আই অ্যাম লুজিং ইউ আ লিটল বিট—কুড ইউ কল মি রাইট ব্যাক?",
                meaningBn = "আপনার কথা একটু কেটে আসছে—আপনি কি আমাকে আবার কল করবেন?",
                structureTagBn = "নেটওয়ার্ক সমস্যা",
                nahwExplanationBn = "ফোনে নেটওয়ার্ক দুর্বল হলে \"Voice break\" না বলে \"I'm losing you a little bit\" বলুন।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_daily_2a",
                situationBn = "ফোনে নিজের পরিচয় দিয়ে ভদ্রভাবে জানতে চান: \"আপনার কি কথা বলার মতো এক মিনিট সময় হবে?\"",
                connectorTag = "Phone Call",
                nativeTargetEn = "Do you have a quick minute to talk",
                altPhraseEn = "Is now a good time for a quick chat?",
                pronunciationBn = "ডু ইউ হ্যাভ আ কুইক মিনিট টু টক?",
                literalTrapBn = "অনেকে বলেন: \"Are you free now for talk?\"",
                feedbackTipBn = "ভদ্রভাবে কারও সময় নিতে \"quick minute\" বা \"good time\" ব্যবহার করলে খুব আন্তরিক শোনায়।"
            )
        )
    ),
    ReadingLesson(
        id = "en_daily_3",
        language = StudyLanguage.ENGLISH,
        tierCode = "daily",
        tierTagBn = "দৈনন্দিন কথোপকথন",
        titleBn = "অপ্রত্যাশিত পরিস্থিতি ও সমস্যার সমাধান",
        titleTarget = "Handling Unexpected Situations",
        difficulty = Difficulty.ADVANCED,
        xpReward = 25,
        focusSummaryBn = "দেরি হওয়া, ভুল বোঝাবুঝি, ফোন বন্ধ হওয়া বা হঠাৎ পরিকল্পনা বদলানো—এসব পরিস্থিতি শান্ত ও ভদ্রভাবে সামাল দিন।",
        discussPrompt = "Role-play an unexpected daily situation where plans change at the last minute. Let me practice staying calm and responding politely in English.",
        sentences = listOf(
            ReadingSentence(
                targetText = "I'm really sorry for the delay; something urgent came up at the last minute.",
                pronunciationBn = "আই অ্যাম রিয়েলি সরি ফর দ্য ডিলে; সামথিং আর্জেন্ট কেইম আপ অ্যাট দ্য লাস্ট মিনিট।",
                meaningBn = "দেরি হওয়ার জন্য সত্যিই দুঃখিত; শেষ মুহূর্তে জরুরি একটি কাজ পড়ে গিয়েছিল।",
                structureTagBn = "ফ্রেজাল ভার্ব: came up",
                nahwExplanationBn = "হঠাৎ কোনো কাজ বা সমস্যা চলে আসা বোঝাতে \"came up\" চমৎকার একটি নেটিভ ফ্রেজাল ভার্ব!"
            ),
            ReadingSentence(
                targetText = "No worries at all—these things happen, so let's adjust our plan.",
                pronunciationBn = "নো ওয়ারিজ অ্যাট অল—দিজ থিংস হ্যাপেন, সো লেটস অ্যাডজাস্ট আওয়ার প্ল্যান।",
                meaningBn = "কোনো সমস্যাই নেই—এমন হতেই পারে, চলুন আমাদের পরিকল্পনাটা একটু বদলে নিই।",
                structureTagBn = "সান্ত্বনা ও সমাধান",
                nahwExplanationBn = "অন্যের অপ্রত্যাশিত দেরিতে ইতিবাচক সাড়া দিতে \"No worries at all\" ও \"these things happen\" বলুন।"
            ),
            ReadingSentence(
                targetText = "I think there might have been a small misunderstanding between us.",
                pronunciationBn = "আই থিংক দেয়ার মাইট হ্যাভ বিন আ স্মল মিসআন্ডারস্ট্যান্ডিং বিটুইন আস।",
                meaningBn = "আমার মনে হয় আমাদের মধ্যে ছোট একটি ভুল বোঝাবুঝি হয়েছে।",
                structureTagBn = "ভদ্র সংশোধন",
                nahwExplanationBn = "দোষারোপ না করে \"You misunderstood\" এর বদলে \"there might have been a small misunderstanding\" বলুন।"
            ),
            ReadingSentence(
                targetText = "Let me double-check the details and get back to you within an hour.",
                pronunciationBn = "লেট মি ডাবল-চেক দ্য ডিটেইলস অ্যান্ড গেট ব্যাক টু ইউ উইদিন অ্যান আওয়ার।",
                meaningBn = "আমাকে তথ্যগুলো আরেকবার যাচাই করে এক ঘণ্টার মধ্যে আপনাকে জানাতে দিন।",
                structureTagBn = "ফ্রেজ: get back to you",
                nahwExplanationBn = "পরে উত্তর জানানো বা আপডেট দেওয়ার ক্ষেত্রে \"inform you later\" এর চেয়ে \"get back to you\" অনেক বেশি প্রচলিত।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_daily_3a",
                situationBn = "শেষ মুহূর্তে জরুরি কাজের কারণে দেরি হয়েছে—ভদ্রভাবে ক্ষমা চেয়ে বলুন।",
                connectorTag = "came up",
                nativeTargetEn = "Sorry for the delay something urgent came up",
                altPhraseEn = "Apologies for keeping you waiting—an unexpected issue came up.",
                pronunciationBn = "সরি ফর দ্য ডিলে, সামথিং আর্জেন্ট কেইম আপ।",
                literalTrapBn = "অনেকে বলেন: \"Sorry late, urgent work come.\"",
                feedbackTipBn = "আকস্মিক ঝামেলা বোঝাতে \"something urgent came up\" মুখস্থ করে রাখুন—অফিস ও ব্যক্তি জীবনে দারুণ কাজে লাগে।"
            )
        )
    )
)

internal val englishBusinessLessons: List<ReadingLesson> = listOf(
    ReadingLesson(
        id = "en_biz_1",
        language = StudyLanguage.ENGLISH,
        tierCode = "business",
        tierTagBn = "অফিস ও ব্যবসা",
        titleBn = "মিটিং পরিচালনা ও ক্লায়েন্ট নেগোসিয়েশন",
        titleTarget = "Meetings & Client Negotiations",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 30,
        focusSummaryBn = "মিটিংয়ে মতামত দেওয়া, সময়সীমা ও বাজেট নিয়ে ক্লায়েন্টের সাথে ভদ্রভাবে সমঝোতা করার পেশাদার ইংরেজি।",
        discussPrompt = "Act as a business client in a negotiation meeting. I want to practice discussing timelines, budgets, and finding a win-win compromise politely in English.",
        sentences = listOf(
            ReadingSentence(
                targetText = "Let's quickly go over the agenda so we can stay on track.",
                pronunciationBn = "লেটস কুইকলি গো ওভার দ্য অ্যাজেন্ডা সো উই ক্যান স্টে অন ট্র্যাক।",
                meaningBn = "চলুন আলোচ্যসূচিটি দ্রুত দেখে নিই যাতে আমরা সঠিক পথে থাকতে পারি।",
                structureTagBn = "মিটিং শুরু: go over / on track",
                nahwExplanationBn = "মিটিংয়ে \"go over\" (পুনরায় দেখে নেওয়া) এবং \"stay on track\" (মূল বিষয়ে থাকা) বহুল ব্যবহৃত বিজনেস ফ্রেজ।"
            ),
            ReadingSentence(
                targetText = "We appreciate your offer, though we were hoping for a slightly lower rate.",
                pronunciationBn = "উই অ্যাপ্রিশিয়েট ইয়োর অফার, দো উই ওয়্যার হোপিং ফর আ স্লাইটলি লোয়ার রেট।",
                meaningBn = "আমরা আপনার প্রস্তাবকে সম্মান করি, তবে একটু কম দামের আশা করছিলাম।",
                structureTagBn = "নেগোসিয়েশন: slightly lower",
                nahwExplanationBn = "দাম বা শর্ত কমাতে সরাসরি \"Too expensive\" না বলে \"we were hoping for a slightly lower rate\" বলুন।"
            ),
            ReadingSentence(
                targetText = "If we move the deadline by three days, we can guarantee higher quality.",
                pronunciationBn = "ইফ উই মুভ দ্য ডেডলাইন বাই থ্রি ডেজ, উই ক্যান গ্যারান্টি হায়ার কোয়ালিটি।",
                meaningBn = "যদি আমরা সময়সীমা তিন দিন পিছিয়ে দিই, তবে আরও ভালো মান নিশ্চিত করতে পারব।",
                structureTagBn = "শর্তযুক্ত প্রস্তাব: If we...",
                nahwExplanationBn = "First Conditional (If + Present, we can + V1) দিয়ে সমঝোতার প্রস্তাব দিলে তা যুক্তিযুক্ত শোনায়।"
            ),
            ReadingSentence(
                targetText = "That sounds like a fair compromise—shall we confirm this by email?",
                pronunciationBn = "দ্যাট সাউন্ডস লাইক আ ফেয়ার কম্প্রোমাইজ—শ্যাল উই কনফার্ম দিস বাই ইমেইল?",
                meaningBn = "এটি বেশ ন্যায্য সমঝোতা মনে হচ্ছে—আমরা কি এটি ইমেইলে নিশ্চিত করব?",
                structureTagBn = "সমঝোতা সমাপ্তি",
                nahwExplanationBn = "দুই পক্ষের লাভজনক সমাধানকে \"a fair compromise\" বা \"a win-win solution\" বলা হয়।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_biz_1a",
                situationBn = "ক্লায়েন্টের প্রস্তাবের সম্মান জানিয়ে আরেকটু কম খরচের কথা ভদ্রভাবে বলুন।",
                connectorTag = "Negotiation",
                nativeTargetEn = "We appreciate your offer though we were hoping for a lower rate",
                altPhraseEn = "Is there any flexibility in the budget?",
                pronunciationBn = "উই অ্যাপ্রিশিয়েট ইয়োর অফার, দো উই ওয়্যার হোপিং ফর আ লোয়ার রেট।",
                literalTrapBn = "অনেকে বলেন: \"Price is too much, make less.\"",
                feedbackTipBn = "প্রথমে \"We appreciate...\" বলে প্রশংসা করুন, এরপর \"though...\" দিয়ে নিজের প্রস্তাব রাখুন।"
            )
        )
    ),
    ReadingLesson(
        id = "en_biz_2",
        language = StudyLanguage.ENGLISH,
        tierCode = "business",
        tierTagBn = "অফিস ও ব্যবসা",
        titleBn = "প্রেজেন্টেশন ও চাকরির ইন্টারভিউ",
        titleTarget = "Presentations & Job Interviews",
        difficulty = Difficulty.ADVANCED,
        xpReward = 30,
        focusSummaryBn = "প্রেজেন্টেশনে শ্রোতাদের মনোযোগ ধরে রাখা এবং ইন্টারভিউয়ে নিজের অভিজ্ঞতা ও শক্তি আত্মবিশ্বাসের সাথে তুলে ধরা।",
        discussPrompt = "Act as an interviewer for an exciting career role. Ask me interview questions one by one and help me structure clear, confident answers.",
        sentences = listOf(
            ReadingSentence(
                targetText = "Today I'd like to walk you through our key results from this quarter.",
                pronunciationBn = "টুডে আইড লাইক টু ওয়াক ইউ থ্রু আওয়ার কি রেজাল্টস ফ্রম দিস কোয়ার্টার।",
                meaningBn = "আজ আমি এই প্রান্তিকের আমাদের মূল ফলাফলগুলো আপনাদের সামনে তুলে ধরব।",
                structureTagBn = "প্রেজেন্টেশন: walk you through",
                nahwExplanationBn = "ধাপে ধাপে কিছু ব্যাখ্যা করার জন্য \"explain\" এর চেয়ে \"walk you through\" অনেক বেশি প্রফেশনাল।"
            ),
            ReadingSentence(
                targetText = "What sets me apart is my ability to stay calm under tight deadlines.",
                pronunciationBn = "হোয়াট সেটস মি অ্যাপার্ট ইজ মাই অ্যাবিলিটি টু স্টে কাম আন্ডার টাইট ডেডলাইনস।",
                meaningBn = "যা আমাকে অন্যদের থেকে আলাদা করে তা হলো কঠিন সময়সীমার মাঝেও শান্ত থাকার ক্ষমতা।",
                structureTagBn = "ইন্টারভিউ: What sets me apart",
                nahwExplanationBn = "\"Why should we hire you?\" প্রশ্নের উত্তরে \"What sets me apart is...\" দারুণ প্রভাব ফেলে।"
            ),
            ReadingSentence(
                targetText = "In my previous role, I improved customer satisfaction by twenty percent.",
                pronunciationBn = "ইন মাই প্রিভিয়াস রোল, আই ইমপ্রুভড কাস্টমার স্যাটিসফ্যাকশন বাই টোয়েন্টি পারসেন্ট।",
                meaningBn = "আমার আগের দায়িত্বে আমি গ্রাহক সন্তুষ্টি বিশ শতাংশ বৃদ্ধি করেছিলাম।",
                structureTagBn = "অর্জন (Past + সংখ্যা)",
                nahwExplanationBn = "ইন্টারভিউয়ে শুধু দায়িত্ব নয়—সংখ্যা ও ফলাফলসহ Past Simple (improved ... by 20%) বলুন।"
            ),
            ReadingSentence(
                targetText = "I'd be happy to take any questions before we wrap up today's session.",
                pronunciationBn = "আইড বি হ্যাপি টু টেক এনি কোয়েশ্চনস বিফোর উই র‍্যাপ আপ টুডেজ সেশন।",
                meaningBn = "আজকের সেশন শেষ করার আগে আমি যেকোনো প্রশ্নের উত্তর দিতে আনন্দিত হব।",
                structureTagBn = "সমাপ্তি: wrap up",
                nahwExplanationBn = "কোনো মিটিং বা প্রেজেন্টেশন গুটিয়ে নেওয়ার জন্য \"wrap up\" (ফ্রেজাল ভার্ব) ব্যবহার করা হয়।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_biz_2a",
                situationBn = "ইন্টারভিউয়ে আপনার বিশেষ শক্তি বলতে চান: \"চাপের মধ্যেও শান্ত থাকা আমাকে অন্যদের থেকে আলাদা করে।\"",
                connectorTag = "Interview",
                nativeTargetEn = "What sets me apart is staying calm under pressure",
                altPhraseEn = "My biggest strength is handling pressure calmly.",
                pronunciationBn = "হোয়াট সেটস মি অ্যাপার্ট ইজ স্টেয়িং কাম আন্ডার প্রেশার।",
                literalTrapBn = "অনেকে বলেন: \"My good point no tense in pressure.\"",
                feedbackTipBn = "\"What sets me apart is...\" শুরুতেই ইন্টারভিউয়ারের মনোযোগ আকর্ষণ করে।"
            )
        )
    ),
    ReadingLesson(
        id = "en_biz_3",
        language = StudyLanguage.ENGLISH,
        tierCode = "business",
        tierTagBn = "অফিস ও ব্যবসা",
        titleBn = "ইমেইল থেকে স্পোকেন ও ভদ্র অফিসিয়াল ভাষা",
        titleTarget = "Emails-to-Speech & Professional Tone",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 25,
        focusSummaryBn = "কঠিন লিখিত ইমেইলের ভাষাকে কীভাবে সহজ, ভদ্র ও আধুনিক কথ্য ইংরেজিতে রূপান্তর করে ফোনে বা মিটিংয়ে বলবেন।",
        discussPrompt = "Help me practice turning stiff office emails into polite, natural spoken English for calls and team standups.",
        sentences = listOf(
            ReadingSentence(
                targetText = "I'm just following up on the proposal I sent over on Tuesday.",
                pronunciationBn = "আই অ্যাম জাস্ট ফলোয়িং আপ অন দ্য প্রপোজাল আই সেন্ট ওভার অন টিউজডে।",
                meaningBn = "মঙ্গলবারে আমি যে প্রস্তাবটি পাঠিয়েছিলাম, সেটার খবর নিতেই যোগাযোগ করছি।",
                structureTagBn = "ফলো-আপ: following up on",
                nahwExplanationBn = "ইমেইলের \"Regarding my previous mail\" কথাটি মুখে বলতে \"I'm just following up on...\" ব্যবহার করুন।"
            ),
            ReadingSentence(
                targetText = "Could you share your feedback whenever you get a chance?",
                pronunciationBn = "কুড ইউ শেয়ার ইয়োর ফিডব্যাক হোয়েনএভার ইউ গেট আ চান্স?",
                meaningBn = "সুবিধামতো সময়ে আপনি কি আপনার মতামতটি জানাবেন?",
                structureTagBn = "নম্র তাগিদ",
                nahwExplanationBn = "\"Send reply fast\" এর বদলে \"whenever you get a chance\" বললে ভদ্র ও আন্তরিক শোনায়।"
            ),
            ReadingSentence(
                targetText = "Please let me know if you need any further clarification from my side.",
                pronunciationBn = "প্লিজ লেট মি নো ইফ ইউ নিড এনি ফারদার ক্ল্যারিফিকেশন ফ্রম মাই সাইড।",
                meaningBn = "আমার পক্ষ থেকে আর কোনো ব্যাখ্যার প্রয়োজন হলে দয়া করে জানাবেন।",
                structureTagBn = "পেশাদার সহায়তা",
                nahwExplanationBn = "টিম বা ক্লায়েন্টকে সহযোগিতার আশ্বাস দিতে \"any further clarification\" একটি চমৎকার ফ্রেজ।"
            ),
            ReadingSentence(
                targetText = "Thanks for the quick turnaround—I'll keep you posted on the next step.",
                pronunciationBn = "থ্যাংকস ফর দ্য কুইক টার্নঅ্যারাউন্ড—আই উইল কিপ ইউ পোস্টেড অন দ্য নেক্সট স্টেপ।",
                meaningBn = "দ্রুত সাড়া দেওয়ার জন্য ধন্যবাদ—পরবর্তী ধাপ সম্পর্কে আপনাকে জানিয়ে রাখব।",
                structureTagBn = "ফ্রেজ: keep you posted",
                nahwExplanationBn = "নিয়মিত আপডেট দেওয়া বোঝাতে \"I will inform you\" এর বদলে \"I'll keep you posted\" বলুন।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_biz_3a",
                situationBn = "আগের পাঠানো ইমেইলের খবর নিতে ভদ্রভাবে বলুন।",
                connectorTag = "follow up",
                nativeTargetEn = "I am just following up on the email I sent",
                altPhraseEn = "Just checking in on the proposal we discussed.",
                pronunciationBn = "আই অ্যাম জাস্ট ফলোয়িং আপ অন দ্য ইমেইল আই সেন্ট।",
                literalTrapBn = "অনেকে বলেন: \"I ask about my old mail.\"",
                feedbackTipBn = "অফিসে আগের কাজ বা ইমেইলের খোঁজ নিতে সবসময় \"following up on + বিষয়\" ব্যবহার করুন।"
            )
        )
    )
)

internal val englishTravelLessons: List<ReadingLesson> = listOf(
    ReadingLesson(
        id = "en_travel_1",
        language = StudyLanguage.ENGLISH,
        tierCode = "travel",
        tierTagBn = "ভ্রমণ ও আন্তর্জাতিক",
        titleBn = "বিমানবন্দর ইমিগ্রেশন ও হোটেল চেক-ইন",
        titleTarget = "Airport Immigration & Hotel Check-in",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 25,
        focusSummaryBn = "বিদেশে ভ্রমণের সময় ইমিগ্রেশন অফিসারের প্রশ্নের স্পষ্ট উত্তর এবং হোটেলে রুম সংক্রান্ত ভদ্র অনুরোধ।",
        discussPrompt = "Play the role of an international airport immigration officer and then a hotel receptionist. Let me practice smooth travel answers in English.",
        sentences = listOf(
            ReadingSentence(
                targetText = "I'm traveling for a conference and staying for five nights.",
                pronunciationBn = "আই অ্যাম ট্রাভেলিং ফর আ কনফারেন্স অ্যান্ড স্টেয়িং ফর ফাইভ নাইটস।",
                meaningBn = "আমি একটি সম্মেলনের জন্য ভ্রমণ করছি এবং পাঁচ রাত থাকব।",
                structureTagBn = "ইমিগ্রেশন উত্তর",
                nahwExplanationBn = "ভ্রমণের উদ্দেশ্য (for a conference / for tourism) ও থাকার সময় (for five nights) এক বাক্যে স্পষ্টভাবে বলুন।"
            ),
            ReadingSentence(
                targetText = "Could I get a window seat if one is still available?",
                pronunciationBn = "কুড আই গেট আ উইন্ডো সিট ইফ ওয়ান ইজ স্টিল অ্যাভেইলেবল?",
                meaningBn = "খালি থাকলে আমি কি একটি জানালার পাশের সিট পেতে পারি?",
                structureTagBn = "চেক-ইন অনুরোধ",
                nahwExplanationBn = "যেকোনো সুবিধা চাইতে \"Could I get... if one is still available?\" খুব ভদ্র ও কার্যকর।"
            ),
            ReadingSentence(
                targetText = "I have a reservation under the name Rahman—is early check-in possible?",
                pronunciationBn = "আই হ্যাভ আ রিজার্ভেশন আন্ডার দ্য নেইম রহমান—ইজ আর্লি চেক-ইন পসিবল?",
                meaningBn = "রহমান নামে আমার একটি বুকিং আছে—আগেভাগে চেক-ইন করা কি সম্ভব?",
                structureTagBn = "হোটেল: under the name",
                nahwExplanationBn = "বুকিং কার নামে তা বোঝাতে \"by name\" নয়, বরং \"under the name [Name]\" ব্যবহার করুন।"
            ),
            ReadingSentence(
                targetText = "Would you mind pointing me toward the baggage claim area?",
                pronunciationBn = "উড ইউ মাইন্ড পয়েন্টিং মি টুওয়ার্ড দ্য ব্যাগেজ ক্লেইম এরিয়া?",
                meaningBn = "লাগেজ নেওয়ার জায়গাটা কোন দিকে, একটু দেখিয়ে দেবেন কি?",
                structureTagBn = "অত্যন্ত ভদ্র: Would you mind...",
                nahwExplanationBn = "লক্ষ্য করুন: \"Would you mind\" এর পর সবসময় Verb+ing (pointing) বসে।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_travel_1a",
                situationBn = "হোটেল রিসেপশনে জানাতে চান: \"রহমান নামে আমার একটি রুম বুকিং আছে।\"",
                connectorTag = "under the name",
                nativeTargetEn = "I have a reservation under the name Rahman",
                altPhraseEn = "My booking is under Rahman.",
                pronunciationBn = "আই হ্যাভ আ রিজার্ভেশন আন্ডার দ্য নেইম রহমান।",
                literalTrapBn = "অনেকে বলেন: \"My room book in name Rahman.\"",
                feedbackTipBn = "বুকিং/রিজার্ভেশনে \"under the name\" সঠিক প্রিপোজিশন—এটি বিদেশে দারুণ কাজে লাগে।"
            )
        )
    ),
    ReadingLesson(
        id = "en_travel_2",
        language = StudyLanguage.ENGLISH,
        tierCode = "travel",
        tierTagBn = "ভ্রমণ ও আন্তর্জাতিক",
        titleBn = "পথ জিজ্ঞাসা ও রেস্তোরাঁয় আতিথেয়তা",
        titleTarget = "Directions & Dining Hospitality",
        difficulty = Difficulty.INTERMEDIATE,
        xpReward = 25,
        focusSummaryBn = "নতুন শহরে দিকনির্দেশনা চাওয়া এবং রেস্তোরাঁয় হালাল বা পছন্দসই খাবার অর্ডার করার প্রাকৃতিক ইংরেজি।",
        discussPrompt = "Let's practice asking for walking directions in a new city and politely ordering halal food at a restaurant.",
        sentences = listOf(
            ReadingSentence(
                targetText = "Excuse me, what's the fastest way to get to the central station?",
                pronunciationBn = "এক্সকিউজ মি, হোয়াটস দ্য ফাস্টেস্ট ওয়ে টু গেট টু দ্য সেন্ট্রাল স্টেশন?",
                meaningBn = "মাফ করবেন, কেন্দ্রীয় স্টেশনে যাওয়ার সবচেয়ে দ্রুত উপায় কোনটি?",
                structureTagBn = "দিকনির্দেশনা চাওয়া",
                nahwExplanationBn = "\"Where is station?\" বলার চেয়ে \"What's the fastest way to get to...?\" অনেক ভদ্র ও কার্যকর।"
            ),
            ReadingSentence(
                targetText = "Go straight for two blocks, and you'll see the entrance on your left.",
                pronunciationBn = "গো স্ট্রেট ফর টু ব্লকস, অ্যান্ড ইউ উইল সি দ্য এন্ট্রান্স অন ইয়োর লেফট।",
                meaningBn = "দুটি ব্লক সোজা যান, তাহলেই আপনার বাম পাশে প্রবেশপথ দেখতে পাবেন।",
                structureTagBn = "দিকনির্দেশনা বোঝা",
                nahwExplanationBn = "গলি বা ব্লক বোঝাতে \"blocks\", এবং বামে/ডানে বোঝাতে \"on your left/right\" ব্যবহার হয়।"
            ),
            ReadingSentence(
                targetText = "Could you tell me if this dish contains any nuts or non-halal ingredients?",
                pronunciationBn = "কুড ইউ টেল মি ইফ দিস ডিশ কনটেইনস এনি নাটস অর নন-হালাল ইনগ্রিডিয়েন্টস?",
                meaningBn = "আপনি কি জানাবেন এই খাবারে কোনো বাদাম বা অ-হালাল উপাদান আছে কি না?",
                structureTagBn = "খাবার যাচাই প্রশ্ন",
                nahwExplanationBn = "হ্যাঁ/না প্রশ্নকে ভদ্র করতে \"Could you tell me if + বাক্য\" (Statement order) ব্যবহার করুন।"
            ),
            ReadingSentence(
                targetText = "Everything was delicious—could we please get the check when you're ready?",
                pronunciationBn = "এভরিথিং ওয়াজ ডিলিশিয়াস—কুড উই প্লিজ গেট দ্য চেক হোয়েন ইউ আর রেডি?",
                meaningBn = "সব খাবারই খুব সুস্বাদু ছিল—সুবিধামতো আমাদের বিলটি দেবেন কি?",
                structureTagBn = "বিল চাওয়া",
                nahwExplanationBn = "আমেরিকান ইংরেজিতে \"the check\" এবং ব্রিটিশ ইংরেজিতে \"the bill\" বলা হয়—দুটিই সঠিক।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_travel_2a",
                situationBn = "নতুন শহরে কাউকে জিজ্ঞাসা করছেন: \"স্টেশনে যাওয়ার সবচেয়ে দ্রুত উপায় কোনটি?\"",
                connectorTag = "Directions",
                nativeTargetEn = "What is the fastest way to get to the station",
                altPhraseEn = "Could you tell me how to reach the station quickly?",
                pronunciationBn = "হোয়াট ইজ দ্য ফাস্টেস্ট ওয়ে টু গেট টু দ্য স্টেশন?",
                literalTrapBn = "অনেকে বলেন: \"Which road go station fast?\"",
                feedbackTipBn = "কোনো স্থানে পৌঁছানো বোঝাতে \"reach\" বা \"get to\" ব্যবহার করুন।"
            )
        )
    ),
    ReadingLesson(
        id = "en_travel_3",
        language = StudyLanguage.ENGLISH,
        tierCode = "travel",
        tierTagBn = "ভ্রমণ ও আন্তর্জাতিক",
        titleBn = "জরুরি পরিস্থিতি ও সাংস্কৃতিক কথোপকথন",
        titleTarget = "Emergencies & Cultural Conversations",
        difficulty = Difficulty.ADVANCED,
        xpReward = 30,
        focusSummaryBn = "পাসপোর্ট হারানো, চিকিৎসার প্রয়োজন বা অন্য দেশের মানুষের সাথে সংস্কৃতি বিনিময়ের আত্মবিশ্বাসী ইংরেজি।",
        discussPrompt = "Let's practice polite cultural conversations with international friends and how to calmly ask for help in a travel emergency.",
        sentences = listOf(
            ReadingSentence(
                targetText = "I seem to have misplaced my bag—could you help me report it?",
                pronunciationBn = "আই সিম টু হ্যাভ মিসপ্লেসড মাই ব্যাগ—কুড ইউ হেল্প মি রিপোর্ট ইট?",
                meaningBn = "মনে হচ্ছে আমার ব্যাগটি হারিয়ে ফেলেছি—আমাকে কি এটি রিপোর্ট করতে সাহায্য করবেন?",
                structureTagBn = "জরুরি সহায়তা",
                nahwExplanationBn = "আতঙ্কিত না হয়ে শান্তভাবে সাহায্য চাইতে \"I seem to have misplaced...\" ও \"could you help me...?\" বলুন।"
            ),
            ReadingSentence(
                targetText = "I'm not feeling well; is there a pharmacy or clinic nearby?",
                pronunciationBn = "আই অ্যাম নট ফিলিং ওয়েল; ইজ দেয়ার আ ফার্মেসি অর ক্লিনিক নিয়ারবাই?",
                meaningBn = "আমার শরীর ভালো লাগছে না; আশেপাশে কোনো ফার্মেসি বা ক্লিনিক আছে কি?",
                structureTagBn = "স্বাস্থ্য জরুরি",
                nahwExplanationBn = "\"Is there a ... nearby?\" গঠনটি যেকোনো জরুরি স্থান খুঁজতে দারুণ উপযোগী।"
            ),
            ReadingSentence(
                targetText = "I'd love to learn more about the local customs and traditions here.",
                pronunciationBn = "আইড লাভ টু লার্ন মোর অ্যাবাউট দ্য লোকাল কাস্টমস অ্যান্ড ট্র্যাডিশনস হিয়ার।",
                meaningBn = "আমি এখানকার স্থানীয় রীতিনীতি ও ঐতিহ্য সম্পর্কে আরও জানতে চাই।",
                structureTagBn = "সাংস্কৃতিক আগ্রহ",
                nahwExplanationBn = "ভিনদেশি মানুষের সাথে দ্রুত বন্ধুত্ব গড়তে \"I'd love to learn more about...\" বলুন।"
            ),
            ReadingSentence(
                targetText = "Back home, hospitality is a huge part of our everyday culture.",
                pronunciationBn = "ব্যাক হোম, হসপিটালিটি ইজ আ হিউজ পার্ট অব আওয়ার এভরিডে কালচার।",
                meaningBn = "আমাদের দেশে অতিথিপরায়ণতা আমাদের দৈনন্দিন সংস্কৃতির একটি বড় অংশ।",
                structureTagBn = "নিজের সংস্কৃতি পরিচয়",
                nahwExplanationBn = "নিজের দেশ বা এলাকার কথা বলতে \"In my country\" এর বদলে \"Back home, ...\" খুব স্বাভাবিক শোনায়।"
            )
        ),
        lessonDrills = listOf(
            EnglishSpeakingDrill(
                id = "en_ld_travel_3a",
                situationBn = "বিদেশে অন্য কারো সংস্কৃতি সম্পর্কে আন্তরিক আগ্রহ দেখিয়ে বলুন।",
                connectorTag = "Cultural Talk",
                nativeTargetEn = "I would love to learn more about your local traditions",
                altPhraseEn = "Tell me more about the culture here!",
                pronunciationBn = "আই উড লাভ টু লার্ন মোর অ্যাবাউট ইয়োর লোকাল ট্র্যাডিশনস।",
                literalTrapBn = "অনেকে বলেন: \"I want know your country rule.\"",
                feedbackTipBn = "আন্তরিক আগ্রহ বোঝাতে \"I'd love to learn more about...\" সবচেয়ে শ্রুতিমধুর ও ভদ্র প্রকাশ।"
            )
        )
    )
)
