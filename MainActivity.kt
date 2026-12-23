package com.together.counter

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var tvDaysCount: TextView
    private lateinit var tvOnlineStatus: TextView
    private lateinit var database: DatabaseReference

    // Yahan apni relationship start date daal dena (dd-MM-yyyy)
    private val startDateStr = "01-01-2025"

    // Apne phone ke liye "om" aur Anjali ke phone ke liye "anjali" rakhna
    private val myUserId = "om"
    private val partnerUserId = "anjali"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDaysCount = findViewById(R.id.tvDaysCount)
        tvOnlineStatus = findViewById(R.id.tvOnlineStatus)

        updateDaysCounter()

        database = FirebaseDatabase.getInstance().reference.child("status")
        setupPresenceSystem()
        listenPartnerStatus()
    }

    private fun updateDaysCounter() {
        try {
            val sdf = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault
                                       
