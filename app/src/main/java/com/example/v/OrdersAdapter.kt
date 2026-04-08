package com.example.v

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OrdersAdapter(private val orders: List<OrderRecord>) :
    RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textOrderItems: TextView = view.findViewById(R.id.textOrderItems)
        val textOrderPrice: TextView = view.findViewById(R.id.textOrderPrice)
        val textOrderDate: TextView = view.findViewById(R.id.textOrderDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        holder.textOrderItems.text = "Items: ${order.itemName}"
        holder.textOrderPrice.text = "Total Price: ₹${order.totalPrice}"
        holder.textOrderDate.text = "Delivery Date: ${order.deliveryTime}"
    }

    override fun getItemCount(): Int = orders.size
}
