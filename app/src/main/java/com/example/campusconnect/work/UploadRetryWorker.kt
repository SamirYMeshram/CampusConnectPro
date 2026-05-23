package com.example.campusconnect.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class UploadRetryWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        delay(150)
        // In Firebase mode, read UploadQueueEntity rows and retry failed Storage uploads here.
        return Result.success()
    }
}
