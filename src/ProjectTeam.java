import java.util.ArrayList;

public class ProjectTeam {
    String projectName;
    int maxSize;
    private ArrayList<Employee> employees;

    public ProjectTeam(String name, int capacity){
        projectName = name;
        maxSize = capacity;
        employees = new ArrayList<Employee>(maxSize);
    }

    public void addEmployee(Employee employee){
        this.employees.add(employee);
    }

    public void printTeamMembers(){
        int x = 0;
        while(x < this.employees.size()){
            System.out.println(this.employees.get(x).introduceYourself());
            x++;
        }
    }

    public void printDevelopers(){
        int x = 0;
        while(x<this.employees.size()){
            if(this.employees.get(x) instanceof Developer)
                System.out.println(this.employees.get(x).introduceYourself());
            x++;
        }
    }
    public void printAutomationTesters(){
        int x = 0;
        while(x<this.employees.size()){
            if(this.employees.get(x) instanceof Tester)
                if(((Tester) this.employees.get(x)).isAutomationTester())
                    System.out.println(this.employees.get(x).introduceYourself());
            x++;
        }
    }

    public double calculateTotalCost(){
        double result = 0;
        int x = 0;
        while(x<this.employees.size()){
            result += this.employees.get(x).calculateMonthlyCost();
            x++;
        }
        return result;
    }


    public Employee findById(String employeeId){
        int x = 0;
        while(x<this.employees.size()){
            if(this.employees.get(x).employeeId == employeeId){
                return this.employees.get(x);
            }
            x++;
        }
        return null;
    }


}
