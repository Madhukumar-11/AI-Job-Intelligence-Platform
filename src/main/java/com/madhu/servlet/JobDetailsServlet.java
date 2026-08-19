package com.madhu.servlet;

import com.madhu.model.Job;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/job")
public class JobDetailsServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");

        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("Query String: " + request.getQueryString());
        System.out.println("Received ID: " + id);

        if (id == null || id.isEmpty()) {
            response.getWriter().println("Job ID is missing.");
            return;
        }

        int jobId = Integer.parseInt(id);

        JobDAO jobDAO = new JobDAO();
        Job job = jobDAO.getJobById(jobId);

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Job Details</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background: #f5f7fa; padding: 40px; }");
        out.println(".job-details { background: white; padding: 30px; max-width: 700px; margin: auto; border-radius: 10px; }");
        out.println("h1 { color: #1f2937; }");
        out.println(".company { color: #2563eb; font-size: 20px; }");
        out.println(".location { color: #555; }");
        out.println(".back-button { padding: 10px 20px; background: #2563eb; color: white; text-decoration: none; border-radius: 5px; }");
        out.println(".apply-button { display: inline-block; padding: 12px 24px; background: #16a34a; color: white; text-decoration: none; border-radius: 6px; font-size: 16px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='job-details'>");
        out.println("<h1>" + job.getTitle() + "</h1>");
        out.println("<hr>");
        out.println("<h3>Job ID</h3>" +
                    "<p>" + job.getId() + "</p>");
        out.println("<br>");
        out.println("<p class='company'>" + job.getCompany() + "</p>");
        out.println("<p class='location'> " + job.getLocation() + "</p>");
        out.println("<hr>");
        out.println("<h2>Job Description</h2>");
        out.println("<p>" + job.getDescription()+"</p>");
        out.println("<h2>required Skills</h2>");
        out.println("<p>" + job.getSkills()+"</p>");
        out.println("<h2>Experience<h2>");
        out.println("<p>" + job.getExperience()+"</p>");
        out.println("<h2>Job Salary</h2>");
        out.println("<p>" + job.getSalary()+"</p>");
        out.println("br");
        out.println("<a href='" + job.getApply_url()+"' target =_blank' class = 'apply-button'>Apply Now</a>");
        out.println("<br>");
        out.println("<a class='back-button' href='" + request.getContextPath() + "/jobs'>Back to Jobs</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

}
