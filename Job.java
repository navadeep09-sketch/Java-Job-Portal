
public class Job {
    private int id;
    private String role;
    private int salary;
    private String skill;
    private String Company;
    private int year;
    public Job(int id,String role,int salary,String skill,String Company,int year){
    this.id=id;
    this.role=role;
    this.salary=salary;
    this.skill=skill;
    this.Company=Company;
    this.year=year;
    }
    public void viewjob(){
        System.out.println("job id is "+this.id);
        System.out.println("job role is "+this.role);
        System.out.println("job salary is "+this.salary);
        System.out.println("skill required is "+this.skill);
        System.out.println("company name is "+this.Company);
        System.out.println("year is  "+this.year);
        System.out.println("-----------------------------------------");
    }
    public int getYear(){
        return year;
    }
}
