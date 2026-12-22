package com.myapplication.repository

import android.util.Log
import com.myapplication.model.Post
import com.myapplication.network.RetrofitClient
import io.reactivex.Single

class PostRepository {

    private val apiService = RetrofitClient.apiService

    fun getPosts(): Single<List<Post>> {
        Log.e("@@@ postsss", "${apiService.getPosts()}")
        return apiService.getPosts()
    }
}