package com.example.v

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class OrdersActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var noOrdersText: TextView
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressed() }

        recyclerView = findViewById(R.id.recyclerViewOrders)
        noOrdersText = findViewById(R.id.textViewNoOrders)
        dbHelper = DatabaseHelper(this)

        recyclerView.layoutManager = LinearLayoutManager(this)

        loadOrders()
    }

    private fun loadOrders() {
        val orders = dbHelper.getAllOrders()

        if (orders.isEmpty()) {
            noOrdersText.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            noOrdersText.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            val adapter = OrdersAdapter(orders)
            recyclerView.adapter = adapter
        }
    }
}
