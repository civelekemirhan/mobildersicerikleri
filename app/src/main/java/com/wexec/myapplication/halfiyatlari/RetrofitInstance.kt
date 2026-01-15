package com.wexec.myapplication.halfiyatlari

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val retrofit = Retrofit.Builder()
        .baseUrl("https://openapi.izmir.bel.tr/api/ibb/halfiyatlari/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(HalFiyatApi::class.java)

}