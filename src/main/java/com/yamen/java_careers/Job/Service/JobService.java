package com.yamen.java_careers.Job.Service;

import com.yamen.java_careers.Job.Entity.Job;

import java.util.List;

public interface JobService {
    Job createJob(Job job , Long recruiterId);
    List<Job> getAllJobs();
}
