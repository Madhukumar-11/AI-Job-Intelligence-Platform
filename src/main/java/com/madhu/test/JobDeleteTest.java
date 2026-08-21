package com.madhu.test;

import com.madhu.model.Job;
import com.madhu.servlet.JobDAO;

import java.sql.SQLException;

public class JobDeleteTest
{
	public static void main(String[] args) throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException
	{
        JobDAO jobDAO = new JobDAO();
        boolean result = jobDAO.deleteJob(3);

        if(result==true)
        {
            System.out.println("Job is deleted");
        }else {
            System.out.println("Job not deleted");
        }


    }
}
