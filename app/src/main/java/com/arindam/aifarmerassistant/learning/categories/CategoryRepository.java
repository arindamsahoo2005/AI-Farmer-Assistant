package com.arindam.aifarmerassistant.learning.categories;

import java.util.ArrayList;
import java.util.List;

public class CategoryRepository {

    public List<CategoryItem> getCategories() {

        List<CategoryItem> list = new ArrayList<>();

        list.add(new CategoryItem(
                "🎥 Farming Videos",
                "Watch farming tutorials",
                ""));

        list.add(new CategoryItem(
                "🧵 Handmade Business",
                "Learn handmade products",
                ""));

        list.add(new CategoryItem(
                "💰 Small Business",
                "Start your own business",
                ""));

        list.add(new CategoryItem(
                "🐄 Dairy Farming",
                "Milk production training",
                ""));

        list.add(new CategoryItem(
                "🐓 Poultry Farming",
                "Chicken farming tutorials",
                ""));

        list.add(new CategoryItem(
                "🐟 Fish Farming",
                "Fish cultivation guide",
                ""));

        list.add(new CategoryItem(
                "🐝 Bee Keeping",
                "Honey production training",
                ""));

        list.add(new CategoryItem(
                "🍄 Mushroom Farming",
                "Commercial mushroom cultivation",
                ""));

        list.add(new CategoryItem(
                "🌿 Organic Farming",
                "Organic agriculture",
                ""));

        list.add(new CategoryItem(
                "📄 PDF Guides",
                "Agriculture books and guides",
                ""));

        list.add(new CategoryItem(
                "📰 Articles",
                "Latest agriculture articles",
                ""));

        return list;
    }
}