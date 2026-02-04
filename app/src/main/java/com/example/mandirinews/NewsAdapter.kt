package com.example.mandirinews

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mandirinews.databinding.ItemNewsBinding
import dev.rakamin.newsapp.model.Article

class NewsAdapter(private val articles: List<Article>) :
    RecyclerView.Adapter<NewsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = articles.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(articles[position], position == 0)
    }

    class ViewHolder(private val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(article: Article, isFirst: Boolean) {
            binding.tvTitle.text = article.title
            binding.tvAuthor.text = article.author ?: "Unknown Source"

            val params = binding.imgNews.layoutParams
            if (isFirst) {
                params.height = 700
            } else {
                params.height = 500
            }
            binding.imgNews.layoutParams = params

            Glide.with(itemView.context)
                .load(article.urlToImage)
                .centerCrop()
                .placeholder(android.R.color.darker_gray)
                .into(binding.imgNews)
        }
    }
}