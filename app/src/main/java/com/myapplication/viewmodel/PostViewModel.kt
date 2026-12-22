package com.myapplication.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.myapplication.model.Post
import com.myapplication.repository.PostRepository
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers

class PostViewModel : ViewModel() {
    private val repository = PostRepository()
    private val compositeDisposable = CompositeDisposable() // Manage multiple subscriptions
    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchPosts() {
        _loading.value = true
        _error.value = ""
        Log.e("@@@ inside", "fetchPosts")

        val disposable = repository.getPosts()
            .subscribeOn(Schedulers.io()) // execute API operation on background thread
            .observeOn(AndroidSchedulers.mainThread()) // observe results on main thread
            .subscribe({ result ->
                Log.e("@@@ result", "${result.size}")
                _posts.value = result
                _loading.value = false
            },
   { throwable ->
                Log.e("@@@ error", "${throwable.message}")
                _error.value = throwable.message ?: "Something went wrong"
                _loading.value = false
            })
        compositeDisposable.add(disposable)
    }

    override fun onCleared() {
        compositeDisposable.clear()
        super.onCleared()
    }


}