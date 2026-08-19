package com.madhu.servlet;
import com.madhu.model.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import static java.lang.System.out;

@WebServlet("/jobs")
public class JobServlet extends HelloServlet{
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");
        out.println("Search keyword: " + search);
        JobDAO jobDAO = new JobDAO();
        if(search != null && !search.trim().isEmpty()){
            List<Job> jobs = jobDAO.searchJobs(search);
            PrintWriter out = response.getWriter();
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Search Results</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Search Results</h1>");
            out.println("<p>Search : " + search + "</p>");
            if(jobs.isEmpty()){
                out.println("<h3>No jobs found.</h3>");
            }else{
                for(Job job : jobs){
                    out.println("<div>");
                    out.println("<h2>Job Title: " + job.getTitle() + "</h2>");
                    out.println("<p>Company: " + job.getCompany() + "</p>");
                    out.println("<p>Salary: " + job.getSalary() + "</p>");
                    out.println("<p>Experience: " + job.getExperience() + "</p>");
                    out.println("<p>Skills: " + job.getSkills() + "</p>");

                    out.println("<a href='"+request.getContextPath()+
                            "/job?id="+ job.getId()+
                            "'>View Jobs</a>");
                    out.println("</div>");
                    out.println("<hr>");
                }
            }
            out.println("</body>");
            out.println("</html>");
        }
        List<Job> jobs = null;
        String contextPath = request.getContextPath();
        try {
            jobs = jobDAO.getAllJobs();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>Available Jobs</h1>");
        out.println("<form method='get' action='" + request.getRequestURI()+"'>");
        out.println("<input type = 'text' name='search'" +
                "placeholder='Search jobs,companies,skills....'>");
        out.println("<button type='submit'>Search</button>");
        out.println("</form>");
        for (Job job : jobs) {
                out.println("<div class='job-card'>");
                out.println("<h2>" + job.getTitle() + "</h2>");
                out.println("<p class='company'>" + job.getCompany() + "</p>");
                out.println("<p class='location'> " + job.getLocation() + "</p>");
                out.println("<a href='"+ contextPath+"/job?id="+job.getId()+"'>");
                out.println("<button class='view-button'>View Job</button>");
                out.println("</a>");
                out.println("</div>");
            }
        out.println("</html>");
        out.println("</body>");
        }
}
