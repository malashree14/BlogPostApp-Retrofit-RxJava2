package com.myapplication.network

import com.myapplication.model.Post
import io.reactivex.Single
import retrofit2.http.GET

interface ApiService {

    // single - one successful response or an error.
    @GET("posts")
    fun getPosts(): Single<List<Post>>
}