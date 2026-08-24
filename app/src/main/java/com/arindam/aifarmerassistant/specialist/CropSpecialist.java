package com.arindam.aifarmerassistant.specialist;

public class CropSpecialist {

    private String name;
    private String designation;
    private String phone;
    private String whatsapp;
    private String address;
    private String mapUrl;

    public CropSpecialist(String name,
                          String designation,
                          String phone,
                          String whatsapp,
                          String address,
                          String mapUrl) {

        this.name = name;
        this.designation = designation;
        this.phone = phone;
        this.whatsapp = whatsapp;
        this.address = address;
        this.mapUrl = mapUrl;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public String getPhone() {
        return phone;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public String getAddress() {
        return address;
    }

    public String getMapUrl() {
        return mapUrl;
    }
}