package com.madhu.servlet;

import com.madhu.Service.JobService;
import com.madhu.model.Job;
import com.madhu.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import static java.lang.System.out;

@WebServlet("/jobs")
public class JobServlet extends HelloServlet{
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String idParam = request.getParameter("id");

        // 2. Handle edit request BEFORE HTML
        if ("edit".equals(action) && idParam != null) {

            int id = Integer.parseInt(idParam);

            JobService jobService = new JobService();

            Job job = jobService.getJob(id);
            PrintWriter out = response.getWriter();

            if (job != null) {
                out.println("<html>");
                out.println("<head><title>Edit Job</title></head>");
                out.println("<body>");
                out.println("<h1>Edit Job</h1>");
                out.println("<form method='post' action='" +
                        request.getContextPath() + "/jobs'>");
                out.println("<input type='hidden' name='action' value='update'>");
                out.println("<input type='hidden' name='id' value='" +
                        job.getId() + "'>");
                out.println("<label>Title:</label>");
                out.println("<input type='text' name='title' value='" +
                        job.getTitle() + "'><br><br>");
                out.println("<label>Company:</label>");
                out.println("<input type='text' name='company' value='" +
                        job.getCompany() + "'><br><br>");
                out.println("<label>Location:</label>");
                out.println("<input type='text' name='location' value='" +
                        job.getLocation() + "'><br><br>");
                out.println("<label>Skills:</label>");
                out.println("<input type='text' name='skills' value='" +
                        job.getSkills() + "'><br><br>");
                out.println("<label>Description:</label>");
                out.println("<textarea name='description'>" +
                        job.getDescription() +
                        "</textarea><br><br>");
                out.println("<label>Experience:</label>");
                out.println("<input type='text' name='experience' value='" +
                        job.getExperience() + "'><br><br>");
                out.println("<label>Salary:</label>");
                out.println("<input type='text' name='salary' value='" +
                        job.getSalary() + "'><br><br>");
                out.println("<label>Apply URL:</label>");
                out.println("<input type='text' name='applyUrl' value='" +
                        job.getApply_url() + "'><br><br>");
                out.println("<button type='submit'>Update Job</button>");
                out.println("</form>");
                out.println("</body>");
                out.println("</html>");
            } else {
                out.println("<h2>Job not found</h2>");
            }

            return;
        }
        String search = request.getParameter("search");
        out.println("Search keyword: " + search);
        JobService jobService = new JobService();
        if(search != null && !search.trim().isEmpty()){
            List<Job> jobs = jobService.searchJobs(search);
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
            jobs = jobService.getAllJobs();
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
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);
        if(session==null){
            out.println("Access Denied. Please login");
            return;
        }
        User user = (User) session.getAttribute("user");
        if(user==null){
            out.println("Access Denied. Please login");
            return;
        }
        if(!"ADMIN".equals(user.getRole())){
            out.println("Access Denied. Please login");
            return;
        }
        String action = request.getParameter("action");
//        out.println("Action received: " + action);
        if("add".equals(action)) {
            String title = request.getParameter("title");
            String company = request.getParameter("company");
            String location = request.getParameter("location");
            String skills = request.getParameter("skills");
            String description = request.getParameter("description");
            String experience = request.getParameter("experience");
            String salary = request.getParameter("salary");
            String apply_url = request.getParameter("applyUrl");

            Job job = new Job(title, company, location, skills, description, experience, salary, apply_url);
            JobService jobsService = new JobService();

            boolean result = jobsService.addJob(job);
//            PrintWriter out = response.getWriter();
            if (result) {
                out.println("Job added successfully");
            } else {
                out.println("Failed to add job");
            }
            return;
        }
        if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String company = request.getParameter("company");
            String location = request.getParameter("location");
            String skills = request.getParameter("skills");
            String description = request.getParameter("description");
            String experience = request.getParameter("experience");
            String salary = request.getParameter("salary");
            String applyUrl = request.getParameter("applyUrl");
            Job job = new Job(
                    id,
                    title,
                    company,
                    location,
                    description,
                    skills,
                    experience,
                    salary,
                    applyUrl
            );
            JobService jobService = new JobService();
            boolean result = false;
            try{
                result = jobService.updateJob(job);
            }catch(Exception e){
                e.printStackTrace();
            }
//            PrintWriter out = response.getWriter();
            if (result) {
                out.println("Job updated successfully!");
            } else {
                out.println("Failed to update job.");
            }
            return;
        }
        if ("delete".equals(action)) {
            String idParam = request.getParameter("id");
            if (idParam == null || idParam.isBlank()) {
                response.getWriter().println("Job ID is missing.");
                return;
            }
            int id = Integer.parseInt(idParam);
            JobService jobService = new JobService();
            boolean result = false;
            try{
                result = jobService.deleteJob(id);
            }catch (Exception e){
                e.printStackTrace();
            }
//            PrintWriter out = response.getWriter();
            if (result) {
                out.println("Job deleted successfully!");
            } else {
                out.println("Job not found or could not be deleted.");
            }
            return;
        }
        }
    }
