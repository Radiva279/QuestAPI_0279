package com.example.mydatasiswa.apiservice

import com.example.mydatasiswa.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {

    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("InsertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @GET("baca1Teman.php/{id}")
    suspend fun getStatusSiswa(@Query( value = "id") id: Int): DataSiswa

    @PUT("editTM.php/{id}")
    suspend fun editStatusSiswa(@Query( value="id") id:Int, @Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @DELETE("deleteTM.php/{id}")
    suspend fun hapusStatusSiswa(@Query(value = "id") id: Int):retrofit2.Response<Void>

}