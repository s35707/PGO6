//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("1","Jake","Park",1000);
        Employee employee2 = new Employee("2","Meg","Thomas",1000);
        System.out.println(employee1.equals(employee2));

    }
}