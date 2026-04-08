package com.example.v

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        val address = findViewById<TextView>(R.id.layoutAddress)
        val phone = findViewById<TextView>(R.id.layoutPhone)
        val mail = findViewById<TextView>(R.id.layoutMail)

        // 📍 Maps open
        address.setOnClickListener {
            val uri = Uri.parse("geo:0,0?q=11.1271,78.6569")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }

        // 📞 Dial
        phone.setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL,
                Uri.parse("tel:6385692314")))
        }

        // 📧 Mail
        mail.setOnClickListener {
            startActivity(Intent(Intent.ACTION_SENDTO,
                Uri.parse("mailto:srivishwagj@gmail.com")))
        }
    }
}