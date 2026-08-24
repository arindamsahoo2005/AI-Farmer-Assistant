package com.arindam.aifarmerassistant.specialist;

import java.util.ArrayList;
import java.util.List;

public class SpecialistRepository {

    public List<CropSpecialist> getSpecialists() {

        List<CropSpecialist> list = new ArrayList<>();

        list.add(new CropSpecialist(
                "Dr. Rajesh Kumar",
                "Agricultural Officer",
                "9876543210",
                "9876543210",
                "District Agriculture Office",
                "https://maps.google.com/?q=District+Agriculture+Office"
        ));

        list.add(new CropSpecialist(
                "Dr. Anita Sharma",
                "Plant Pathologist",
                "9123456780",
                "9123456780",
                "Krishi Vigyan Kendra",
                "https://maps.google.com/?q=Krishi+Vigyan+Kendra"
        ));

        list.add(new CropSpecialist(
                "Mr. S. Das",
                "Soil Scientist",
                "9988776655",
                "9988776655",
                "Soil Testing Laboratory",
                "https://maps.google.com/?q=Soil+Testing+Laboratory"
        ));

        list.add(new CropSpecialist(
                "Dr. P. Singh",
                "Crop Protection Expert",
                "9876501234",
                "9876501234",
                "Agriculture Research Centre",
                "https://maps.google.com/?q=Agriculture+Research+Centre"
        ));

        list.add(new CropSpecialist(
                "Dr. Vivek Gupta",
                "Horticulture Officer",
                "9812345678",
                "9812345678",
                "District Horticulture Office",
                "https://maps.google.com/?q=Horticulture+Office"
        ));

        list.add(new CropSpecialist(
                "Mrs. Neha Patel",
                "Seed Technology Expert",
                "9898989898",
                "9898989898",
                "Certified Seed Centre",
                "https://maps.google.com/?q=Seed+Centre"
        ));

        list.add(new CropSpecialist(
                "Dr. Arjun Mehta",
                "Plant Nutrition Specialist",
                "9789012345",
                "9789012345",
                "Agricultural University",
                "https://maps.google.com/?q=Agricultural+University"
        ));

        list.add(new CropSpecialist(
                "Mr. Amit Roy",
                "Fertilizer Advisor",
                "9678901234",
                "9678901234",
                "Fertilizer Service Center",
                "https://maps.google.com/?q=Fertilizer+Service+Center"
        ));

        list.add(new CropSpecialist(
                "Dr. Ritu Sharma",
                "Pest Management Expert",
                "9567890123",
                "9567890123",
                "Integrated Pest Management Center",
                "https://maps.google.com/?q=IPM+Center"
        ));

        list.add(new CropSpecialist(
                "Mr. K. Mohan",
                "Organic Farming Consultant",
                "9456789012",
                "9456789012",
                "Organic Farming Resource Centre",
                "https://maps.google.com/?q=Organic+Farming+Centre"
        ));

        list.add(new CropSpecialist(
                "Dr. Sunil Verma",
                "Water Management Expert",
                "9345678901",
                "9345678901",
                "Irrigation Department",
                "https://maps.google.com/?q=Irrigation+Department"
        ));

        list.add(new CropSpecialist(
                "Dr. Meera Joshi",
                "Agri Extension Officer",
                "9234567890",
                "9234567890",
                "Block Agriculture Office",
                "https://maps.google.com/?q=Block+Agriculture+Office"
        ));

        return list;
    }
}