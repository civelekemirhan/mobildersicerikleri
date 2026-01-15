package com.wexec.myapplication.halfiyatlari

import retrofit2.Response
import retrofit2.http.GET

interface HalFiyatApi {
    @GET("sebzemeyve")
    suspend fun getHalFiyatlari(): Response<HalFiyatResponse>
}