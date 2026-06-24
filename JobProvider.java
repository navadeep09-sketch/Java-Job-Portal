import java.util.*;

public class JobProvider {
    public void addJob(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter job id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job role");
        String role=sc.nextLine();
        System.out.println("enter the salary in LPA");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job skill");
        String skill=sc.nextLine();
        System.out.println("enter Company");
        String Company=sc.nextLine();
        System.out.println("enter the year");
        int year=sc.nextInt();
        jobs.add(new Job(id,role,salary,skill,Company,year));
        System.out.println("job added successfully");
        System.out.println("--------------------------------1");
    }
    public void viewjobs(ArrayList<Job>jobs){
       
        for(Job j:jobs){
           j.viewjob();
        }
        if(jobs.isEmpty()){
            System.out.println("no jobs");
            System.out.println("----------------------------------------------");
        }
    }
    public void viewApplications(ArrayList<ApplicantDetails> applications) {
    if (applications.isEmpty()) {
        System.out.println("No Applications Found");
        System.out.println("---------------------------------------------------");
        return;
    }
    for (ApplicantDetails a : applications) {
        a.viewApplications();
        System.out.println("----------------------------------------------------------");
    }
}
}
