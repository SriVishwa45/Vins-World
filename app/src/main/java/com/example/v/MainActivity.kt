package com.example.v

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var itemAdapter: ItemAdapter
    private lateinit var btnMyCart: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        NotificationHelper.createNotificationChannel(this)
        requestNotificationPermission()

        recyclerView = findViewById(R.id.recyclerViewItems)
        btnMyCart = findViewById(R.id.buttonMyCart)

        // 2 column product grid
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val items = createItemList()
        itemAdapter = ItemAdapter(items)

        recyclerView.adapter = itemAdapter

        btnMyCart.setOnClickListener {
            goToCart()
        }
    }

    private fun requestNotificationPermission() {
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
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {
            R.id.action_my_orders -> {
                startActivity(Intent(this, OrdersActivity::class.java))
                true
            }
            R.id.action_about_us -> {
                startActivity(Intent(this, AboutUsActivity::class.java))
                true
            }
            R.id.action_services -> {
                // Future services page
                true
            }

            R.id.action_contact -> {
                startActivity(Intent(this, ContactActivity::class.java))
                true
            }

            R.id.action_exit -> {
                finishAffinity()
                true
            }

            else -> super.onOptionsItemSelected(item)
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
