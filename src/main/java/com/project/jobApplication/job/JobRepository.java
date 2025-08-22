package com.project.jobApplication.job;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    //this interface will be implemented by jpa data repository
    //here we need to declare the method that is not present in jpa and its custom
    //and jpa will implement it in the run time
}
