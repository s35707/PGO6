//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("1","Jake","Park");
        Employee employee2 = new Employee("2","Meg","Thomas");
        Developer developer1 = new Developer("3", "Feng", "Min", "java", 7);
        System.out.println(developer1.introduceYourself());
        System.out.println(developer1.getMainLanguage());
    }
}