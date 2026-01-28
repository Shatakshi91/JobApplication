package com.telusko.Jobapp.repo;

import com.telusko.Jobapp.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Repository
public class JobRepo {

    public List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(
                    1,
                    "Java Developer",
                    "Must have good experience in Core Java and Spring Boot",
                    "Backend Developer",
                    2,
                    Arrays.asList("Java", "Spring Boot", "MySQL")
            ),

            new JobPost(
                    2,
                    "Frontend Developer",
                    "Should know React and UI Design principles",
                    "UI Developer",
                    1,
                    Arrays.asList("HTML", "CSS", "JavaScript", "React")
            ),

            new JobPost(
                    3,
                    "Data Analyst",
                    "Must be skilled in data visualization and SQL",
                    "Analytics Engineer",
                    3,
                    Arrays.asList("Python", "SQL", "Power BI", "Excel")
            ),

            new JobPost(
                    4,
                    "DevOps Engineer",
                    "Experience with cloud deployment and CI/CD pipelines",
                    "Cloud Engineer",
                    2,
                    Arrays.asList("AWS", "Docker", "Kubernetes", "Jenkins")
            ),

            new JobPost(
                    5,
                    "Android Developer",
                    "Should know Kotlin and Android Studio",
                    "Mobile App Developer",
                    1,
                    Arrays.asList("Kotlin", "Firebase", "Android SDK")
            )
    ));

    public List<JobPost> getAllJobs()
    {
        return jobs;
    }

    public void addJob(JobPost jobPost)
    {
    jobs.add(jobPost);
    System.out.println(jobs);
    }
}
