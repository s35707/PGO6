public class Employee{
    String employeeId;
    String firstName;
    String lastName;
    double baseSalary = 1000;

    public Employee(String id, String firstn, String lastn){
        employeeId = id;
        firstName = firstn;
        lastName = lastn;

    }


    public final String getEmployeeId(Employee employee){
        return employee.employeeId;
    }
    public double calculateMonthlyCost(){
        return this.baseSalary;
    }
    public String introduceYourself(){
        return this.firstName+" "+this.lastName+" Id: "+this.employeeId;
    }

    @Override
    public String toString() {
        return this.firstName + " " + this.lastName;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Employee) {
            return getEmployeeId(this) == getEmployeeId((Employee) obj);
        }
        else{
            return false;
        }
    }
}