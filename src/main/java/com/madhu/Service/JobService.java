package com.madhu.Service;

import com.madhu.model.Job;
import com.madhu.servlet.JobDAO;

import java.sql.SQLException;
import java.util.List;

public class JobService {
    private JobDAO jobDAO;
    public JobService(){
        jobDAO = new JobDAO();
    }

    public List<Job> getAllJobs() throws Exception {
        return jobDAO.getAllJobs();
    }

    public Job getJob(int id){
        return jobDAO.getJobById(id);
    }

    public List<Job> searchJobs(String keyword){
        return searchJobs(keyword);
    }

    public boolean addJob(Job job){
        if(job == null){
            return false;
        }
        if(job.getTitle() == null || job.getTitle().isBlank()){
            return false;
        }
        if(job.getCompany() == null || job.getCompany().isBlank()){
            return false;
        }
        if(job.getLocation() == null || job.getLocation().isBlank()){
            return false;
        }
        if(job.getApply_url() == null || job.getApply_url().isEmpty()){
            return false;
        }
        return jobDAO.addJob(job);
    }
    public boolean updateJob(Job job) throws SQLException {
        if(job == null){
            return false;
        }
        if(job.getId() <= 0){
            return false;
        }
        return jobDAO.updateJob(job);
    }

    public boolean deleteJob(int id) throws SQLException {
        return jobDAO.deleteJob(id);
    }
}
