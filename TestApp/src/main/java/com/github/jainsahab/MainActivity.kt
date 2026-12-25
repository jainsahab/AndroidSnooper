package com.github.jainsahab

import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.appbar.AppBarLayout
import com.prateekj.snooper.AndroidSnooper
import com.prateekj.snooper.okhttp.SnooperInterceptor
import com.github.jainsahab.databinding.ActivityMainBinding
import okhttp3.Call
import okhttp3.Callback
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.json.JSONObject
import java.io.IOException
import java.util.Date


class MainActivity : AppCompatActivity() {

  private lateinit var binding: ActivityMainBinding

  private val requestBody: JSONObject
    get() {
      val postdata = JSONObject()
      postdata.put("title", "test" + Date().time)
      postdata.put("body", "Sample post body from Snooper TestApp")
      postdata.put("userId", 1)
      return postdata
    }

  private val okHttpClient: OkHttpClient
    get() {
      val builder = OkHttpClient.Builder()
      builder.networkInterceptors().add(SnooperInterceptor())
      builder.networkInterceptors().add(object : Interceptor {
        @Throws(IOException::class)
        override fun intercept(chain: Interceptor.Chain): Response {
          val response = chain.proceed(chain.request())
          return response.newBuilder()
            .removeHeader("Content-type")
            .addHeader("Content-type", "application/json; charset=utf-8")
            .body(
              response.body!!.string()
                .toResponseBody(response.body!!.contentType())
            )
            .build()
        }
      })
      return builder.build()
    }

  override fun onCreate(savedInstanceState: Bundle?) {
    AndroidSnooper.init(application)
    super.onCreate(savedInstanceState)
    binding = ActivityMainBinding.inflate(layoutInflater)
    setContentView(binding.root)
    setSupportActionBar(binding.toolbar)
    val controller = WindowInsetsControllerCompat(window, window.decorView)
    controller.isAppearanceLightStatusBars = false
    controller.isAppearanceLightNavigationBars = true
    val contentView = findViewById<View>(android.R.id.content)
    val appBar = binding.toolbar.parent as AppBarLayout
    appBar.setBackgroundColor(ContextCompat.getColor(this, R.color.colorPrimary))
    val initialAppBarPaddingTop = appBar.paddingTop
    ViewCompat.setOnApplyWindowInsetsListener(contentView) { view, windowInsets ->
      val insets = windowInsets.getInsets(
        WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
      )
      appBar.setPadding(
        appBar.paddingLeft,
        initialAppBarPaddingTop + insets.top,
        appBar.paddingRight,
        appBar.paddingBottom
      )
      view.setPadding(insets.left, 0, insets.right, insets.bottom)
      WindowInsetsCompat.CONSUMED
    }
    ViewCompat.requestApplyInsets(contentView)
  }

  override fun onCreateOptionsMenu(menu: Menu): Boolean {
    menuInflater.inflate(R.menu.menu_main, menu)
    return true
  }

  override fun onOptionsItemSelected(item: MenuItem): Boolean {
    val id = item.itemId

    return if (id == R.id.action_settings) {
      true
    } else super.onOptionsItemSelected(item)

  }

  fun fetchPosts(view: View) {
    val request = Request.Builder()
      .addHeader("Accept-Encoding", "identity")
      .addHeader("Content-type", "application/json; charset=utf-8")
      .url("https://jsonplaceholder.typicode.com/posts?_limit=12")
      .build()
    executeRequest(request)
  }

  fun fetchPostsFail(view: View) {
    val request = Request.Builder()
      .addHeader("Accept-Encoding", "identity")
      .addHeader("Content-type", "application/json; charset=utf-8")
      .url("https://jsonplaceholder.typicode.com/posts/999999")
      .build()
    executeRequest(request)
  }

  fun createPost(view: View) {
    val request = Request.Builder()
      .addHeader("Accept-Encoding", "identity")
      .addHeader("Content-type", "application/json; charset=utf-8")
      .url("https://jsonplaceholder.typicode.com/posts")
      .post(requestBody.toString().toRequestBody("application/json".toMediaTypeOrNull()))
      .build()
    executeRequest(request)
  }

  private fun executeRequest(request: Request) {
    okHttpClient.newCall(request).enqueue(object : Callback {
      override fun onFailure(call: Call, e: IOException) {
        Log.e("MAIN", "failure $e", e)
      }

      @Throws(IOException::class)
      override fun onResponse(call: Call, response: Response) {
        if (response.isSuccessful) {
          val text = response.body!!.string()
          runOnUiThread {
            binding.contentMain.result.text = text
          }
        }
      }
    })
  }
}
