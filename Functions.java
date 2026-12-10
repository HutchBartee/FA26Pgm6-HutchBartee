import java.io.*;
import java.util.*;

import javax.sound.midi.Instrument;

public class Functions{
    public static void processJobsListInput(String filename, String errorLog, ArrayList<Job> jobs){
        try(
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            PrintWriter errWriter = new PrintWriter(new FileWriter(errorLog));
        ){
            String line;
            // skip header
            reader.readLine();
            while((line = reader.readLine()) != null){
                // split csv into list
                try{
                    String[] tokens = line.split(",");
                    String startTime = tokens[3];
                    String endTime = tokens[4];
                    // check if start and end times are valid
                    if(startTime.length() == 4 && endTime.length() == 4){
                        try{
                            Integer.parseInt(startTime);
                            Integer.parseInt(endTime);
                            String corStartTime = convertTo12HrTime(startTime);
                            String corEndTime = convertTo12HrTime(endTime);
                            // check if pay is valid
                            try{
                                double pay = Double.parseDouble(tokens[5]);
                                if(ensureMinWage(pay)){
                                    processJob(line, tokens[0], tokens[1], tokens[2], corStartTime, corEndTime, pay, tokens[6], jobs, errorLog);
                                }
                                else{
                                    errWriter.println("ERROR - Insufficient pay: $" + pay + " | " + line);
                                }
                            }
                            catch(Exception e){
                                errWriter.println("ERROR - Invalid pay | " + line);
                            }
                        }
                        catch(Exception e){
                            errWriter.println("ERROR - Invalid Start or End time | " + line);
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

    public static void processJob(String line, String type, String field, String position, String startHour, String endHour, double pay, String location, ArrayList<Job> jobs, String errorLog){
        try(PrintWriter errWriter = new PrintWriter(new FileWriter(errorLog))){
            if(type.equalsIgnoreCase("fulltime")){
                Job i = new Job(field, startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else if(type.equalsIgnoreCase("parttime")){
                Job i = new PartTime(field, startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else if(type.equalsIgnoreCase("internship")){
                Job i = new Internship(field, startHour, endHour, location, position, pay);
                jobs.add(i);
            }
            else{
                errWriter.println("Invalid job field - " + line);
            }
        }
        catch(Exception e){
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static String convertTo12HrTime(String time){
        int intTime = Integer.parseInt(time);
        String suffix = "AM";
        if(intTime > 1259){
            intTime = intTime - 1200;
            suffix = "PM";
        }

        int hour = intTime / 100;
        int min1 = (intTime - (hour * 100))/10;
        int min2 = (intTime - (hour * 100))%10;
        String correctTime = String.format(hour + ":" + min1 + min2 + " " + suffix);
        return correctTime;
    }

    public static boolean ensureMinWage(double pay){
        if(pay >= 15.00) return true;
        else return false;
    }
    public static void listJobs(ArrayList<Job> jobs){
        System.out.println("\n\nFULL JOBS LIST");
        String header = String.format("%-15s%-15s%-5s    %5s%9s", "FIELD", "POSITION", "PAY $", "START", "END");
        System.out.println(header);
        for (Job i : jobs){
            System.out.println(i);
        }
    }

}
