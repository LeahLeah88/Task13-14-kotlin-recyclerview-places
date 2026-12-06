package com.example.favoriteplaces

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.favoriteplaces.databinding.FragmentPlacesBinding

class PlacesFragment : Fragment() {
    private var _binding: FragmentPlacesBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: PlacesAdapter
    private val places = mutableListOf(
        Place("Горы", R.drawable.ic_gallery, Place.TYPE_FEATURED),
        Place("Париж", R.drawable.ic_compass, Place.TYPE_NORMAL),
        Place("Лондон", R.drawable.ic_map, Place.TYPE_NORMAL),
        Place("Море", R.drawable.ic_gallery, Place.TYPE_FEATURED),
        Place("Казань", R.drawable.ic_gallery, Place.TYPE_NORMAL)
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        savedInstanceState?.getStringArrayList("titles")?.let { titles ->
            val images = savedInstanceState.getIntArray("images") ?: return@let
            val types = savedInstanceState.getIntArray("types") ?: return@let
            val favorites = savedInstanceState.getBooleanArray("favorites") ?: return@let
            places.clear()
            titles.forEachIndexed { i, title -> places.add(Place(title, images[i], types[i], favorites[i])) }
        }
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList("titles", ArrayList(places.map { it.title }))
        outState.putIntArray("images", places.map { it.imageRes }.toIntArray())
        outState.putIntArray("types", places.map { it.type }.toIntArray())
        outState.putBooleanArray("favorites", places.map { it.isFavorite }.toBooleanArray())
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPlacesBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = PlacesAdapter(places)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        binding.fab.setOnClickListener { showAddDialog() }
    }
    private fun showAddDialog() {
        val context = requireContext()
        val content = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (24 * resources.displayMetrics.density).toInt()
            setPadding(pad, 0, pad, 0)
        }
        val input = EditText(context).apply { hint = "Название места"; setSingleLine(true) }
        val normal = RadioButton(context).apply { id = View.generateViewId(); text = "Обычная карточка" }
        val featured = RadioButton(context).apply { id = View.generateViewId(); text = "Большая карточка" }
        val choices = RadioGroup(context).apply { addView(normal); addView(featured); check(normal.id) }
        content.addView(input)
        content.addView(choices)
        val dialog = AlertDialog.Builder(context).setTitle("Добавить место")
            .setView(content).setPositiveButton("Добавить", null).setNegativeButton("Отмена", null).create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val title = input.text.toString().trim()
                if (title.isEmpty()) { input.error = "Введите название"; return@setOnClickListener }
                val type = if (choices.checkedRadioButtonId == featured.id) Place.TYPE_FEATURED else Place.TYPE_NORMAL
                adapter.addPlace(Place(title, R.drawable.ic_gallery, type))
                binding.recyclerView.smoothScrollToPosition(places.lastIndex)
                dialog.dismiss()
            }
        }
        dialog.show()
    }
    override fun onDestroyView() {
        binding.recyclerView.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
