package com.example.tiendacomics.ui.main

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tiendacomics.data.model.Comic
import com.example.tiendacomics.databinding.ItemComicBinding
import com.example.tiendacomics.ui.detail.ComicDetailActivity

class ComicsAdapter(private var comics: List<Comic>) :
    RecyclerView.Adapter<ComicsAdapter.ComicViewHolder>() {

    inner class ComicViewHolder(private val binding: ItemComicBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(comic: Comic) {
            binding.titleComic.text = comic.title
            binding.authorComic.text = comic.author
            binding.priceComic.text = "$${comic.price}"
            binding.editorialComic.text = comic.editorial


            Glide.with(binding.root.context)
                .load(comic.imageUrl)
                .into(binding.imageComic)

            // Al hacer clic, abrimos la vista de detalle
            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, ComicDetailActivity::class.java)
                intent.putExtra("title", comic.title)
                intent.putExtra("author", comic.author)
                intent.putExtra("price", comic.price)
                intent.putExtra("imageUrl", comic.imageUrl)
                intent.putExtra("description", comic.description)
                intent.putExtra("editorial", comic.editorial)
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComicViewHolder {
        val binding = ItemComicBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ComicViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ComicViewHolder, position: Int) {
        holder.bind(comics[position])
    }

    override fun getItemCount(): Int = comics.size

    fun updateData(newComics: List<Comic>) {
        comics = newComics
        notifyDataSetChanged()
    }
}
