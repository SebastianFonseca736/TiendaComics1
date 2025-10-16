package com.example.tiendacomics.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.tiendacomics.databinding.ActivityComicDetailBinding

class ComicDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityComicDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComicDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val author = intent.getStringExtra("author")
        val editorial = intent.getStringExtra("editorial")
        val price = intent.getDoubleExtra("price", 0.0)
        val imageUrl = intent.getStringExtra("imageUrl")
        val description = intent.getStringExtra("description")



        binding.titleDetail.text = title
        binding.authorDetail.text = author
        binding.descDetail.text = editorial
        binding.priceDetail.text = "$$price"
        binding.descDetail.text = description





        Glide.with(this).load(imageUrl).into(binding.imageDetail)
    }
}
