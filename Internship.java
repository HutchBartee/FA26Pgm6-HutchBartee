public class Internship extends Job{
    private String isCredit;

    // constructor
    public Internship(String field, String timeStart, String timeEnd, String location, String position, double pay, String isCredit){
        super(field, timeStart, timeEnd, location, position, pay);
        this.isCredit = isCredit;
    }

    // getter
    public String getIsCredit(){return isCredit;}

    // setter
    public void setIsCredit(String isCredit){this.isCredit = isCredit;}

    // overridded toString
    @Override
    public String toString(){
        return String.format("%-15s%-15s%.2f    %-5s  %-9s  %-5s", field, position, pay, timeStart, timeEnd, isCredit);
    }
}