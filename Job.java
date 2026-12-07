public class Job{
    protected int timeStart;
    protected int timeEnd;
    protected String location;
    protected String position;
    protected double pay;

    //Default Constructor
    public Job(){
        this.timeStart = -1;
        this.timeEnd = -1;
        this.location = "none";
        this.position = "none";
        this.pay = -1;
    }

    //Overloaded Constructor
    public Job(int start, int end, String location, String position, double pay){
        this.timeStart = start;
        this.timeEnd = end;
        this.location = location;
        this.position = position;
        this.pay = pay;
    }

    //getters
    public int getStart() { return timeStart; }
    public int getEnd() { return timeEnd; }
    public String getLocation() { return location; }
    public String getPosition() { return position; }
    public double getPay() { return pay; }

    //setters

    public void setStart(int start) { this.timeStart = start; }
    public void setEnd(int end) { this.timeEnd = end; }
    public void setLocation(String location) { this.location = location; }
    public void setPosition(String position) { this.position = position; }
    public void setPay(double pay) { this.pay = pay; }

    //default ToString method

    public String toString(){
        return String.format("%-15s%-15s%.2f    %-5d%-5d", location, position, pay, timeStart, timeEnd);
    }
}