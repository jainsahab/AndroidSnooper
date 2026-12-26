package com.prateekj.snooper.infra

import com.prateekj.snooper.infra.SnooperFlowEventBus.EndSnooperFlowListener
import org.junit.Assert.assertEquals
import org.junit.Test

class SnooperFlowEventBusTest {

  @Test
  fun shouldNotifyRegisteredListenersOnEndSnooperFlow() {
    var notifiedCount = 0
    val listener = EndSnooperFlowListener { notifiedCount++ }

    SnooperFlowEventBus.register(listener)
    try {
      SnooperFlowEventBus.notifyEndSnooperFlow()
      assertEquals(1, notifiedCount)
    } finally {
      SnooperFlowEventBus.unregister(listener)
    }
  }

  @Test
  fun shouldNotNotifyUnregisteredListener() {
    var notifiedCount = 0
    val listener = EndSnooperFlowListener { notifiedCount++ }

    SnooperFlowEventBus.register(listener)
    SnooperFlowEventBus.unregister(listener)
    SnooperFlowEventBus.notifyEndSnooperFlow()

    assertEquals(0, notifiedCount)
  }

  @Test
  fun shouldAllowUnregisteringListenerDuringNotification() {
    var notifiedCount = 0
    lateinit var listener: EndSnooperFlowListener
    listener = EndSnooperFlowListener {
      notifiedCount++
      SnooperFlowEventBus.unregister(listener)
    }

    SnooperFlowEventBus.register(listener)
    SnooperFlowEventBus.notifyEndSnooperFlow()
    SnooperFlowEventBus.notifyEndSnooperFlow()

    assertEquals(1, notifiedCount)
  }
}
