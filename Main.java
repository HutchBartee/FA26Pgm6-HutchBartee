import java.util.*;

//NAMES: Axol H and Hutch B
//NOTE: jobsListInput.csv is pretty nonsensical. it is there purely for testing and showcasing.
public class Main{
    public static void main(String args[]){
        System.out.println("Welcome to Our Final Project");
        // take input files
        Scanner scanner = new Scanner(System.in);
        String inputFile  = "jobsListInput.csv";
        String errorFile  = "error.txt";

        // create new arraylist of jobs and send it + text files to be processed
        ArrayList<Job> jobs = new ArrayList<>();
        Functions.processJobsListInput(inputFile, errorFile, jobs);

        //print the menu & stay in loop until '3' is chosen
        int choice = 0;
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
                // list all jobs
                Functions.listJobs(jobs);
            }
            else if(choice == 2){
                // list jobs by user input
                Functions.listJobsByType(jobs, scanner);
            }
            else if(choice == 3){
                // add or remove jobs by user input
                Functions.addOrRemove(scanner);
            }
            else if(choice == 4){
                continue;
            }
            else{
                System.out.println("\nInvalid input. Please try again.");
            }
        }
        scanner.close();
    }
}