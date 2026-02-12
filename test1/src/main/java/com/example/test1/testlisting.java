package com.example.test1;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class testlisting {
    @Id
    private int jobid;
    private String jobname;
    private String salary;
    private String jobposted;

    public testlisting(int jobid, String jobname, int salary, String jobposted) {
        this.jobid = jobid;
        this.jobname = jobname;
        this.salary = String.valueOf(salary);
        this.jobposted = jobposted;
    }

    public int getJobid() {
        return jobid;
    }

    public void setJobid(int jobid) {
        this.jobid = jobid;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getJobposted() {
        return jobposted;
    }

    public void setJobposted(String jobposted) {
        this.jobposted = jobposted;
    }

    @Override
    public String toString() {
        return "testlisting{" +
                "jobid=" + jobid +
                ", jobname='" + jobname + '\'' +
                ", salary='" + salary + '\'' +
                ", jobposted='" + jobposted + '\'' +
                '}';
    }
    public testlisting(){

    }
}
