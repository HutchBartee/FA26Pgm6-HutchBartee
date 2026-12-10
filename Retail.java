import java.util.*;
public class Retail extends Job{

    public Retail(String timeStart, String timeEnd, String location, String position, double pay, String[] validPositions){
        super(timeStart, timeEnd, location, position, pay);
    }

    public boolean checkValid(){
        List<String> validPositions = new ArrayList<>();
    }
}