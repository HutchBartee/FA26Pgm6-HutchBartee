import java.util.*;
public class Internship extends Job{
    private String isCredit;

    public Internship(String field, String timeStart, String timeEnd, String location, String position, double pay, String isCredit){
        super(field, timeStart, timeEnd, location, position, pay);
        this.isCredit = isCredit;
    }

    public String getIsCredit(){return isCredit;}

    public void setIsCredit(){this.isCredit = isCredit;}

    @Override
    public String toString(){
        return String.format("%-15s%-15s%.2f    %-5s  %-9s  %-5s", field, position, pay, timeStart, timeEnd, isCredit);
    }
}