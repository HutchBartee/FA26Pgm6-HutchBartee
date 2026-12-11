import java.io.*;
import java.util.*;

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
                                    if(ensureValidPos(tokens[1],tokens[2])){
                                        if(tokens.length == 8){
                                            processJob(line, tokens[0], tokens[1], tokens[2], corStartTime, corEndTime, pay, tokens[6], tokens[7], jobs, errorLog);
                                        }
                                        else{
                                            processJob(line, tokens[0], tokens[1], tokens[2], corStartTime, corEndTime, pay, tokens[6], "null", jobs, errorLog);
                                        }
                                    }
                                    else errWriter.println("ERROR - [" + tokens[2] + "] is not a valid field in [" + tokens[1] + "] | " + line);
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
                    /*else{ // caused broken NULL characters to appear in error.txt. why??
                        errWriter.println("ERROR - Invalid Start or End time | " + line);
                    }*/
                }
                catch(Exception e){
                    errWriter.println("ERROR | " + line);
                }
            }
        }
        catch(Exception e){
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void processJob(String line, String type, String field, String position, String startHour, String endHour, double pay, String location, String isCredit, ArrayList<Job> jobs, String errorLog){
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
                Job i = new Internship(field, startHour, endHour, location, position, pay, isCredit);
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

    public static boolean ensureValidPos(String field, String position){
        List<String> validRetail = new ArrayList<String>();
        List<String> validFood = new ArrayList<String>();
        List<String> validHealthcare = new ArrayList<String>();
        if(field.equalsIgnoreCase("retail")){
            String validSource = "validRetail.txt";
            try(BufferedReader reader = new BufferedReader(new FileReader(validSource))){
                String line = reader.readLine();
                String[] tokens = line.split(",");
                for(String i : tokens) validRetail.add(i);
                for(String v : validRetail){
                    if(position.equalsIgnoreCase(v)) return true;
                }
            }
            catch(Exception e){
                System.out.println("Error | Position invalid.");
            }
        }
        else if(field.equalsIgnoreCase("food")){
            String validSource = "validFood.txt";
            try(BufferedReader reader = new BufferedReader(new FileReader(validSource))){
                String line = reader.readLine();
                String[] tokens = line.split(",");
                for(String i : tokens) validFood.add(i);
                for(String v : validFood){
                    if(position.equalsIgnoreCase(v)) return true;
                }
            }
            catch(Exception e){
                System.out.println("Error | Position invalid.");
            }
        }
        else if(field.equalsIgnoreCase("healthcare")){
            String validSource = "validHealthcare.txt";
            try(BufferedReader reader = new BufferedReader(new FileReader(validSource))){
                String line = reader.readLine();
                String[] tokens = line.split(",");
                for(String i : tokens)validHealthcare.add(i);
                for(String v : validRetail){
                    if(position.equalsIgnoreCase(v)) return true;
                }
            }
            catch(Exception e){
                System.out.println("Error | Position invalid.");
            }
        }
        else if(field.equalsIgnoreCase("other")) return true;
        return false;
    }

    public static void addOrRemove(Scanner scanner){
        int twoChoice = 0;
        System.out.println("\n1. Add Position\n" +
                            "2. Remove Position\n" +
                            "3. Back");
        twoChoice = scanner.nextInt();
        while(twoChoice != 3){
            if(twoChoice == 1){
                System.out.println("Enter new position:");
                scanner.nextLine();
                String newPos = scanner.nextLine();
                int threeChoice = 0;
                System.out.println("\nAdd to:\n" +
                                    "1. Retail\n" +
                                    "2. Food\n" +
                                    "3. Healthcare\n" +
                                    "4. Back");
                threeChoice = scanner.nextInt();
                while(threeChoice != 4){
                    if(threeChoice == 1){
                        Functions.addValidPos(newPos,"validRetail.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else if(threeChoice == 2){
                        Functions.addValidPos(newPos,"validFood.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else if(threeChoice == 3){
                        Functions.addValidPos(newPos,"validHealthcare.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else{
                        System.out.println("Invalid option. Try again.");
                        threeChoice = 4;
                    }
                }
            }
            else if(twoChoice == 2){
                System.out.println("Enter position to remove:");
                scanner.nextLine();
                String delPos = scanner.nextLine();
                int threeChoice = 0;
                System.out.println("\nRemove from:\n" +
                                    "1. Retail\n" +
                                    "2. Food\n" +
                                    "3. Healthcare\n" +
                                    "4. Back");
                threeChoice = scanner.nextInt();
                while(threeChoice != 4){
                    if(threeChoice == 1){
                        Functions.removeValidPos("retail", delPos,"validRetail.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else if(threeChoice == 2){
                        Functions.removeValidPos("food", delPos,"validFood.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else if(threeChoice == 3){
                        Functions.removeValidPos("healthcare", delPos,"validHealthcare.txt");
                        threeChoice = 4;
                        twoChoice = 3;
                    }
                    else{
                        System.out.println("Invalid option. Try again.");
                        threeChoice = 4;
                    }
                }
            }
            else{
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    public static void addValidPos(String position, String file){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(file,true))){
            writer.write(position + ",");
            System.out.println("Position successfully added.");
        }
        catch(Exception e){
            System.out.println("Error.");
        }
    }

    public static void removeValidPos(String field, String position, String file){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(file,true));
            BufferedReader reader = new BufferedReader(new FileReader(file))){
            if(ensureValidPos(field,position)){
                String line = reader.readLine();
                String[] tokens = line.split(",");

                try(BufferedWriter clear = new BufferedWriter(new FileWriter(file))){
                    clear.write("");
                    for(String i : tokens){
                        if(!i.equalsIgnoreCase(position)){
                            writer.write(i + ",");
                        }
                    }
                } catch (Exception F){
                    System.out.println("Error.");
                }
            }
            else{
                System.out.println("Invalid position.");
            }
        }
        catch(Exception e){
            System.out.println("Error.");
        }
    }

    public static void listJobsByType(ArrayList<Job> jobs, Scanner scanner){
        int choice = 0;
        System.out.print("\nChoose Job Type You Would Like To See:\n" +
                        "1. Full-time\n" +
                        "2. Part-time\n" +
                        "3. Internship\n" +
                        "4. Cancel\n" +
                        "Enter choice: ");
        choice = scanner.nextInt();
        if(choice == 1){
            System.out.println("\n\nFULL-TIME JOBS");
            String header = String.format("%-15s%-15s%-5s    %5s%9s", "FIELD", "POSITION", "PAY $", "START", "END");
            System.out.println(header);
            for(Job i : jobs){
                if(i.getClass() == Job.class){
                    System.out.println(i);
                }
            }
        }
        else if(choice == 2){
            System.out.println("\n\nPART-TIME JOBS");
            String header = String.format("%-15s%-15s%-5s    %5s%9s", "FIELD", "POSITION", "PAY $", "START", "END");
            System.out.println(header);
            for(Job i : jobs){
                if(i.getClass() == PartTime.class){
                    System.out.println(i);
                }
            }
        }
        else if(choice == 3){
            System.out.println("\n\nINTERNSHIPS");
            String header = String.format("%-15s%-15s%-5s    %5s%9s%10s", "FIELD", "POSITION", "PAY $", "START", "END", "CREDIT?");
            System.out.println(header);
            for(Job i : jobs){
                if(i.getClass() == Internship.class){
                    System.out.println(i);
                }
            }
        }
    }
    
    public static void listJobs(ArrayList<Job> jobs){
        System.out.println("\n\nFULL JOBS LIST");
        String header = String.format("%-15s%-15s%-5s    %5s%9s%10s", "FIELD", "POSITION", "PAY $", "START", "END", "CREDIT?");
        System.out.println(header);
        for(Job i : jobs){
            System.out.println(i);
        }
    }

}