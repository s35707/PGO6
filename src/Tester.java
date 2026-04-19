public class Tester extends Employee{
    boolean automationTester;
    int scenarioCount;
    public Tester(String id, String firstn, String lastn, int scenarios, boolean automation){
        super(id,firstn,lastn);
        automationTester = automation;
        scenarioCount = scenarios;
    }


    public int getScenarioCount(){
        return this.scenarioCount;
    }
    public Boolean isAutomationTester(){
        return this.automationTester;
    }

    public String runTestingReport(){
        return "Automation tester: "+this.isAutomationTester()+" Scenario Count: "+this.scenarioCount;
    }


    @Override
    public double calculateMonthlyCost() {
        return super.calculateMonthlyCost() * 1.1;
    }

    @Override
    public String introduceYourself() {
        return super.introduceYourself()+" Position: Tester";
    }

}
