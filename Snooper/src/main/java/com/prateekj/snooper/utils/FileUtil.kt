package com.prateekj.snooper.utils

import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStreamWriter

class FileUtil(private val logDir: File) {

  fun createLogFile(content: StringBuilder, fileName: String): String {
    var filePath = ""
    try {
      if (!logDir.exists()) {
        logDir.mkdirs()
      }
      val file = File(logDir, fileName)
      if (file.exists()) {
        file.delete()
      }
      file.createNewFile()

      FileOutputStream(file).use { fos ->
        OutputStreamWriter(fos).use { osw ->
          osw.append(content.toString())
        }
      }
      filePath = file.absolutePath
    } catch (e: IOException) {
      Logger.e(TAG, "IO Exception occurred while creating log file", e)
    }
    return filePath
  }

  companion object {
    private val TAG = FileUtil::class.java.simpleName
  }
}
