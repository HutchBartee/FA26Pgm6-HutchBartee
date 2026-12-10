import java.io.*;
import java.util.*;

public class Functions{
    public static void processFile(String filename, String errorLog, ArrayList<Job> jobs){
        try(
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            PrintWriter errWriter = new PrintWriter(new FileWriter(errorLog));
        ){
            String line;
            reader.readLine();
            while((line = reader.readLine()) != null){
                try{
                    String[] tokens = line.split(",");
                    //parseint on 2,3; check for length of 4
                    //parsedouble on 4
                    String startTime = tokens[2];
                    String endTime = tokens[3];
                    if(startTime.length() == 4 && endTime.length() == 4){
                        try{
                            Integer.parseInt(startTime);
                            Integer.parseInt(endTime);
                            try{
                                double pay = Double.parseDouble(tokens[4]);
                                processJob(line, tokens[0], tokens[1], startTime, endTime, pay, tokens[5], jobs, errorLog);
                            }
                            catch(Exception e){
                                System.err.println("ERROR - Invalid pay.");
                            }
                        }
                        catch(Exception e){
                            System.err.println("ERROR - Invalid Start or End time.");
                        }
                    }
                }
                catch(Exception e){
                    errWriter.println("Error - " + line);
                }
            }
        }
        catch(Exception e){
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void processJob(String line, String field, String position, String startHour, String endHour, double pay, String location, ArrayList<Job> jobs, String errorLog){
        try(PrintWriter errWriter = new PrintWriter(new FileWriter(errorLog))){
            if(field.equalsIgnoreCase("retail")){
                Job i = new Retail(startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else if(field.equalsIgnoreCase("food")){
                Job i = new Food(startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else if(field.equalsIgnoreCase("healthcare")){
                Job i = new Healthcare(startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else if(field.equalsIgnoreCase("other")){
                Job i = new Job(startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else{
                errWriter.println("Invalid animal type - " + line);
            }
        }
        catch(Exception e){
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
