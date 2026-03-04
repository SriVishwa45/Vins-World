package com.example.v

import java.io.Serializable

data class Item(

    val name: String,
    val price: Int,
    val image: Int,
    var quantity: Int = 0

) : Serializable
