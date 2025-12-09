package com.example.menulateral

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.menulateral_contextual.R

class PhotoAdapter(private val items: List<Int>) : RecyclerView.Adapter<PhotoAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.photo_image)
        val title: TextView = itemView.findViewById(R.id.photo_title)
        val card: CardView = itemView.findViewById(R.id.photo_card)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_photo, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val resId = items[position]
        holder.image.load(resId) {
            crossfade(true)
        }
        holder.title.text = "Card ${position + 1}"
        // puedes añadir listeners para aceptar/cancelar etc.
    }
}