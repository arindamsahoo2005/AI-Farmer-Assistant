package com.arindam.aifarmerassistant;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.textfield.TextInputLayout;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.HashMap;
import java.util.Map;

/** Local UI translation layer used for the app's static labels. */
public final class TranslationManager {
    private static final Map<String,Map<String,String>> DATA=new HashMap<>();
    static {
        add("hi", "Farmer Profile|किसान प्रोफ़ाइल", "Home|होम", "Farms|खेत", "Farm Management|फार्म प्रबंधन", "Profile|प्रोफ़ाइल", "Settings|सेटिंग्स", "History|इतिहास", "Scan|स्कैन", "Weather|मौसम", "Crop Disease|फसल रोग", "Market Price|बाज़ार मूल्य", "Market Prices|बाज़ार भाव", "AI Chat|एआई चैट", "AI Chat Assistant|एआई चैट सहायक", "AI Fertilizer|एआई उर्वरक", "Smart Mandi|स्मार्ट मंडी", "Crop Calendar|फसल कैलेंडर", "Crop Specialist|फसल विशेषज्ञ", "Government Schemes|सरकारी योजनाएं", "Learning Center|लर्निंग सेंटर", "Profit Calculator|लाभ कैलकुलेटर", "Farm Reminders|फार्म रिमाइंडर", "AI Eligibility|एआई पात्रता", "Dashboard|डैशबोर्ड", "Search features|फीचर खोजें", "Current Location|वर्तमान स्थान", "Select Crop|फसल चुनें", "Find Best Mandi|सबसे अच्छी मंडी खोजें", "AI Recommendation|एआई सिफारिश", "Nearby Mandis|नज़दीकी मंडियां", "Get Recommendation|सिफारिश प्राप्त करें", "Check Eligibility|पात्रता जांचें", "Aadhaar Available|आधार उपलब्ध", "Bank Account Available|बैंक खाता उपलब्ध", "Calculate|गणना करें", "Reset|रीसेट", "Save Farm|फार्म सेव करें", "Get Current Location|वर्तमान स्थान प्राप्त करें", "Add Farm|फार्म जोड़ें", "Learn modern farming|आधुनिक खेती सीखें", "Manage all farms|सभी फार्म प्रबंधित करें", "Manage preferences|प्राथमिकताएं प्रबंधित करें", "Ask anything|कुछ भी पूछें", "Latest mandi rates|नवीनतम मंडी भाव", "Today's forecast|आज का पूर्वानुमान", "Scan crop leaves|फसल की पत्तियां स्कैन करें", "Estimate your earnings|अपनी कमाई का अनुमान लगाएं", "Talk to experts|विशेषज्ञों से बात करें", "Notifications|सूचनाएं", "Mark all as read|सभी को पढ़ा हुआ करें", "Apply|आवेदन करें", "Details|विवरण", "Favorite|पसंदीदा", "Share|साझा करें", "Seed Cost|बीज लागत", "Fertilizer Cost|उर्वरक लागत", "Labour Cost|मजदूरी लागत", "Transport Cost|परिवहन लागत", "Selling Price|बिक्री मूल्य", "Profit : ₹0|लाभ : ₹0", "ROI : 0%|आरओआई : 0%", "Total Investment : ₹0|कुल निवेश : ₹0", "Choose Language|भाषा चुनें", "Save Changes|परिवर्तन सेव करें");
        add("bn", "Home|হোম", "AI Farmer Assistant|এআই কৃষক সহায়ক", "Welcome Farmer 👋|স্বাগতম কৃষক 👋", "Good Morning, |সুপ্রভাত, ", "Good Afternoon, |শুভ অপরাহ্ন, ", "Good Evening, |শুভ সন্ধ্যা, ", "Good Night, |শুভ রাত্রি, ", "Farmer Profile|কৃষক প্রোফাইল", "Edit Profile|প্রোফাইল সম্পাদনা", "Name|নাম", "Email|ইমেল", "Phone|ফোন", "Farms|খামার", "Farm Management|খামার ব্যবস্থাপনা", "Profile|প্রোফাইল", "Settings|সেটিংস", "History|ইতিহাস", "Scan|স্ক্যান", "Weather|আবহাওয়া", "Crop Disease|ফসলের রোগ", "Market Price|বাজার দর", "Market Prices|বাজার দর", "AI Chat|এআই চ্যাট", "AI Chat Assistant|এআই চ্যাট সহায়ক", "AI Fertilizer|এআই সার", "Smart Mandi|স্মার্ট মাণ্ডি", "Crop Calendar|ফসল ক্যালেন্ডার", "Crop Specialist|ফসল বিশেষজ্ঞ", "Government Schemes|সরকারি প্রকল্প", "Learning Center|লার্নিং সেন্টার", "Profit Calculator|লাভ ক্যালকুলেটর", "Farm Reminders|খামার রিমাইন্ডার", "AI Eligibility|এআই যোগ্যতা", "Dashboard|ড্যাশবোর্ড", "Search features|ফিচার খুঁজুন", "Current Location|বর্তমান অবস্থান", "Select Crop|ফসল নির্বাচন করুন", "Find Best Mandi|সেরা মাণ্ডি খুঁজুন", "AI Recommendation|এআই সুপারিশ", "Nearby Mandis|কাছের মাণ্ডি", "Get Recommendation|সুপারিশ পান", "Check Eligibility|যোগ্যতা যাচাই", "Aadhaar Available|আধার উপলব্ধ", "Bank Account Available|ব্যাঙ্ক অ্যাকাউন্ট উপলব্ধ", "Calculate|হিসাব করুন", "Reset|রিসেট", "Save Farm|খামার সংরক্ষণ", "Get Current Location|বর্তমান অবস্থান নিন", "Add Farm|খামার যোগ করুন", "Learn modern farming|আধুনিক কৃষি শিখুন", "Manage all farms|সব খামার পরিচালনা করুন", "Manage preferences|পছন্দ পরিচালনা করুন", "Ask anything|যেকোনো কিছু জিজ্ঞাসা করুন", "Latest mandi rates|সর্বশেষ মাণ্ডি দর", "Today's forecast|আজকের পূর্বাভাস", "Scan crop leaves|ফসলের পাতা স্ক্যান করুন", "Estimate your earnings|আয় অনুমান করুন", "Talk to experts|বিশেষজ্ঞদের সাথে কথা বলুন", "Notifications|বিজ্ঞপ্তি", "Mark all as read|সব পড়া হয়েছে", "Apply|আবেদন", "Details|বিস্তারিত", "Favorite|পছন্দের", "Share|শেয়ার", "Seed Cost|বীজের খরচ", "Fertilizer Cost|সারের খরচ", "Labour Cost|শ্রমিক খরচ", "Transport Cost|পরিবহন খরচ", "Selling Price|বিক্রয় মূল্য", "Profit : ₹0|লাভ : ₹০", "ROI : 0%|আরওআই : ০%", "Total Investment : ₹0|মোট বিনিয়োগ : ₹০", "Choose Language|ভাষা বেছে নিন", "Save Changes|পরিবর্তন সংরক্ষণ");
        add("or", "Farmer Profile|କୃଷକ ପ୍ରୋଫାଇଲ", "Home|ହୋମ", "Farms|ଖେତ", "Farm Management|ଖେତ ପରିଚାଳନା", "Profile|ପ୍ରୋଫାଇଲ୍", "Settings|ସେଟିଂସ୍", "History|ଇତିହାସ", "Scan|ସ୍କାନ୍", "Weather|ପାଣିପାଗ", "Crop Disease|ଫସଲ ରୋଗ", "Market Price|ବଜାର ଦର", "AI Chat|AI ଚାଟ୍", "AI Fertilizer|AI ସାର", "Smart Mandi|ସ୍ମାର୍ଟ ମଣ୍ଡି", "Crop Calendar|ଫସଲ କ୍ୟାଲେଣ୍ଡର", "Crop Specialist|ଫସଲ ବିଶେଷଜ୍ଞ", "Government Schemes|ସରକାରୀ ଯୋଜନା", "Learning Center|ଲର୍ଣ୍ଣିଂ ସେଣ୍ଟର", "Profit Calculator|ଲାଭ କ୍ୟାଲକୁଲେଟର", "Dashboard|ଡ୍ୟାସବୋର୍ଡ", "Search features|ଫିଚର ଖୋଜନ୍ତୁ", "Current Location|ବର୍ତ୍ତମାନ ସ୍ଥାନ", "Select Crop|ଫସଲ ବାଛନ୍ତୁ", "Find Best Mandi|ସର୍ବୋତ୍ତମ ମଣ୍ଡି ଖୋଜନ୍ତୁ", "AI Recommendation|AI ସୁପାରିଶ", "Get Recommendation|ସୁପାରିଶ ପାଆନ୍ତୁ", "Check Eligibility|ଯୋଗ୍ୟତା ଯାଞ୍ଚ", "Calculate|ହିସାବ କରନ୍ତୁ", "Reset|ରିସେଟ୍", "Add Farm|ଖେତ ଯୋଡନ୍ତୁ", "Save Farm|ଖେତ ସଂରକ୍ଷଣ");
        add("mr", "Farmer Profile|शेतकरी प्रोफाइल", "Home|होम", "Farms|शेती", "Farm Management|शेती व्यवस्थापन", "Profile|प्रोफाइल", "Settings|सेटिंग्ज", "History|इतिहास", "Scan|स्कॅन", "Weather|हवामान", "Crop Disease|पिकांचे रोग", "Market Price|बाजार भाव", "AI Chat|एआय चॅट", "AI Fertilizer|एआय खत", "Smart Mandi|स्मार्ट मंडी", "Crop Calendar|पीक कॅलेंडर", "Crop Specialist|पीक तज्ज्ञ", "Government Schemes|सरकारी योजना", "Learning Center|लर्निंग सेंटर", "Profit Calculator|नफा कॅल्क्युलेटर", "Dashboard|डॅशबोर्ड", "Search features|फीचर्स शोधा", "Current Location|सध्याचे स्थान", "Select Crop|पीक निवडा", "Find Best Mandi|सर्वोत्तम मंडी शोधा", "AI Recommendation|एआय शिफारस", "Get Recommendation|शिफारस मिळवा", "Check Eligibility|पात्रता तपासा", "Calculate|गणना", "Reset|रीसेट", "Add Farm|शेत जोडा", "Save Farm|शेत जतन करा");
        add("ta", "Farmer Profile|விவசாயி சுயவிவரம்", "Home|முகப்பு", "Farms|பண்ணைகள்", "Farm Management|பண்ணை மேலாண்மை", "Profile|சுயவிவரம்", "Settings|அமைப்புகள்", "History|வரலாறு", "Scan|ஸ்கேன்", "Weather|வானிலை", "Crop Disease|பயிர் நோய்", "Market Price|சந்தை விலை", "AI Chat|AI அரட்டை", "AI Fertilizer|AI உரம்", "Smart Mandi|ஸ்மார்ட் மண்டி", "Crop Calendar|பயிர் நாட்காட்டி", "Crop Specialist|பயிர் நிபுணர்", "Government Schemes|அரசுத் திட்டங்கள்", "Learning Center|கற்றல் மையம்", "Profit Calculator|லாபக் கணிப்பான்", "Dashboard|டாஷ்போர்டு", "Search features|அம்சங்களைத் தேடுங்கள்", "Current Location|தற்போதைய இடம்", "Select Crop|பயிரைத் தேர்ந்தெடுக்கவும்", "Find Best Mandi|சிறந்த மண்டியைத் தேடுங்கள்", "AI Recommendation|AI பரிந்துரை", "Get Recommendation|பரிந்துரையைப் பெறுங்கள்", "Check Eligibility|தகுதியைச் சரிபார்க்கவும்", "Calculate|கணக்கிடு", "Reset|மீட்டமை", "Add Farm|பண்ணையைச் சேர்க்கவும்", "Save Farm|பண்ணையைச் சேமிக்கவும்");
        add("te", "Farmer Profile|రైతు ప్రొఫైల్", "Home|హోమ్", "Farms|పొలాలు", "Farm Management|పొలం నిర్వహణ", "Profile|ప్రొఫైల్", "Settings|సెట్టింగ్స్", "History|చరిత్ర", "Scan|స్కాన్", "Weather|వాతావరణం", "Crop Disease|పంట వ్యాధి", "Market Price|మార్కెట్ ధర", "AI Chat|AI చాట్", "AI Fertilizer|AI ఎరువు", "Smart Mandi|స్మార్ట్ మండీ", "Crop Calendar|పంట క్యాలెండర్", "Crop Specialist|పంట నిపుణుడు", "Government Schemes|ప్రభుత్వ పథకాలు", "Learning Center|లెర్నింగ్ సెంటర్", "Profit Calculator|లాభాల కాలిక్యులేటర్", "Dashboard|డ్యాష్‌బోర్డ్", "Search features|ఫీచర్లను వెతకండి", "Current Location|ప్రస్తుత స్థానం", "Select Crop|పంటను ఎంచుకోండి", "Find Best Mandi|ఉత్తమ మండీని కనుగొనండి", "AI Recommendation|AI సిఫార్సు", "Get Recommendation|సిఫార్సు పొందండి", "Check Eligibility|అర్హత తనిఖీ", "Calculate|లెక్కించు", "Reset|రీసెట్", "Add Farm|పొలం జోడించండి", "Save Farm|పొలం సేవ్ చేయండి");
        add("kn", "Farmer Profile|ರೈತ ಪ್ರೊಫೈಲ್", "Home|ಮುಖಪುಟ", "Farms|ಹೊಲಗಳು", "Farm Management|ಹೊಲ ನಿರ್ವಹಣೆ", "Profile|ಪ್ರೊಫೈಲ್", "Settings|ಸೆಟ್ಟಿಂಗ್ಸ್", "History|ಇತಿಹಾಸ", "Scan|ಸ್ಕ್ಯಾನ್", "Weather|ಹವಾಮಾನ", "Crop Disease|ಬೆಳೆ ರೋಗ", "Market Price|ಮಾರುಕಟ್ಟೆ ಬೆಲೆ", "AI Chat|AI ಚಾಟ್", "AI Fertilizer|AI ಗೊಬ್ಬರ", "Smart Mandi|ಸ್ಮಾರ್ಟ್ ಮಂಡಿ", "Crop Calendar|ಬೆಳೆ ಕ್ಯಾಲೆಂಡರ್", "Crop Specialist|ಬೆಳೆ ತಜ್ಞ", "Government Schemes|ಸರ್ಕಾರಿ ಯೋಜನೆಗಳು", "Learning Center|ಲರ್ನಿಂಗ್ ಸೆಂಟರ್", "Profit Calculator|ಲಾಭ ಕ್ಯಾಲ್ಕುಲೇಟರ್", "Dashboard|ಡ್ಯಾಶ್‌ಬೋರ್ಡ್", "Search features|ಫೀಚರ್ ಹುಡುಕಿ", "Current Location|ಪ್ರಸ್ತುತ ಸ್ಥಳ", "Select Crop|ಬೆಳೆ ಆಯ್ಕೆಮಾಡಿ", "Find Best Mandi|ಉತ್ತಮ ಮಂಡಿ ಹುಡುಕಿ", "AI Recommendation|AI ಶಿಫಾರಸು", "Get Recommendation|ಶಿಫಾರಸು ಪಡೆಯಿರಿ", "Check Eligibility|ಅರ್ಹತೆ ಪರಿಶೀಲಿಸಿ", "Calculate|ಲೆಕ್ಕ ಹಾಕಿ", "Reset|ರೀಸೆಟ್", "Add Farm|ಹೊಲ ಸೇರಿಸಿ", "Save Farm|ಹೊಲ ಉಳಿಸಿ");
        add("gu", "Farmer Profile|ખેડૂત પ્રોફાઇલ", "Home|હોમ", "Farms|ખેતરો", "Farm Management|ખેતર વ્યવસ્થાપન", "Profile|પ્રોફાઇલ", "Settings|સેટિંગ્સ", "History|ઇતિહાસ", "Scan|સ્કેન", "Weather|હવામાન", "Crop Disease|પાક રોગ", "Market Price|બજાર ભાવ", "AI Chat|AI ચેટ", "AI Fertilizer|AI ખાતર", "Smart Mandi|સ્માર્ટ મંડી", "Crop Calendar|પાક કેલેન્ડર", "Crop Specialist|પાક નિષ્ણાત", "Government Schemes|સરકારી યોજનાઓ", "Learning Center|લર્નિંગ સેન્ટર", "Profit Calculator|નફા કેલ્ક્યુલેટર", "Dashboard|ડેશબોર્ડ", "Search features|ફીચર્સ શોધો", "Current Location|વર્તમાન સ્થાન", "Select Crop|પાક પસંદ કરો", "Find Best Mandi|શ્રેષ્ઠ મંડી શોધો", "AI Recommendation|AI ભલામણ", "Get Recommendation|ભલામણ મેળવો", "Check Eligibility|પાત્રતા તપાસો", "Calculate|ગણતરી", "Reset|રીસેટ", "Add Farm|ખેતર ઉમેરો", "Save Farm|ખેતર સાચવો");
        add("as", "Farmer Profile|কৃষক প্ৰফাইল", "Home|হোম", "Farms|খেতি", "Farm Management|খেতি পৰিচালনা", "Profile|প্ৰফাইল", "Settings|ছেটিংছ", "History|ইতিহাস", "Scan|স্কেন", "Weather|বতৰ", "Crop Disease|শস্যৰ ৰোগ", "Market Price|বজাৰৰ দাম", "AI Chat|AI চেট", "AI Fertilizer|AI সাৰ", "Smart Mandi|স্মাৰ্ট মাণ্ডি", "Crop Calendar|শস্য কেলেণ্ডাৰ", "Crop Specialist|শস্য বিশেষজ্ঞ", "Government Schemes|চৰকাৰী আঁচনি", "Learning Center|শিক্ষা কেন্দ্ৰ", "Profit Calculator|লাভ গণক", "Dashboard|ডেছবৰ্ড", "Search features|ফিচাৰ বিচাৰক", "Current Location|বৰ্তমান স্থান", "Select Crop|শস্য বাছক", "Find Best Mandi|শ্ৰেষ্ঠ মাণ্ডি বিচাৰক", "AI Recommendation|AI পৰামৰ্শ", "Get Recommendation|পৰামৰ্শ লাভ কৰক", "Check Eligibility|যোগ্যতা পৰীক্ষা", "Calculate|হিচাপ কৰক", "Reset|ৰিছেট", "Add Farm|খেতি যোগ কৰক", "Save Farm|খেতি সংৰক্ষণ");
        add("hi", "Weather advice|मौसम सलाह", "Crop disease|फसल रोग", "Fertilizer|उर्वरक", "Market|बाज़ार", "Ask anything about farming...|खेती के बारे में कुछ भी पूछें...", "AI Voice Ready|एआई वॉइस तैयार", "AI Farmer Assistant|एआई किसान सहायक", "Ask about crops, weather, pests & farming|फसलों, मौसम, कीट और खेती के बारे में पूछें", "● Online|● ऑनलाइन");
        add("bn", "Weather advice|আবহাওয়া পরামর্শ", "Crop disease|ফসলের রোগ", "Fertilizer|সার", "Market|বাজার", "Ask anything about farming...|কৃষি সম্পর্কে যেকোনো কিছু জিজ্ঞাসা করুন...", "AI Voice Ready|এআই ভয়েস প্রস্তুত", "AI Farmer Assistant|এআই কৃষক সহায়ক", "Ask about crops, weather, pests & farming|ফসল, আবহাওয়া, পোকামাকড় ও কৃষি সম্পর্কে জিজ্ঞাসা করুন", "● Online|● অনলাইন");
        add("or", "Weather advice|ପାଣିପାଗ ପରାମର୍ଶ", "Crop disease|ଫସଲ ରୋଗ", "Fertilizer|ସାର", "Market|ବଜାର", "Ask anything about farming...|କୃଷି ବିଷୟରେ ଯେକୌଣସି ପ୍ରଶ୍ନ ପଚାରନ୍ତୁ...", "AI Voice Ready|AI ଭଏସ୍ ପ୍ରସ୍ତୁତ", "AI Farmer Assistant|AI କୃଷକ ସହାୟକ", "Ask about crops, weather, pests & farming|ଫସଲ, ପାଣିପାଗ, କୀଟ ଓ କୃଷି ବିଷୟରେ ପଚାରନ୍ତୁ", "● Online|● ଅନଲାଇନ୍");
        add("mr", "Weather advice|हवामान सल्ला", "Crop disease|पिकांचे रोग", "Fertilizer|खत", "Market|बाजार", "Ask anything about farming...|शेतीबद्दल काहीही विचारा...", "AI Voice Ready|AI व्हॉइस तयार", "AI Farmer Assistant|एआय शेतकरी सहाय्यक", "Ask about crops, weather, pests & farming|पिके, हवामान, कीड आणि शेतीबद्दल विचारा", "● Online|● ऑनलाइन");
        add("ta", "Weather advice|வானிலை ஆலோசனை", "Crop disease|பயிர் நோய்", "Fertilizer|உரம்", "Market|சந்தை", "Ask anything about farming...|விவசாயம் பற்றி எதையும் கேளுங்கள்...", "AI Voice Ready|AI குரல் தயார்", "AI Farmer Assistant|AI விவசாயி உதவியாளர்", "Ask about crops, weather, pests & farming|பயிர்கள், வானிலை, பூச்சிகள் மற்றும் விவசாயம் பற்றி கேளுங்கள்", "● Online|● ஆன்லைன்");
        add("te", "Weather advice|వాతావరణ సలహా", "Crop disease|పంట వ్యాధి", "Fertilizer|ఎరువు", "Market|మార్కెట్", "Ask anything about farming...|వ్యవసాయం గురించి ఏదైనా అడగండి...", "AI Voice Ready|AI వాయిస్ సిద్ధం", "AI Farmer Assistant|AI రైతు సహాయకుడు", "Ask about crops, weather, pests & farming|పంటలు, వాతావరణం, తెగుళ్లు మరియు వ్యవసాయం గురించి అడగండి", "● Online|● ఆన్‌లైన్");
        add("kn", "Weather advice|ಹವಾಮಾನ ಸಲಹೆ", "Crop disease|ಬೆಳೆ ರೋಗ", "Fertilizer|ಗೊಬ್ಬರ", "Market|ಮಾರುಕಟ್ಟೆ", "Ask anything about farming...|ಕೃಷಿಯ ಬಗ್ಗೆ ಏನನ್ನಾದರೂ ಕೇಳಿ...", "AI Voice Ready|AI ಧ್ವನಿ ಸಿದ್ಧ", "AI Farmer Assistant|AI ರೈತ ಸಹಾಯಕ", "Ask about crops, weather, pests & farming|ಬೆಳೆಗಳು, ಹವಾಮಾನ, ಕೀಟಗಳು ಮತ್ತು ಕೃಷಿಯ ಬಗ್ಗೆ ಕೇಳಿ", "● Online|● ಆನ್‌ಲೈನ್");
        add("gu", "Weather advice|હવામાન સલાહ", "Crop disease|પાક રોગ", "Fertilizer|ખાતર", "Market|બજાર", "Ask anything about farming...|ખેતી વિશે કંઈપણ પૂછો...", "AI Voice Ready|AI વૉઇસ તૈયાર", "AI Farmer Assistant|AI ખેડૂત સહાયક", "Ask about crops, weather, pests & farming|પાક, હવામાન, જીવાત અને ખેતી વિશે પૂછો", "● Online|● ઑનલાઇન");
        add("as", "Weather advice|বতৰৰ পৰামৰ্শ", "Crop disease|শস্যৰ ৰোগ", "Fertilizer|সাৰ", "Market|বজাৰ", "Ask anything about farming...|কৃষিৰ বিষয়ে যিকোনো কথা সোধক...", "AI Voice Ready|AI ভইচ প্ৰস্তুত", "AI Farmer Assistant|AI কৃষক সহায়ক", "Ask about crops, weather, pests & farming|শস্য, বতৰ, কীট-পতংগ আৰু কৃষিৰ বিষয়ে সোধক", "● Online|● অনলাইন");

    }
    private static void add(String lang,String... pairs){
        Map<String,String> m=DATA.computeIfAbsent(lang,k->new HashMap<>());
        for(String p:pairs){
            int i=p.indexOf('|');
            if(i>0)m.put(p.substring(0,i),p.substring(i+1));
        }
    }

    public static String translate(String s,String lang){
        if(s==null || "en".equals(lang)) return s;
        Map<String,String> m=DATA.get(lang);
        if(m==null) return s;
        String v=m.get(s);
        return v != null ? v : s;
    }

    public static void apply(Activity a){
        if(a==null) return;
        String lang=LocaleHelper.getLanguage(a);
        View root=a.findViewById(android.R.id.content);
        if(root!=null) walk(root,lang);

        NavigationView n=root==null?null:root.findViewById(R.id.navigationView);
        if(n!=null) menu(n.getMenu(),lang);
        BottomNavigationView b=root==null?null:root.findViewById(R.id.bottomNavigation);
        if(b!=null) menu(b.getMenu(),lang);
    }

    private static void walk(View v,String lang){
        if(v instanceof TextView){
            TextView t=(TextView)v;
            String original=originalText(t);
            CharSequence current=t.getText();
            CharSequence last=(CharSequence)t.getTag(R.id.translation_last_text);
            if(original==null){
                original=current==null?null:current.toString();
                if(original!=null) t.setTag(R.id.translation_original_text,original);
            } else if(last!=null && current!=null && !last.toString().contentEquals(current)){
                // The app changed this value after our last translation: treat the new value as the source.
                original=current.toString();
                t.setTag(R.id.translation_original_text,original);
            } else if(last==null && current!=null && !current.toString().equals(original)){
                original=current.toString();
                t.setTag(R.id.translation_original_text,original);
            }
            if(original!=null){
                String out=translate(original,lang);
                if(!out.equals(current==null?null:current.toString())) t.setText(out);
                t.setTag(R.id.translation_last_text,out);
            }

            String originalHint=originalHint(t);
            CharSequence currentHint=t.getHint();
            CharSequence lastHint=(CharSequence)t.getTag(R.id.translation_last_hint);
            if(originalHint==null){
                originalHint=currentHint==null?null:currentHint.toString();
                if(originalHint!=null) t.setTag(R.id.translation_original_hint,originalHint);
            } else if(lastHint!=null && currentHint!=null && !lastHint.toString().contentEquals(currentHint)){
                originalHint=currentHint.toString();
                t.setTag(R.id.translation_original_hint,originalHint);
            } else if(lastHint==null && currentHint!=null && !currentHint.toString().equals(originalHint)){
                originalHint=currentHint.toString();
                t.setTag(R.id.translation_original_hint,originalHint);
            }
            if(originalHint!=null){
                String outHint=translate(originalHint,lang);
                if(!outHint.equals(currentHint==null?null:currentHint.toString())) t.setHint(outHint);
                t.setTag(R.id.translation_last_hint,outHint);
            }
        }

        if(v instanceof TextInputLayout){
            TextInputLayout til=(TextInputLayout)v;
            String original=originalText(til);
            CharSequence current=til.getHint();
            CharSequence last=(CharSequence)til.getTag(R.id.translation_last_text);
            if(original==null){
                original=current==null?null:current.toString();
                if(original!=null) til.setTag(R.id.translation_original_text,original);
            } else if(last!=null && current!=null && !last.toString().contentEquals(current)){
                original=current.toString();
                til.setTag(R.id.translation_original_text,original);
            }
            if(original!=null){
                String out=translate(original,lang);
                if(!out.equals(current==null?null:current.toString())) til.setHint(out);
                til.setTag(R.id.translation_last_text,out);
            }
        }

        if(v instanceof Toolbar){
            Toolbar tb=(Toolbar)v;
            CharSequence title=tb.getTitle();
            if(title!=null && title.length()>0){
                String original=originalText(tb);
                CharSequence last=(CharSequence)tb.getTag(R.id.translation_last_text);
                if(original==null || (last!=null && title.toString().equals(last.toString()))){
                    if(original==null){
                        original=title.toString();
                        tb.setTag(R.id.translation_original_text,original);
                    }
                    String out=translate(original,lang);
                    tb.setTitle(out);
                    tb.setTag(R.id.translation_last_text,out);
                }
            }
        }

        if(v instanceof SearchView){
            SearchView sv=(SearchView)v;
            CharSequence q=sv.getQueryHint();
            if(q!=null){
                String original=originalText(sv);
                if(original==null){
                    original=q.toString();
                    sv.setTag(R.id.translation_original_text,original);
                }
                sv.setQueryHint(translate(original,lang));
            }
        }

        if(v instanceof ViewGroup){
            ViewGroup g=(ViewGroup)v;
            for(int i=0;i<g.getChildCount();i++) walk(g.getChildAt(i),lang);
        }
    }

    private static String originalText(View v){
        Object o=v.getTag(R.id.translation_original_text);
        return o==null?null:o.toString();
    }
    private static String originalHint(TextView v){
        Object o=v.getTag(R.id.translation_original_hint);
        return o==null?null:o.toString();
    }

    private static void menu(android.view.Menu m,String lang){
        if(m==null || DATA.get(lang)==null) return;
        for(int i=0;i<m.size();i++){
            android.view.MenuItem it=m.getItem(i);
            String title=it.getTitle()==null?"":it.getTitle().toString();
            String original=it.getIntent()!=null && it.getIntent().getStringExtra("translation_original_title")!=null
                    ? it.getIntent().getStringExtra("translation_original_title") : title;
            if(DATA.get(lang).containsKey(original)){
                if(it.getIntent()==null) {
                    android.content.Intent marker=new android.content.Intent();
                    marker.putExtra("translation_original_title",original);
                    it.setIntent(marker);
                } else {
                    it.getIntent().putExtra("translation_original_title",original);
                }
                it.setTitle(translate(original,lang));
            }
            if(it.hasSubMenu()) menu(it.getSubMenu(),lang);
        }
    }
}
