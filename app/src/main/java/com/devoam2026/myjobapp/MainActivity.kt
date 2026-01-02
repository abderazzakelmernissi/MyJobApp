package com.devoam2026.myjobapp

import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvStatus: TextView
    private val JOB_ID = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        tvStatus = findViewById(R.id.tvStatus)
        val btnStart: Button = findViewById(R.id.btnStart)
        val btnStop: Button = findViewById(R.id.btnStop)

        btnStart.setOnClickListener {
            demmarerJob()
        }

        btnStop.setOnClickListener {
            arreterJob()

        }
    }
    private fun demmarerJob(){

        val jobScheduler = getSystemService(Context.JOB_SCHEDULER_SERVICE) as JobScheduler
        val componentName = ComponentName(this,MyJobService::class.java)

        val jobInfo = JobInfo.Builder(JOB_ID,componentName)
            .setPeriodic(15 * 60 * 1000L)
            .setRequiredNetworkType(JobInfo.NETWORK_TYPE_NONE)
            .setPersisted(false)
            .build()

        val result = jobScheduler.schedule(jobInfo)

        if(result == JobScheduler.RESULT_SUCCESS){
            Toast.makeText(this, "Job Planifie avec succes", Toast.LENGTH_LONG).show()
        }
        else{
            Toast.makeText(this, "Erreur de planification", Toast.LENGTH_LONG).show()
        }

    }

    private fun arreterJob(){
        val jobScheduler = getSystemService(JOB_SCHEDULER_SERVICE) as JobScheduler
        jobScheduler.cancel(JOB_ID)
        Toast.makeText(this, "Job arrete", Toast.LENGTH_LONG).show()
        updateJob()
    }

    private fun updateJob(){
        val jobScheduler = getSystemService(JOB_SCHEDULER_SERVICE) as JobScheduler
        val jobActif = jobScheduler.allPendingJobs.any{it.id == JOB_ID}

        if(jobActif){
            tvStatus.text = "Etat = Job Actif"
        }else{
            tvStatus.text = "Etat = Aucun Job Actif"
        }

    }

}