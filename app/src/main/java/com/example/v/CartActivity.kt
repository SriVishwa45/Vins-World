package com.example.v

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var cartAdapter: ItemAdapter
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        recyclerView = findViewById(R.id.recyclerViewCart)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)

        // Get items from MainActivity
        val cartItems =
            intent.getSerializableExtra("cartItems") as? ArrayList<Item>
                ?: arrayListOf()

        cartAdapter = ItemAdapter(cartItems)
        recyclerView.adapter = cartAdapter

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

                // Show Progress
                progressBar.visibility = View.VISIBLE

                // Delay 2 seconds then move to PaymentActivity
                Handler(Looper.getMainLooper()).postDelayed({

                    progressBar.visibility = View.GONE

                    val intent = Intent(this, PaymentActivity::class.java)
                    startActivity(intent)

                }, 2000)

            }
            .setNegativeButton("No", null)
            .show()
    }
}
