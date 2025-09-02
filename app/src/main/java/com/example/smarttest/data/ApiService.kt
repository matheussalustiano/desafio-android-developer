package com.example.smarttest.data

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("buscarCEP/{cep}/json/")
    fun getAddress(@Path("cep") cep: String): Call<AddressResponse>
}
