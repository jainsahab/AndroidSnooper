package com.prateekj.snooper.infra

import android.app.Activity
import java.util.concurrent.Executor
import java.util.concurrent.Executors

class BackgroundTaskExecutor(
  private val activity: Activity,
  private val executor: Executor = DEFAULT_EXECUTOR
) {

  fun <E> execute(backgroundTask: BackgroundTask<E>) {
    executor.execute {
      val result = backgroundTask.onExecute()
      sendResult(result, backgroundTask)
    }
  }

  fun <E> sendResult(result: E, backgroundTask: BackgroundTask<E>) {
    if (activity.isFinishing || activity.isDestroyed) {
      return
    }
    this.activity.runOnUiThread {
      if (!activity.isFinishing && !activity.isDestroyed) {
        backgroundTask.onResult(result)
      }
    }
  }

  companion object {
    private val DEFAULT_EXECUTOR: Executor = Executors.newSingleThreadExecutor { runnable ->
      Thread(runnable, "AndroidSnooper:BackgroundTask")
    }
  }
}
