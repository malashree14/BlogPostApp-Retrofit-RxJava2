package com.myapplication.ui

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.myapplication.R

class PostDetailsActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_post_detail)

        val titleText = findViewById<TextView>(R.id.textDetailTitle)
        val bodyText = findViewById<TextView>(R.id.textDetailBody)

        val title = intent.getStringExtra("title")
        val body = intent.getStringExtra("body")
        titleText.text = title
        bodyText.text = body
    }
}