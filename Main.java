import java.util.*;

//NAMES: Axol H and Hutch B
public class Main{
    public static void main(String args[]){
        System.out.println("Welcome to Our Final Project");
        Scanner scanner = new Scanner(System.in);
        String inputFile  = "jobsListInput.csv";
        String errorFile  = "error.txt";

        ArrayList<Job> jobs = new ArrayList<>();
        Functions.processJobsListInput(inputFile, errorFile, jobs);

        int choice = 0;
        //print the menu & stay in loop until '3' is chosen
        while(choice != 4){
            System.out.print("\nWelcome to the Job Database\n" +
                                "Your choices are:\n" +
                                "1. List All Jobs\n" +
                                "2. Find Jobs of Specific Type\n" +
                                "3. Add/Remove Valid Position to Field\n" +
                                "4. Exit\n" +
                                "Enter choice: ");
            choice = scanner.nextInt();
            if(choice == 1){
                Functions.listJobs(jobs);
            }
            else if(choice == 2){
                Functions.listJobsByType(jobs, scanner);
            }
            else if(choice == 3){
                Functions.addOrRemove(scanner);
            }
            else if(choice == 4){
                continue;
            }
            else{
                System.out.println("Invalid input. Please try again.");
            }
        }
        scanner.close();
    }
}