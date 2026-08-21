package com.madhu.test;

import com.madhu.model.Job;
import com.madhu.servlet.JobDAO;

import java.sql.SQLException;

public class JobUpdateTest {
    public static void main(String[] args) throws SQLException {
        JobDAO jobDAO = new JobDAO();
        Job job = new Job(3,
                "Senior Java Backend Developer",
                "Tech Innovations",
                "Hyderabad",
                "Java, Spring Boot, MySQL, REST API",
                "Develop scalable backend applications using Java and Spring Boot.",
                "1-3 years",
                "7-10 LPA",
                "https://example.com/apply");

        boolean result = jobDAO.updateJob(job);

        if (result) {
            System.out.println("Job updated successfully");
        }else  {
            System.out.println("Job not updated");
        }
    }
}
