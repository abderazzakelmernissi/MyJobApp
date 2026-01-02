package com.devoam2026.myjobapp

import android.app.job.JobParameters
import android.app.job.JobService
import android.util.Log
import android.widget.Toast
import java.lang.Exception

class MyJobService : JobService() {

    private val TAG = "MyJobService"
    override fun onStartJob(params: JobParameters?): Boolean {
        Log.d(TAG,"Job Demarre")

        Toast.makeText(this,"Job execute", Toast.LENGTH_LONG).show()

        Thread{

            Thread.sleep(3000)
            Log.d(TAG,"Job Termine")

            jobFinished(params,false)

        }.start()
        return true
    }

    override fun onStopJob(params: JobParameters?): Boolean {
        Log.d(TAG , "Job arrete")
        return true
    }
}