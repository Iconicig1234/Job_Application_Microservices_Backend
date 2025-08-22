package com.project.jobApplication.job;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.jobApplication.company.Company;
import jakarta.persistence.*;

@Entity
//@Table(name = "Job_Table") //if you want table name of your choice
public class Job {
    @Id
    //earlier we need to manage id by our own but jpa makes it easy
    @GeneratedValue(strategy = GenerationType.IDENTITY) //this will handle unique id automatically
    private Long id;
    private String title;
    private String description;
    private String minSalary;
    private String maxSalary;
    private String location;
    @ManyToOne //many jobs are related to one company
    private Company company;

    public Job() {
        //whenever using jpa we need to have a default constructor
        //because entities are the objects that represents the persistent data in the database
        //this is req of jpa entity because jpa need to create instances of the entity class during
        //data retrieval from db and jpa uses reflections to create those instances
        //then it populates the properties to retrieved data from the db
        //and instantiation is not possible without this constructor
    }

    public Job(Long id, String title, String description, String minSalary, String maxSalary, String location) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.location = location;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(String minSalary) {
        this.minSalary = minSalary;
    }

    public String getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(String maxSalary) {
        this.maxSalary = maxSalary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
