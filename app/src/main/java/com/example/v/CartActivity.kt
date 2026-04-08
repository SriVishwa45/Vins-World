package com.example.v

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var cartAdapter: ItemAdapter
    private lateinit var progressBar: ProgressBar

    private lateinit var totalItemsText: TextView
    private lateinit var totalPriceText: TextView
    
    private var totalItems = 0
    private var totalPrice = 0
    private var itemNames = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val toolbar: Toolbar = findViewById(R.id.toolbarCart)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        recyclerView = findViewById(R.id.recyclerViewCart)
        progressBar = findViewById(R.id.progressBar)

        totalItemsText = findViewById(R.id.textTotalItems)
        totalPriceText = findViewById(R.id.textTotalPrice)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val cartItems =
            intent.getSerializableExtra("cartItems") as? ArrayList<Item>
                ?: arrayListOf()

        cartAdapter = ItemAdapter(cartItems)
        recyclerView.adapter = cartAdapter

        // 🔹 Calculate total items and price
        val nameList = mutableListOf<String>()
        for (item in cartItems) {
            totalItems += item.quantity
            totalPrice += item.quantity * item.price
            nameList.add("${item.name} (${item.quantity})")
        }
        itemNames = nameList.joinToString(", ")

        totalItemsText.text = "Items: $totalItems"
        totalPriceText.text = "Total: ₹$totalPrice"

        val buyButton: Button = findViewById(R.id.buttonBuy)

        buyButton.setOnClickListener {
            showConfirmationDialog()
        }
    }

    private fun showConfirmationDialog() {

        AlertDialog.Builder(this)
            .setTitle("Confirm Purchase")
            .setMessage("Are you sure you want to buy?")
            .setPositiveButton("Yes") { _: DialogInterface, _: Int ->

                progressBar.visibility = View.VISIBLE

                Handler(Looper.getMainLooper()).postDelayed({

                    progressBar.visibility = View.GONE

                    val intent = Intent(this, PaymentActivity::class.java)
                    intent.putExtra("totalPrice", totalPrice)
                    intent.putExtra("totalItems", totalItems)
                    intent.putExtra("itemNames", itemNames)
                    startActivity(intent)

                }, 2000)

            }
            .setNegativeButton("No", null)
            .show()
    }
}
