public class Employee{
    String employeeId;
    String firstName;
    String lastName;
    double baseSalary;

    public Employee(String id, String firstn, String lastn, double salary){
        employeeId = id;
        firstName = firstn;
        lastName = lastn;
        baseSalary = salary;

    }


    public final String getEmployeeId(Employee employee){
        return employee.employeeId;
    }
    public static double calculateMonthlyCost(Employee employee){
        return employee.baseSalary;
    }
    public static String introduceYourself(Employee employee){
        return employee.firstName +" "+ employee.lastName;
    }

    @Override
    public String toString() {
        return introduceYourself(this);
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