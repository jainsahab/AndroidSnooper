package com.prateekj.snooper.networksnooper.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat.getColor
import androidx.recyclerview.widget.RecyclerView
import com.prateekj.snooper.databinding.ActivityHttpCallListItemBinding
import com.prateekj.snooper.networksnooper.model.HttpCallRecord
import com.prateekj.snooper.networksnooper.viewmodel.HttpCallViewModel

class HttpCallListAdapter(
  private var httpCallRecords: MutableList<HttpCallRecord>,
  private val listener: HttpCallListClickListener
) : RecyclerView.Adapter<HttpCallListAdapter.HttpCallViewHolder>() {

  class HttpCallViewHolder(
    private val binding: ActivityHttpCallListItemBinding,
    private val listener: HttpCallListClickListener
  ) : RecyclerView.ViewHolder(binding.root) {

    @SuppressLint("ResourceAsColor")
    fun bind(httpCall: HttpCallRecord) {
      val httpCallViewModel = HttpCallViewModel(httpCall)
      val context = binding.root.context
      binding.url.text = httpCallViewModel.url
      binding.method.text = httpCallViewModel.method
      binding.statusCode.text = httpCallViewModel.statusCode
      binding.statusText.text = httpCallViewModel.statusText
      binding.timeStamp.text = httpCallViewModel.timeStamp
      binding.responseInfoContainer.visibility = httpCallViewModel.responseInfoVisibility
      binding.errorText.visibility = httpCallViewModel.failedTextVisibility

      binding.method.setTextColor(getColor(context, httpCallViewModel.getStatusColor()))
      binding.statusCode.setTextColor(getColor(context, httpCallViewModel.getStatusColor()))
      binding.statusText.setTextColor(getColor(context, httpCallViewModel.getStatusColor()))
      setClickListener(httpCall)
    }

    private fun setClickListener(httpCall: HttpCallRecord) {
      this.itemView.setOnClickListener { listener.onClick(httpCall) }
    }

  }

  override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HttpCallViewHolder {
    val binding = ActivityHttpCallListItemBinding.inflate(
      LayoutInflater.from(parent.context),
      parent,
      false
    )
    return HttpCallViewHolder(binding, listener)
  }

  override fun onBindViewHolder(holder: HttpCallViewHolder, position: Int) {
    holder.bind(httpCallRecords[position])
  }

  override fun getItemCount(): Int {
    return httpCallRecords.size
  }

  fun refreshData(httpCallRecords: MutableList<HttpCallRecord>) {
    this.httpCallRecords = httpCallRecords
  }

  fun appendData(httpCallRecords: List<HttpCallRecord>) {
    this.httpCallRecords.addAll(httpCallRecords)
  }
}
