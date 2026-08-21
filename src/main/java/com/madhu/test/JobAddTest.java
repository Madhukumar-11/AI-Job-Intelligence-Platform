package com.madhu.test;

import com.madhu.servlet.JobDAO;
import com.madhu.model.Job;

public class JobAddTest
{
    public static void main(String[] args)
    {
        JobDAO jobDAO = new JobDAO();

        Job jobs = new Job("Python Developer","Surya Technologies","Hyedrabad",
                "Python,DJango,FAST API,My SQL",
                "Develop Python full Stack Applications and maintain secure and fast ebvironment",
                "0-8years","6-18 LPA","https://example.com/apply");

        boolean result = jobDAO.addJob(jobs);

        if(result == true)
        {
            System.out.println("Job added successfully");
        }
        else
        {
            System.out.println("Job add failed");
        }
    }
}