package com.example.v

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import java.util.Calendar

class PaymentActivity : AppCompatActivity() {

    private lateinit var selectedText: TextView
    private var selectedDateTime: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val continueButton: Button = findViewById(R.id.buttonContinue)
        val selectButton: Button = findViewById(R.id.buttonSelectDateTime)
        selectedText = findViewById(R.id.textViewSelectedDateTime)

        val totalPrice = intent.getIntExtra("totalPrice", 0)
        val totalItems = intent.getIntExtra("totalItems", 0)
        val itemNames = intent.getStringExtra("itemNames") ?: ""

        selectButton.setOnClickListener {
            openDatePicker()
        }

        continueButton.setOnClickListener {

            if (selectedDateTime.isEmpty()) {
                selectedText.text = "Please select delivery date & time!"
                return@setOnClickListener
            }

            // Save to SQLite
            val dbHelper = DatabaseHelper(this)
            dbHelper.addOrder(itemNames, totalItems, totalPrice, selectedDateTime)

            val intent = Intent(this, OrderPlacedActivity::class.java)
            intent.putExtra("deliveryDateTime", selectedDateTime)
            startActivity(intent)
        }
    }

    private fun openDatePicker() {

        val calendar = Calendar.getInstance()

        val datePicker = DatePickerDialog(
            this,
            { _, year, month, day ->

                val timePicker = TimePickerDialog(
                    this,
                    { _, hour, minute ->

                        selectedDateTime =
                            "$day/${month + 1}/$year  $hour:$minute"

                        selectedText.text = "Delivery: $selectedDateTime"

                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                )

                timePicker.show()

            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Prevent selecting past dates
        datePicker.datePicker.minDate = System.currentTimeMillis()

        datePicker.show()
    }
}
