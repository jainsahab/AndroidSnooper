package com.prateekj.snooper.networksnooper.adapter

import android.view.LayoutInflater.from
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.prateekj.snooper.databinding.HeaderListItemBinding
import com.prateekj.snooper.networksnooper.model.HttpHeader
import com.prateekj.snooper.networksnooper.viewmodel.HttpHeaderViewModel

class HttpHeaderAdapter private constructor(headers: List<HttpHeader>) : BaseAdapter() {


  private val viewModels: List<HttpHeaderViewModel>

  init {
    viewModels = toViewModels(headers)
  }

  override fun getCount(): Int {
    return viewModels.size
  }

  override fun getItem(position: Int): Any {
    return viewModels[position]
  }

  override fun getItemId(position: Int): Long {
    return position.toLong()
  }

  override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
    val viewModel = viewModels[position]
    val binding = if (convertView == null) {
      HeaderListItemBinding.inflate(from(parent.context), parent, false).also {
        it.root.tag = it
      }
    } else {
      convertView.tag as HeaderListItemBinding
    }
    return bindView(binding, viewModel)
  }

  private fun bindView(binding: HeaderListItemBinding, viewModel: HttpHeaderViewModel): View {
    binding.headerName.text = viewModel.headerName()
    binding.headerValue.text = viewModel.headerValues()
    return binding.root
  }


  private fun toViewModels(headers: List<HttpHeader>): List<HttpHeaderViewModel> {
    return headers.map { HttpHeaderViewModel(it) }
  }

  companion object {
    fun newInstance(headers: List<HttpHeader>): HttpHeaderAdapter {
      return HttpHeaderAdapter(headers)
    }
  }
}
