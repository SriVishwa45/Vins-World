package com.example.v

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var itemAdapter: ItemAdapter
    private lateinit var btnMyCart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Notification Channel
        NotificationHelper.createNotificationChannel(this)

        // Request Notification Permission (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    101
                )
            }
        }

        recyclerView = findViewById(R.id.recyclerViewItems)
        btnMyCart = findViewById(R.id.buttonMyCart)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val items = createItemList()
        itemAdapter = ItemAdapter(items)
        recyclerView.adapter = itemAdapter

        btnMyCart.setOnClickListener {
            goToCart()
        }
    }

    // MENU INFLATE
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // MENU CLICK HANDLING
    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.action_about_app -> {
                Toast.makeText(this, "Agri App Version 1.0", Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.action_about_us -> {
                Toast.makeText(this, "Developed by Final Year Students", Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.action_team_details -> {
                Toast.makeText(this, "Team Details Screen", Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.action_team_members -> {
                startActivity(Intent(this, TeamMembersActivity::class.java))
                return true
            }

            R.id.action_project_description -> {
                Toast.makeText(this, "Project Description Screen", Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.action_logout -> {
                Toast.makeText(this, "Logged Out Successfully", Toast.LENGTH_SHORT).show()
                return true
            }

            R.id.action_exit -> {
                finishAffinity()   // Close entire app
                return true
            }

            else -> return super.onOptionsItemSelected(item)
        }
    }

    private fun goToCart() {

        val cartItems = ArrayList<Item>()

        for (item in itemAdapter.items) {
            if (item.quantity > 0) {
                cartItems.add(item)
            }
        }

        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(this, CartActivity::class.java)
        intent.putExtra("cartItems", cartItems)
        startActivity(intent)
    }

    private fun createItemList(): List<Item> {
        return listOf(
            Item("Plastic Chair", 500, R.drawable.chair),
            Item("Plastic Table", 1200, R.drawable.table),
            Item("Storage Box", 350, R.drawable.storage),
            Item("Water Bottle", 150, R.drawable.bottle),
            Item("Laundry Basket", 400, R.drawable.basket)
        )
    }
}
