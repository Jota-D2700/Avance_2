package com.nodocivico.app.ui.report

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nodocivico.app.data.model.ReportEntity
import com.nodocivico.app.databinding.ItemReportBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReportAdapter(private val onClick: (ReportEntity) -> Unit) :
    ListAdapter<ReportEntity, ReportAdapter.ReportViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<ReportEntity>() {
        override fun areItemsTheSame(old: ReportEntity, new: ReportEntity) = old.id == new.id
        override fun areContentsTheSame(old: ReportEntity, new: ReportEntity) = old == new
    }

    inner class ReportViewHolder(private val binding: ItemReportBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(report: ReportEntity) {
            binding.tvTitle.text = report.title
            binding.tvCategory.text = "Categoría: ${report.category} · Prioridad: ${report.priority}"
            binding.tvStatus.text = report.status
            binding.tvDate.text = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(Date(report.createdAt))
            binding.root.setOnClickListener { onClick(report) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReportViewHolder {
        val binding = ItemReportBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ReportViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReportViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}