package com.prateekj.snooper.networksnooper.activity

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.appbar.AppBarLayout
import com.prateekj.snooper.R
import com.prateekj.snooper.infra.AppPermissionChecker
import com.prateekj.snooper.infra.SnooperFlowEventBus
import com.prateekj.snooper.infra.SnooperFlowEventBus.EndSnooperFlowListener

abstract class SnooperBaseActivity : AppCompatActivity() {

  private val endSnooperFlowListener = EndSnooperFlowListener {
    ActivityCompat.finishAffinity(this)
  }
  protected lateinit var appPermissionChecker: AppPermissionChecker

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    appPermissionChecker = AppPermissionChecker(this)
  }

  override fun onPostCreate(savedInstanceState: Bundle?) {
    super.onPostCreate(savedInstanceState)
    applySystemBarInsets()
  }

  private fun applySystemBarInsets() {
    val controller = WindowInsetsControllerCompat(window, window.decorView)
    controller.isAppearanceLightStatusBars = false
    controller.isAppearanceLightNavigationBars = true

    val contentView = findViewById<View>(android.R.id.content) ?: return
    val toolbar = findViewById<View>(R.id.toolbar)
    val topBar = (toolbar?.parent as? AppBarLayout) ?: toolbar
    val initialTopBarPaddingTop = topBar?.paddingTop ?: 0
    if (topBar is AppBarLayout) {
      topBar.setBackgroundColor(ContextCompat.getColor(this, R.color.colorPrimary))
    }

    ViewCompat.setOnApplyWindowInsetsListener(contentView) { view, windowInsets ->
      val insets = windowInsets.getInsets(
        WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
      )
      if (topBar != null) {
        topBar.setPadding(
          topBar.paddingLeft,
          initialTopBarPaddingTop + insets.top,
          topBar.paddingRight,
          topBar.paddingBottom
        )
        view.setPadding(insets.left, 0, insets.right, insets.bottom)
      } else {
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
      }
      WindowInsetsCompat.CONSUMED
    }
    ViewCompat.requestApplyInsets(contentView)
  }

  override fun onResume() {
    super.onResume()
    SnooperFlowEventBus.register(endSnooperFlowListener)
  }

  override fun onPause() {
    super.onPause()
    SnooperFlowEventBus.unregister(endSnooperFlowListener)
  }

  override fun onOptionsItemSelected(item: MenuItem): Boolean {
    if (item.itemId == android.R.id.home) {
      onBackPressed()
      return true
    }
    return super.onOptionsItemSelected(item)
  }

  override fun onRequestPermissionsResult(
    requestCode: Int,
    permissions: Array<String>,
    grantResults: IntArray
  ) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    appPermissionChecker.handlePermissionResult(requestCode, permissions, grantResults)
  }
}
