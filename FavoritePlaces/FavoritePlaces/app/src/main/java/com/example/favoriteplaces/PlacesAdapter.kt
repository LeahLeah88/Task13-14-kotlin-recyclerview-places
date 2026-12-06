package com.example.favoriteplaces

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.favoriteplaces.databinding.ItemPlaceBinding
import com.example.favoriteplaces.databinding.ItemFeaturedPlaceBinding

class PlacesAdapter(private val places: MutableList<Place>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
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
    fun addPlace(place: Place) {
        places.add(place)
        notifyItemInserted(places.lastIndex)
    }
}
