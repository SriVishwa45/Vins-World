package com.example.v

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    val items: List<Item>
) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val img: ImageView = view.findViewById(R.id.imageViewItem)
        val name: TextView = view.findViewById(R.id.textViewName)
        val price: TextView = view.findViewById(R.id.textViewPrice)

        val minus: ImageButton = view.findViewById(R.id.buttonMinus)
        val plus: ImageButton = view.findViewById(R.id.buttonPlus)

        val qty: TextView = view.findViewById(R.id.textViewQuantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = items[position]

        holder.img.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = "₹${item.price}"
        holder.qty.text = item.quantity.toString()

        holder.plus.setOnClickListener {

            item.quantity++
            holder.qty.text = item.quantity.toString()
        }

        holder.minus.setOnClickListener {

            if (item.quantity > 0) {
                item.quantity--
                holder.qty.text = item.quantity.toString()
            }
        }
    }
}