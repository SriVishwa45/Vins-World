package com.example.v

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    val items: List<Item>   // <-- private remove panniten
) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val img: ImageView = view.findViewById(R.id.imageViewItem)
        val name: TextView = view.findViewById(R.id.textViewItemName)
        val price: TextView = view.findViewById(R.id.textViewPrice)

        val minus: ImageButton = view.findViewById(R.id.buttonMinus)
        val plus: ImageButton = view.findViewById(R.id.buttonPlus)

        val qty: TextView = view.findViewById(R.id.textViewQuantity)

        val add: Button = view.findViewById(R.id.buttonAdd)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = items[position]

        holder.img.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = "₹${item.price}"
        holder.qty.text = item.quantity.toString()

        // PLUS button
        holder.plus.setOnClickListener {

            item.quantity++
            holder.qty.text = item.quantity.toString()
        }

        // MINUS button
        holder.minus.setOnClickListener {

            if (item.quantity > 0) {
                item.quantity--
                holder.qty.text = item.quantity.toString()
            }
        }

        // ADD button
        holder.add.setOnClickListener {

            if (item.quantity > 0) {

                Toast.makeText(
                    holder.itemView.context,
                    "${item.name} added to cart",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    holder.itemView.context,
                    "Please select quantity first",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
