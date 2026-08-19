package com.madhu.servlet;
import com.madhu.model.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {
    private Connection getConnection() throws SQLException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found", e);
        }
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/job_intelligence_platform",
                "root",
                "madhu");
    }

    public List<Job> getAllJobs() throws Exception {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT id,title,company,location,skills,description,experience,salary,apply_url FROM jobs";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String title = resultSet.getString("title");
                String company = resultSet.getString("company");
                String location = resultSet.getString("location");
                String skills = resultSet.getString("skills");
                String description = resultSet.getString("description");
                String experience = resultSet.getString("experience");
                String salary = resultSet.getString("salary");
                String apply_url = resultSet.getString("apply_url");

                Job job = new Job(id,title,company,location,skills,description,experience,salary,apply_url);
                jobs.add(job);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public Job getJobById(int id) {

        Job job = null;

        String sql = "SELECT id, title, company, location, skills, description, experience, salary, apply_url FROM jobs WHERE id = ?";

        try {
            Connection connection = getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            System.out.println("Searching for job ID: " + id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                System.out.println("Job found in database!");
                job = new Job(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("company"),
                        resultSet.getString("location"),
                        resultSet.getString("skills"),
                        resultSet.getString("description"),
                        resultSet.getString("experience"),
                        resultSet.getString("salary"),
                        resultSet.getString("apply_url")
                );

            } else {

                System.out.println("No job found for ID: " + id);
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return job;
    }
    public List<Job> searchJobs(String keyword){
        List<Job> jobs = new ArrayList<>();

        String sql = "SELECT id, title, company, location, skills, " +
                "description, experience, salary, apply_url " +
                "FROM jobs " +
                "WHERE title LIKE ? " +
                "OR company LIKE ? " +
                "OR location LIKE ? " +
                "OR skills LIKE ?";

        try{
            Connection connection = getConnection();
            System.out.println("Database: " + connection.getCatalog());
            PreparedStatement statement = connection.prepareStatement(sql);
            String searchPatterns = "%" + keyword + "%";

           statement.setString(1,searchPatterns);
           statement.setString(2,searchPatterns);
           statement.setString(3,searchPatterns);
           statement.setString(4,searchPatterns);

           ResultSet resultSet = statement.executeQuery();

           while(resultSet.next()){
               Job job = new Job(resultSet.getInt("id"),
                       resultSet.getString("title"),
                       resultSet.getString("company"),
                       resultSet.getString("location"),
                       resultSet.getString("description"),
                       resultSet.getString("skills"),
                       resultSet.getString("experience"),
                       resultSet.getString("salary"),
                       resultSet.getString("apply_url")
               );
               jobs.add(job);
           }
           resultSet.close();
           statement.close();
           connection.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return jobs;
    }

}
