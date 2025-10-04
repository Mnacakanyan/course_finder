package com.course.feature_home.presentation.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.course.feature_home.R

class CourseAdapter(
    private val items: List<CourseUiModel>,
    private val onItemClick: (CourseUiModel) -> Unit
) : RecyclerView.Adapter<CourseAdapter.VH>() {


    override fun onCreateViewHolder(parent: ViewGroup, _viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_course, parent, false)
        return VH(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }


    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvSubtitle: TextView = itemView.findViewById(R.id.tvSubtitle)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        private val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        private val imgSave : ImageView = itemView.findViewById(R.id.imgSave)

        private val flSave: FrameLayout = itemView.findViewById(R.id.flSave)

        fun bind(item: CourseUiModel) {
            tvTitle.text = item.title
            tvSubtitle.text = item.description
            tvPrice.text = item.price
            tvRating.text = item.rate
            tvDate.text = item.startDate

            if (item.hasLike) {
                imgSave.setImageResource(R.drawable.ic_save_filled)
            } else {
                imgSave.setImageResource(R.drawable.ic_save)
            }

            flSave.setOnClickListener {
                onItemClick(item)
            }
        }
    }
}