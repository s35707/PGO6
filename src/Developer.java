public class Developer extends Employee{
    String mainLanguage;
    int repositoryCount;
    public Developer (String id, String firstn, String lastn, String lang, int rep){
        super(id,firstn,lastn);
        mainLanguage = lang;
        repositoryCount = rep;
    }

    public String getMainLanguage(){
        return this.mainLanguage;
    }

    @Override
    public double calculateMonthlyCost() {
        return super.calculateMonthlyCost() * 1.2;
    }

    @Override
    public String introduceYourself() {
        return super.introduceYourself()+" Position: Developer";
    }
}
