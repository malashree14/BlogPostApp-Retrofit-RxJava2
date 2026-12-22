package com.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.myapplication.R
import com.myapplication.model.Post

class PostAdapter(
    private val onItemClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private val postList = mutableListOf<Post>()

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val titleText: TextView = itemView.findViewById(R.id.tvTitle)
        val bodyText: TextView = itemView.findViewById(R.id.tvBody)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
        holder.titleText.text = post.title
        holder.bodyText.text = post.body

        holder.itemView.setOnClickListener {
            onItemClick(post)
        }
    }

    override fun getItemCount(): Int {
        return postList.size
    }

    fun updatePosts(newPost: List<Post>) {
        postList.clear()
        postList.addAll(newPost)
        notifyDataSetChanged()
    }
}