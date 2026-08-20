package com.telsuko.jobapp;

import com.telsuko.jobapp.model.JobPost;
import com.telsuko.jobapp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping({"/","/home"})
    public String home(){
        return "home";
    }

    @GetMapping("/addjob")
    public String addjob()
    {
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobpost)
    {
        service.addJob(jobpost);
        return "success";
    }

    @GetMapping("viewalljob")
    public String viewJobs(Model m) {
        List<JobPost> jobs = service.getAllJobs();
        m.addAttribute("jobPosts", jobs);

        return "viewalljob";
    }

    @PostMapping("deleteJob")
    public String deleteJob(@RequestParam("postId") int postId) {
        service.deleteJob(postId);
        return "redirect:/viewalljob";
    }
}
