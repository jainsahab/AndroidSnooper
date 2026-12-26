package com.prateekj.snooper.infra

import android.app.Activity
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test
import java.util.concurrent.Executor

class BackgroundTaskExecutorTest {

  private lateinit var activity: Activity
  private lateinit var task: BackgroundTask<String>
  private val directExecutor = Executor { runnable -> runnable.run() }

  @Before
  fun setUp() {
    activity = mockk(relaxed = true)
    task = mockk(relaxed = true)
    every { activity.isFinishing } returns false
    every { activity.isDestroyed } returns false
    every { activity.runOnUiThread(any()) } answers {
      firstArg<Runnable>().run()
    }
  }

  @Test
  fun shouldExecuteTaskAndDeliverResultOnUiThread() {
    every { task.onExecute() } returns "formatted-body"
    val executor = BackgroundTaskExecutor(activity, directExecutor)

    executor.execute(task)

    verify { task.onExecute() }
    verify { task.onResult("formatted-body") }
  }

  @Test
  fun shouldNotDeliverResultWhenActivityIsFinishing() {
    every { activity.isFinishing } returns true
    every { task.onExecute() } returns "formatted-body"
    val executor = BackgroundTaskExecutor(activity, directExecutor)

    executor.execute(task)

    verify { task.onExecute() }
    verify(exactly = 0) { task.onResult(any()) }
  }

  @Test
  fun shouldNotDeliverResultWhenActivityIsDestroyed() {
    every { activity.isDestroyed } returns true
    every { task.onExecute() } returns "formatted-body"
    val executor = BackgroundTaskExecutor(activity, directExecutor)

    executor.execute(task)

    verify { task.onExecute() }
    verify(exactly = 0) { task.onResult(any()) }
  }
}
