package com.example.batch.process;


import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;

import org.springframework.batch.core.launch.JobOperator;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BatchScheduler {

    private final JobOperator jobOperator;
    private final Job flightJob;
    public BatchScheduler(JobOperator jobOperator, Job flightJob) {

        this.jobOperator = jobOperator;
        this.flightJob = flightJob;
    }
    @Scheduled(cron ="0 * * * * *")
    public void runBatchJob() {
        try {
            JobParameters jobParameters= new JobParametersBuilder()
                    .addLong("run.id", System.currentTimeMillis())
                    .toJobParameters();
            System.out.println("Starting flight batch job");
            jobOperator.run(flightJob, jobParameters);
            System.out.println("Batch Job Completed");
        }catch(Exception e) {
            e.printStackTrace();
        }

    }

}