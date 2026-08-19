package com.madhu.test;
import com.madhu.model.Job;
import com.madhu.servlet.JobDAO;

import java.util.List;

public class JobDAOTest {

    public static void main(String[] args) throws Exception {

        JobDAO jobDAO = new JobDAO();

        List<Job> jobs = jobDAO.getAllJobs();

        for (Job job : jobs) {
            System.out.println( job.getId() + " | "
                    + job.getTitle() + " | "
                    + job.getCompany() + " | "
                    + job.getLocation());
        }
    }
}
