package com.example.data

object LiveChatScenarios {
    val all: List<LiveChatScenario> = listOf(
        LiveChatScenario(
            id = "sc_friends",
            titleBn = "বন্ধুদের সাথে আড্ডা",
            subtitleBn = "খবর নেওয়া ও দৈনন্দিন গল্প",
            openingPromptAr = "আসসালামু আলাইকুম! চলো আমরা দুই পুরোনো বন্ধুর মতো আজকের দিন ও শখ নিয়ে আরবিতে গল্প করি। তুমি আগে আমাকে সালাম দিয়ে শুরু করো।",
            openingPromptEn = "Let's chat like two friendly old friends catching up about our week and hobbies in English. Please greet me first."
        ),
        LiveChatScenario(
            id = "sc_teacher",
            titleBn = "শিক্ষকের সাথে পরামর্শ",
            subtitleBn = "পড়াশোনা ও দিকনির্দেশনা নেওয়া",
            openingPromptAr = "তুমি একজন সদয় শিক্ষক। আমি আরবি পড়া ও বলার উন্নতির জন্য তোমার পরামর্শ নিতে এসেছি। আমাকে স্বাগত জানিয়ে শুরু করো।",
            openingPromptEn = "You are a kind teacher. I am coming to ask for advice on improving my English reading and speaking. Welcome me first."
        ),
        LiveChatScenario(
            id = "sc_airport",
            titleBn = "বিমানবন্দরে কথা বলা",
            subtitleBn = "চেক-ইন, বোর্ডিং ও ইমিগ্রেশন",
            openingPromptAr = "তুমি বিমানবন্দরের চেক-ইন অফিসার। আমি ভ্রমণ করছি। পাসপোর্ট ও টিকিট চেয়ে আরবিতে কথোপকথন শুরু করো।",
            openingPromptEn = "You are an airport check-in officer and I am a traveler. Ask for my passport and ticket to begin the conversation."
        ),
        LiveChatScenario(
            id = "sc_interview",
            titleBn = "চাকরির ইন্টারভিউ",
            subtitleBn = "নিজের দক্ষতা ও অভিজ্ঞতা বলা",
            openingPromptAr = "তুমি একজন সাক্ষাৎকার গ্রহণকারী। একটি সহজ চাকরির ইন্টারভিউ নাও এবং আরবিতে আমাকে নিজের পরিচয় দিতে বলো।",
            openingPromptEn = "You are an interviewer conducting a friendly job interview. Greet me and ask me to introduce myself."
        ),
        LiveChatScenario(
            id = "sc_doctor",
            titleBn = "ডাক্তারের সাথে কথা",
            subtitleBn = "অসুস্থতা ও স্বাস্থ্য পরামর্শ",
            openingPromptAr = "তুমি একজন যত্নশীল ডাক্তার। আমি ক্লিনিকে এসেছি। আরবিতে আমাকে জিজ্ঞাসা করো আমার কী সমস্যা হচ্ছে।",
            openingPromptEn = "You are a caring doctor at a clinic. Greet me and ask what symptoms I am having today."
        ),
        LiveChatScenario(
            id = "sc_restaurant",
            titleBn = "রেস্তোরাঁয় অর্ডার",
            subtitleBn = "মেনু দেখা ও খাবার চাওয়া",
            openingPromptAr = "তুমি একটি রেস্তোরাঁর ভদ্র ওয়েটার। আমাকে স্বাগত জানিয়ে আরবিতে জানতে চাও আমি কী অর্ডার করতে চাই।",
            openingPromptEn = "You are a polite waiter at a restaurant. Welcome me and ask what I would like to order today."
        ),
        LiveChatScenario(
            id = "sc_bookfair",
            titleBn = "বইমেলায় কেনাকাটা",
            subtitleBn = "বই খোঁজা ও দাম জিজ্ঞাসা",
            openingPromptAr = "তুমি বইমেলার একজন বিক্রেতা। আমি একটি আরবি বই কিনতে চাই। আমাকে স্বাগত জানিয়ে শুরু করো।",
            openingPromptEn = "You are a friendly bookseller at a book fair. Welcome me and ask what kind of book I am looking for."
        ),
        LiveChatScenario(
            id = "sc_hotel",
            titleBn = "হোটেল বুকিং",
            subtitleBn = "রুম রিজার্ভেশন ও সুবিধা জানা",
            openingPromptAr = "তুমি হোটেলের রিসেপশনিস্ট। আমি একটি রুম নিতে চাই। আরবিতে আমাকে স্বাগত জানিয়ে কয় রাত থাকব তা জিজ্ঞাসা করো।",
            openingPromptEn = "You are a hotel receptionist. Welcome me and ask how many nights I plan to stay."
        ),
        LiveChatScenario(
            id = "sc_station",
            titleBn = "রেলস্টেশনে টিকিট",
            subtitleBn = "গন্তব্য, সময় ও টিকিট কেনা",
            openingPromptAr = "তুমি রেলস্টেশনের টিকিট কাউন্টারে আছ। আরবিতে জিজ্ঞাসা করো আমি কোথায় যেতে চাই এবং কখন যাত্রা করব।",
            openingPromptEn = "You work at a train station ticket counter. Ask me where I am traveling to and when I want to depart."
        ),
        LiveChatScenario(
            id = "sc_bank",
            titleBn = "ব্যাংকে হিসাব খোলা",
            subtitleBn = "নতুন অ্যাকাউন্ট ও তথ্য জানা",
            openingPromptAr = "তুমি ব্যাংকের কর্মকর্তা। আমি নতুন হিসাব খুলতে এসেছি। আরবিতে ভদ্রভাবে কথা শুরু করো।",
            openingPromptEn = "You are a bank officer helping me open a new savings account. Greet me politely and start."
        ),
        LiveChatScenario(
            id = "sc_neighbor",
            titleBn = "প্রতিবেশীর সাথে পরিচয়",
            subtitleBn = "নতুন এলাকায় আন্তরিক সম্পর্ক",
            openingPromptAr = "তুমি আমার নতুন প্রতিবেশী। আমাদের প্রথম দেখা হয়েছে। আরবিতে আন্তরিকভাবে পরিচিত হও।",
            openingPromptEn = "You are my new neighbor and we are meeting for the first time. Greet me warmly."
        ),
        LiveChatScenario(
            id = "sc_travel_plan",
            titleBn = "ভ্রমণ পরিকল্পনা",
            subtitleBn = "ঘোরাঘুরির জায়গা ও সময় ঠিক করা",
            openingPromptAr = "আমরা একসাথে একটি ভ্রমণের পরিকল্পনা করছি। আরবিতে জিজ্ঞাসা করো আমি কোথায় ঘুরতে যেতে পছন্দ করি।",
            openingPromptEn = "We are planning a weekend trip together. Ask me what kind of place I would love to visit."
        ),
        LiveChatScenario(
            id = "sc_hobbies",
            titleBn = "খেলাধুলা ও শখ",
            subtitleBn = "অবসর সময়ের ভালো লাগা",
            openingPromptAr = "অবসর সময় ও পছন্দের খেলাধুলা নিয়ে আরবিতে আমার সাথে সহজ কথোপকথন শুরু করো।",
            openingPromptEn = "Start a relaxed conversation about hobbies and favorite sports in simple English."
        ),
        LiveChatScenario(
            id = "sc_cooking",
            titleBn = "রান্না ও খাবার",
            subtitleBn = "প্রিয় খাবার ও রেসিপি আলাপ",
            openingPromptAr = "প্রিয় খাবার ও রান্না নিয়ে আরবিতে আন্তরিকভাবে কথা শুরু করো।",
            openingPromptEn = "Let's talk about our favorite foods and home cooking. Start by asking what dish I like best."
        ),
        LiveChatScenario(
            id = "sc_sick_friend",
            titleBn = "অসুস্থ বন্ধুর খোঁজ",
            subtitleBn = "সমবেদনা, খোঁজখবর ও দোয়া",
            openingPromptAr = "আমি অসুস্থ ছিলাম এবং তুমি একজন সহানুভূতিশীল বন্ধু হিসেবে আমার খোঁজ নিতে এসেছ। আরবিতে শুরু করো।",
            openingPromptEn = "I was feeling sick recently, and you are a caring friend checking in on me. Start kindly."
        ),
        LiveChatScenario(
            id = "sc_future_goals",
            titleBn = "ভবিষ্যৎ লক্ষ্য ও স্বপ্ন",
            subtitleBn = "ক্যারিয়ার ও আত্মউন্নয়ন নিয়ে কথা",
            openingPromptAr = "ভবিষ্যতের লক্ষ্য, জ্ঞান অর্জন ও স্বপ্ন নিয়ে আরবিতে আমার সাথে উৎসাহমূলক কথোপকথন শুরু করো।",
            openingPromptEn = "Start an encouraging conversation about my future goals, learning dreams, and plans."
        )
    )
}
