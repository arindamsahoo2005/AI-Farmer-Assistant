package com.arindam.aifarmerassistant.learning.videos;

import java.util.ArrayList;
import java.util.List;

public class VideoRepository {

    public List<VideoItem> getVideos(String category) {

        List<VideoItem> list = new ArrayList<>();

        switch (category) {

            case "🧵 Handmade Business":

                list.add(new VideoItem(
                        "🕯 Candle Making",
                        "Learn candle making business",
                        "https://www.youtube.com/results?search_query=candle+making+business"));

                list.add(new VideoItem(
                        "🧼 Soap Making",
                        "Homemade soap business",
                        "https://www.youtube.com/results?search_query=soap+making"));

                list.add(new VideoItem(
                        "👜 Jute Bag Making",
                        "Eco-friendly bag business",
                        "https://www.youtube.com/results?search_query=jute+bag+making"));

                list.add(new VideoItem(
                        "🛍 Paper Bag Making",
                        "Paper bag manufacturing",
                        "https://www.youtube.com/results?search_query=paper+bag+making"));

                break;

            case "💰 Small Business":

                list.add(new VideoItem(
                        "☕ Tea Shop",
                        "Start a tea business",
                        "https://www.youtube.com/results?search_query=tea+shop+business"));

                list.add(new VideoItem(
                        "🥛 Dairy Business",
                        "Small dairy business",
                        "https://www.youtube.com/results?search_query=dairy+business"));

                list.add(new VideoItem(
                        "🐓 Poultry Business",
                        "Profitable poultry business",
                        "https://www.youtube.com/results?search_query=poultry+business"));

                break;

            case "🐄 Dairy Farming":

                list.add(new VideoItem(
                        "🐄 Cow Selection",
                        "Choose high-quality cows",
                        "https://www.youtube.com/results?search_query=cow+selection"));

                list.add(new VideoItem(
                        "🥛 Milk Production",
                        "Increase milk production",
                        "https://www.youtube.com/results?search_query=milk+production"));

                break;

            default:

                list.add(new VideoItem(
                        "🌾 Rice Cultivation",
                        "Complete rice farming guide",
                        "https://www.youtube.com/results?search_query=rice+cultivation"));

                list.add(new VideoItem(
                        "🌱 Wheat Farming",
                        "Modern wheat farming",
                        "https://www.youtube.com/results?search_query=wheat+farming"));

                list.add(new VideoItem(
                        "🍅 Tomato Farming",
                        "Tomato cultivation",
                        "https://www.youtube.com/results?search_query=tomato+farming"));

                list.add(new VideoItem(
                        "🌿 Organic Farming",
                        "Organic farming methods",
                        "https://www.youtube.com/results?search_query=organic+farming"));
            case "🌾 Crop-wise Learning":
break;



            case "🦠 Disease Prevention":

                list.add(new VideoItem(
                        "🍃 Leaf Disease",
                        "Prevent leaf diseases",
                        "https://www.youtube.com/results?search_query=leaf+disease+prevention"));

                list.add(new VideoItem(
                        "🐛 Pest Control",
                        "Organic pest control",
                        "https://www.youtube.com/results?search_query=organic+pest+control"));

                break;


            case "🌿 Organic Farming":

                list.add(new VideoItem(
                        "🌿 Organic Compost",
                        "How to make compost",
                        "https://www.youtube.com/results?search_query=organic+compost"));

                list.add(new VideoItem(
                        "🐄 Vermicompost",
                        "Vermicompost preparation",
                        "https://www.youtube.com/results?search_query=vermicompost"));

                break;


            case "🤖 AI Farming Tips":

                list.add(new VideoItem(
                        "🤖 AI in Agriculture",
                        "AI farming technologies",
                        "https://www.youtube.com/results?search_query=AI+in+agriculture"));

                list.add(new VideoItem(
                        "🚜 Smart Farming",
                        "Smart agriculture",
                        "https://www.youtube.com/results?search_query=smart+farming"));

                break;
        }

        return list;
    }
}