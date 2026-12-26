package com.prateekj.snooper.infra

import java.util.concurrent.CopyOnWriteArraySet

object SnooperFlowEventBus {

  fun interface EndSnooperFlowListener {
    fun onEndSnooperFlow()
  }

  private val listeners = CopyOnWriteArraySet<EndSnooperFlowListener>()

  fun register(listener: EndSnooperFlowListener) {
    listeners.add(listener)
  }

  fun unregister(listener: EndSnooperFlowListener) {
    listeners.remove(listener)
  }

  fun notifyEndSnooperFlow() {
    for (listener in listeners) {
      listener.onEndSnooperFlow()
    }
  }
}
