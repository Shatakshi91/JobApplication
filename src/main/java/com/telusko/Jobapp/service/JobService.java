package com.telusko.Jobapp.service;

import com.telusko.Jobapp.model.JobPost;
import com.telusko.Jobapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class JobService {
    @Autowired
    private JobRepo repo;
    public void addJob(JobPost jobPost)
    {
    repo.addJob(jobPost);
    }
    public List<JobPost> getAllJobs()

    {
     return repo.getAllJobs();
    }

}
//controller -> service -> repo
