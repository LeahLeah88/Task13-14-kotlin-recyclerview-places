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
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.example.favoriteplaces.databinding.FragmentPlacesBinding

class PlacesFragment : Fragment() {
    private var _binding: FragmentPlacesBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: PlacesAdapter
    private var touchHelper: ItemTouchHelper? = null
    private var undoSnackbar: Snackbar? = null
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
        adapter = PlacesAdapter(places, ::showEditDialog) { removed, position ->
            undoSnackbar?.dismiss()
            undoSnackbar = Snackbar.make(binding.root, "Место удалено", Snackbar.LENGTH_LONG)
                .setAnchorView(binding.fab)
                .setAction("Отменить") { adapter.restorePlace(removed, position) }
            undoSnackbar?.show()
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        touchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder,
                                target: RecyclerView.ViewHolder): Boolean {
                return adapter.movePlace(viewHolder.bindingAdapterPosition, target.bindingAdapterPosition)
            }
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                adapter.removePlace(viewHolder.bindingAdapterPosition)
            }
        }).also { it.attachToRecyclerView(binding.recyclerView) }
        binding.fab.setOnClickListener { showAddDialog() }
    }
    private fun showEditDialog(position: Int) {
        val place = places.getOrNull(position) ?: return
        val input = EditText(requireContext()).apply {
            setSingleLine(true)
            setText(place.title)
            setSelection(text.length)
        }
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Изменить название")
            .setView(input)
            .setPositiveButton("Сохранить", null)
            .setNegativeButton("Отмена", null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val title = input.text.toString().trim()
                if (title.isEmpty()) {
                    input.error = "Введите название"
                } else {
                    val index = places.indexOfFirst { it === place }
                    adapter.renamePlace(index, title)
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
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
        undoSnackbar?.dismiss()
        undoSnackbar = null
        touchHelper?.attachToRecyclerView(null)
        touchHelper = null
        binding.recyclerView.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
