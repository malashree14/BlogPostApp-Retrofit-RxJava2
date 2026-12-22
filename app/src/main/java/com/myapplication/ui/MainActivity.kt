package com.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.myapplication.R
import com.myapplication.adapter.PostAdapter
import com.myapplication.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: PostViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorText: TextView
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        errorText = findViewById(R.id.errorText)

        Log.e("@@@ inside", "MainActivity onCreate")

        adapter = PostAdapter { post ->
            Log.e("@@@ inside", "adapter click")
            val intent = Intent(this, PostDetailsActivity::class.java)
            intent.putExtra("title", post.title)
            intent.putExtra("body", post.body)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        observeViewModel()
        Log.e("@@@ before fetch", "fetchPosts")
        viewModel.fetchPosts()
    }

    fun observeViewModel() {
        viewModel.posts.observe(this) { posts ->
            adapter.updatePosts(posts)
            recyclerView.visibility = View.VISIBLE
            errorText.visibility = View.GONE
        }

        viewModel.loading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading)
                View.VISIBLE
            else
                View.GONE
        }

        viewModel.error.observe(this) { message ->
            if (!message.isNullOrEmpty()) {
                errorText.visibility = View.VISIBLE
                errorText.text = message
            }
        }
    }
}