package com.arindam.aifarmerassistant.cloudinary;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CloudinaryApi {

    private static final String BASE_URL =
            "https://api.cloudinary.com/";

    private static Retrofit retrofit;

    public static CloudinaryService getService() {

        if(retrofit==null){

            retrofit=new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(
                            GsonConverterFactory.create())
                    .build();

        }

        return retrofit.create(CloudinaryService.class);

    }

}