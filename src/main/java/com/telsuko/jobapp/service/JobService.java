package com.telsuko.jobapp.service;

import com.telsuko.jobapp.model.JobPost;
import com.telsuko.jobapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    public JobRepo repo;

    //method to add a project
    public void addJob(JobPost jobpost){
        repo.addJob(jobpost);
    }

    //method to return all jobposts
    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();
    }

    public void deleteJob(int postId) {
        repo.deleteJob(postId);
    }
}
