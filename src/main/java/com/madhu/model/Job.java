package com.madhu.model;

public class Job {
        private int id;
        private String title;
        private String company;
        private String location;
        private String skills;
        private String description;
        private String experience;
        private String salary;
        private String applyUrl;

        public Job(int id,String title,String company,String location,String skills,String description,String experience, String salary, String applyUrl){
            this.id=id;
            this.title = title;
            this.company = company;
            this.location = location;
            this.skills = skills;
            this.description = description;
            this.experience = experience;
            this.salary = salary;
            this.applyUrl = applyUrl;
        }
        public Job(String title,String company,String location,String skills,String description,String experience, String salary, String applyUrl){
            this.title = title;
            this.company = company;
            this.location = location;
            this.skills = skills;
            this.description = description;
            this.experience = experience;
            this.salary = salary;
            this.applyUrl = applyUrl;
        }

    public String getExperience() {
        return experience;
    }

    public String getSalary() {
        return salary;
    }

    public String getApply_url() {
        return applyUrl;
    }

    public String getSkills() {
        return skills;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }
}

