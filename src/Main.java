//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tester tester1 = new Tester("1","Jake","Park",81,true);
        Tester tester2 = new Tester("2","Meg","Thomas",7,false);
        System.out.println(tester1.runTestingReport());
        System.out.println(tester2.introduceYourself());
    }
}