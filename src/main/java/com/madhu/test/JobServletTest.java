package com.madhu.test;

import com.madhu.model.Job;
import com.madhu.servlet.JobDAO;

import java.util.List;

public class JobServletTest {
    static void main() {
        JobDAO jobDAO = new JobDAO();
        List<Job> jobs = jobDAO.searchJobs("Java");

        for(Job job : jobs){
            System.out.println(job.getId() +"|"+ job.getTitle()+"|"+job.getCompany()+"|"+
                    job.getLocation()+"|"+job.getSkills()+"|"+job.getDescription()+"|"+
                    job.getSalary()+"|"+job.getExperience()+"|"+job.getApply_url());
        }
    }
}
