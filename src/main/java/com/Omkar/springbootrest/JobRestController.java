package com.Omkar.springbootrest;

import com.Omkar.springbootrest.model.JobPost;
import com.Omkar.springbootrest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // follows rest and returns json data / xml xml is older nowadays json only preferred.
@CrossOrigin(origins = "http://localhost:3000") // for security reasons must need to put..
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping( path = "jobPosts" , produces = {"application/json"}) // so we wanna get only one type of data format then this thing works..
   // @ResponseBody // this will treat and say heyy spring backend dont look for the view now we are returning the actual data not an view page or view resolver...
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJOb(@PathVariable("postId") int postId){
        return service.getJob(postId);
    }
@GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }

    @PostMapping(path = "jobPost" , consumes = {"application/xml"}) // this is content negotiation
    public JobPost addJob(@RequestBody JobPost jobPost){
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "Deleted";
    }

    @GetMapping("load")
    public String loadData(){
     service.load();
     return "success";
    }

}
