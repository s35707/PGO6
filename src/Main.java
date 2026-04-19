//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProjectTeam projectTeam1 = new ProjectTeam("Team 1",10);
        projectTeam1.addEmployee(new Tester("1","Jake","Park",81,true));
        projectTeam1.addEmployee(new Tester("2","Meg","Thomas",7,false));
        projectTeam1.addEmployee(new Developer("3","Feng","Min", "java", 7));
        projectTeam1.printTeamMembers();
        projectTeam1.printDevelopers();
        projectTeam1.printAutomationTesters();
        System.out.println(projectTeam1.calculateTotalCost());
        System.out.println(projectTeam1.findById("2").introduceYourself());
    }
}