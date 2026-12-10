import java.util.*;
public class Internship extends Job{

    public Internship(String field, String timeStart, String timeEnd, String location, String position, double pay){
        super(field, timeStart, timeEnd, location, position, pay);
    }

    @Override
    public String toString(){
        return String.format("%-15s%-15s%.2f    %5s%9s", field, position, pay, timeStart, timeEnd);
    }
}