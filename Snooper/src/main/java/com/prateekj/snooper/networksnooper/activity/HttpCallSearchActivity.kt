package com.prateekj.snooper.networksnooper.activity

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import android.view.View
import android.widget.TextView

import com.prateekj.snooper.R
import com.prateekj.snooper.customviews.DividerItemDecoration
import com.prateekj.snooper.infra.BackgroundTaskExecutor
import com.prateekj.snooper.networksnooper.adapter.HttpCallListAdapter
import com.prateekj.snooper.networksnooper.adapter.HttpCallListClickListener
import com.prateekj.snooper.networksnooper.database.SnooperRepo
import com.prateekj.snooper.networksnooper.model.HttpCallRecord
import com.prateekj.snooper.networksnooper.presenter.HttpClassSearchPresenter
import com.prateekj.snooper.networksnooper.views.HttpCallSearchView

import java.util.ArrayList

import android.view.View.GONE
import android.view.View.VISIBLE
import com.prateekj.snooper.networksnooper.activity.HttpCallActivity.Companion.HTTP_CALL_ID
import com.prateekj.snooper.databinding.ActivityHttpCallSearchBinding

class HttpCallSearchActivity : SnooperBaseActivity(), HttpCallSearchView, HttpCallListClickListener,
  SearchView.OnQueryTextListener {

  private lateinit var binding: ActivityHttpCallSearchBinding
  private var httpCallListAdapter: HttpCallListAdapter? = null
  private var httpClassSearchPresenter: HttpClassSearchPresenter? = null

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding = ActivityHttpCallSearchBinding.inflate(layoutInflater)
    setContentView(binding.root)
    setSupportActionBar(binding.toolbar)
    supportActionBar!!.setDisplayHomeAsUpEnabled(true)
    binding.searchView.setOnQueryTextListener(this)
    binding.list.layoutManager = LinearLayoutManager(this)
    val itemDecoration =
      DividerItemDecoration(this, DividerItemDecoration.VERTICAL, R.drawable.grey_divider)
    binding.list.addItemDecoration(itemDecoration)
    binding.list.itemAnimator = DefaultItemAnimator()
    httpCallListAdapter = HttpCallListAdapter(ArrayList(), this)
    binding.list.adapter = httpCallListAdapter
    httpClassSearchPresenter =
      HttpClassSearchPresenter(SnooperRepo(this), this, BackgroundTaskExecutor(this))

  }

  override fun showResults(httpCallRecords: List<HttpCallRecord>) {
    httpCallListAdapter!!.refreshData(httpCallRecords.toMutableList())
    httpCallListAdapter!!.notifyDataSetChanged()
    binding.list.visibility = VISIBLE
  }

  override fun showNoResultsFoundMessage(keyword: String) {
    binding.noResultsFound.text = getString(R.string.no_results_found, keyword)
    binding.noResultsFoundContainer.visibility = VISIBLE
  }

  override fun hideSearchResultsView() {
    binding.list.visibility = GONE
    binding.noResultsFoundContainer.visibility = GONE
  }

  override fun showLoader() {
    binding.embeddedLoader.root.visibility = VISIBLE
  }

  override fun hideLoader() {
    binding.embeddedLoader.root.visibility = GONE
  }

  override fun onClick(httpCall: HttpCallRecord) {
    val intent = Intent(this, HttpCallActivity::class.java)
    intent.putExtra(HTTP_CALL_ID, httpCall.id)
    startActivity(intent)
    overridePendingTransition(R.anim.in_from_right, R.anim.out_to_left)
    finish()
  }

  override fun onQueryTextSubmit(query: String): Boolean {
    return false
  }

  override fun onQueryTextChange(text: String): Boolean {
    httpClassSearchPresenter!!.searchCalls(text)
    return true
  }
}
