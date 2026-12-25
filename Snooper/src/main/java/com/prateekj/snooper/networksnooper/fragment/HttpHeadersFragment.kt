package com.prateekj.snooper.networksnooper.fragment


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.prateekj.snooper.databinding.FragmentHeadersBinding
import com.prateekj.snooper.networksnooper.activity.HttpCallActivity.Companion.HTTP_CALL_ID
import com.prateekj.snooper.networksnooper.adapter.HttpHeaderAdapter
import com.prateekj.snooper.networksnooper.database.SnooperRepo
import com.prateekj.snooper.networksnooper.viewmodel.HttpCallViewModel

class HttpHeadersFragment : Fragment() {

  override fun onCreateView(
    inflater: LayoutInflater,
    container: ViewGroup?,
    savedInstanceState: Bundle?
  ): View {
    super.onCreateView(inflater, container, savedInstanceState)
    val binding = FragmentHeadersBinding.inflate(inflater, container, false)
    val snooperRepo = SnooperRepo(requireActivity())
    val httpCallId = requireArguments().getLong(HTTP_CALL_ID)
    val httpCallRecord = snooperRepo.findById(httpCallId)
    val httpCallViewModel = HttpCallViewModel(httpCallRecord)
    binding.generalDetail.url.text = httpCallViewModel.url
    binding.generalDetail.method.text = httpCallViewModel.method
    binding.generalDetail.statusCode.text = httpCallViewModel.statusCode
    binding.generalDetail.statusText.text = httpCallViewModel.statusText
    binding.generalDetail.timeStamp.text = httpCallViewModel.timeStamp
    binding.generalDetail.responseInfoContainer.visibility = httpCallViewModel.responseInfoVisibility
    binding.generalDetail.errorText.visibility = httpCallViewModel.failedTextVisibility
    binding.responseHeaderList.adapter =
      HttpHeaderAdapter.newInstance(httpCallViewModel.responseHeaders)
    binding.requestHeaderList.adapter =
      HttpHeaderAdapter.newInstance(httpCallViewModel.requestHeaders)
    binding.responseHeaderContainer.visibility = httpCallViewModel.responseHeaderVisibility
    binding.requestHeaderContainer.visibility = httpCallViewModel.requestHeaderVisibility
    return binding.root
  }
}
