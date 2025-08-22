package com.project.jobApplication.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
//request mapping at class level
@RequestMapping("/jobs")
//it sets a baseurl path for all the methods that are handling request in particular class/controller class
//as we can see /jobs is the base url in every method
public class JobController {
    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    //endpoint that fetches all the jobs
    //GET/jobs: get all the jobs
    @GetMapping
    //@RequestMapping(value = "/jobs", method = RequestMethod.GET)
    public ResponseEntity<List<Job>> findAllJobs(){
        return ResponseEntity.ok(jobService.findAllJobs());
    }

    //POST/jobs: create a new job (request body should contain the job details)
    //-POST {baseurl}/jobs
    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job is successfully added!!", HttpStatus.OK);
        //another way - ResponseEntity.ok("Job is successfully added!!");
    }

//    GET/jobs/{id} : get a specific job by id
//   -GET {baseurl}/jobs/1
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job job = jobService.getJobById(id);
        if(job != null) return new ResponseEntity<>(job, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //when the job with the given id is not available then it should be 404 not found error
    //so we need ResponseEntity -> its a wrapper that represents the entire http response of the application,
    //it help to customise the responses
    //HttpStatus - its an enum object that have all the status codes. ex- 404-not found


     //DELETE/jobs/{id} : delete a specific job by its id
    //   -DELETE {baseurl}/jobs/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean isDeleted = jobService.deleteJobById(id);
        if(isDeleted) return ResponseEntity.ok("Job is deleted successfully");
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

//    PUT/jobs/{id}: update a specific job by id
//   -PUT {baseurl}/jobs/1
     @PutMapping("/{id}")
     //@RequestMapping(value = "/jobs/{id}", method = RequestMethod.PUT) - can use this instead of @PutMapping
     public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updatedJob){
        boolean isUpdated = jobService.updateJobById(id, updatedJob);
         if(isUpdated) return ResponseEntity.ok("Job is updated successfully");
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
}

/*
All the endpoints that we need to create
1. GET/jobs: get all the jobs
   -GET {baseurl}/jobs
2. GET/jobs/{id} : get a specific job by id
   -GET {baseurl}/jobs/1
3. POST/jobs: create a new job (request body should contain the job details)
   -POST {baseurl}/jobs
4. DELETE/jobs/{id} : delete a specific job by its id
   -DELETE {baseurl}/jobs/1
5. PUT/jobs/{id}: update a specific job by id
   -PUT {baseurl}/jobs/1
*/
