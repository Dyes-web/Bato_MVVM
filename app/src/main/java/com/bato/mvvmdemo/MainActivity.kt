package com.bato.mvvmdemo

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bato.mvvmdemo.data.User
import com.bato.mvvmdemo.ui.UserAdapter

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find views
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val loadingLayout = findViewById<LinearLayout>(R.id.loadingLayout)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Create sample data
        val sampleUsers = listOf(
            User(1, "Captain Alex Bato", "alex@bato.space", "Commander", "Mars", "ONLINE"),
            User(2, "Dr. Sarah Bato", "sarah@bato.space", "Scientist", "Titan", "ONLINE"),
            User(3, "Engineer Max Bato", "max@bato.space", "Engineer", "Moon", "OFFLINE")
        )

        // Create and set adapter
        val adapter = UserAdapter(sampleUsers)
        recyclerView.adapter = adapter

        // Show data, hide loading
        loadingLayout.visibility = android.view.View.GONE
        recyclerView.visibility = android.view.View.VISIBLE
        tvEmpty.visibility = android.view.View.GONE
        tvStatus.text = "${sampleUsers.size} crew members loaded"
    }
}