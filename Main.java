import java.util.*;

//NAMES: Axol H and Hutch B
public class Main{

    public static void main(String args[]) {

        System.out.println("Welcome to Our Final Project");
        Scanner scanner = new Scanner(System.in);
        String inputFile  = "jobsListInput.csv";
        String errorFile  = "error.txt";

        ArrayList<Job> jobs = new ArrayList<>();
        Functions.processJobsListInput(inputFile, errorFile, jobs);
        Functions.listJobs(jobs);
    }
}