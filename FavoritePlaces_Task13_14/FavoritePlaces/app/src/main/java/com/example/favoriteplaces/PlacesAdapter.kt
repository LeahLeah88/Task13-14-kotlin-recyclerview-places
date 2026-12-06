package com.example.favoriteplaces

import java.util.Collections
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.favoriteplaces.databinding.ItemPlaceBinding
import com.example.favoriteplaces.databinding.ItemFeaturedPlaceBinding

class PlacesAdapter(private val places: MutableList<Place>, private val onEdit: (Int) -> Unit, private val onRemoved: (Place, Int) -> Unit) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    class NormalViewHolder(val binding: ItemPlaceBinding) : RecyclerView.ViewHolder(binding.root)
    class FeaturedViewHolder(val binding: ItemFeaturedPlaceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun getItemCount() = places.size
    override fun getItemViewType(position: Int) = places[position].type
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == Place.TYPE_FEATURED)
            FeaturedViewHolder(ItemFeaturedPlaceBinding.inflate(inflater, parent, false))
        else NormalViewHolder(ItemPlaceBinding.inflate(inflater, parent, false))
    }
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val place = places[position]
        holder.itemView.setOnClickListener {
            val index = holder.bindingAdapterPosition
            if (index != RecyclerView.NO_POSITION) onEdit(index)
        }
        fun bind(title: TextView, image: ImageView, favorite: ImageView) {
            title.text = place.title
            image.setImageResource(place.imageRes)
            favorite.setImageResource(if (place.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border)
            favorite.contentDescription = if (place.isFavorite) "Убрать из избранного" else "Добавить в избранное"
            favorite.setOnClickListener {
                val index = holder.bindingAdapterPosition
                if (index != RecyclerView.NO_POSITION) {
                    places[index].isFavorite = !places[index].isFavorite
                    notifyItemChanged(index)
                }
            }
        }
        when (holder) {
            is NormalViewHolder -> with(holder.binding) { bind(title, image, favorite) }
            is FeaturedViewHolder -> with(holder.binding) { bind(title, image, favorite) }
        }
    }
    fun movePlace(from: Int, to: Int): Boolean {
        if (from !in places.indices || to !in places.indices) return false
        if (from < to) {
            for (i in from until to) Collections.swap(places, i, i + 1)
        } else {
            for (i in from downTo to + 1) Collections.swap(places, i, i - 1)
        }
        notifyItemMoved(from, to)
        return true
    }

    fun removePlace(position: Int) {
        if (position !in places.indices) return
        val removed = places.removeAt(position)
        notifyItemRemoved(position)
        onRemoved(removed, position)
    }

    fun restorePlace(place: Place, position: Int) {
        val index = position.coerceIn(0, places.size)
        places.add(index, place)
        notifyItemInserted(index)
    }

    fun renamePlace(position: Int, title: String) {
        if (position !in places.indices) return
        places[position] = places[position].copy(title = title)
        notifyItemChanged(position)
    }

    fun addPlace(place: Place) {
        places.add(place)
        notifyItemInserted(places.lastIndex)
    }
}
