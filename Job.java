public class Job{
    protected String field;
    protected String timeStart;
    protected String timeEnd;
    protected String location;
    protected String position;
    protected double pay;

    //Default Constructor
    public Job(){
        this.field = "none";
        this.timeStart = "XXXX";
        this.timeEnd = "XXXX";
        this.location = "none";
        this.position = "none";
        this.pay = -1;
    }

    //Overloaded Constructor
    public Job(String field, String start, String end, String location, String position, double pay){
        this.field = field;
        this.timeStart = start;
        this.timeEnd = end;
        this.location = location;
        this.position = position;
        this.pay = pay;
    }

    //getters
    public String getField(){return field;}
    public String getStart() { return timeStart; }
    public String getEnd() { return timeEnd; }
    public String getLocation() { return location; }
    public String getPosition() { return position; }
    public double getPay() { return pay; }

    //setters
    public void setField(String field){this.field = field; }
    public void setStart(String start) { this.timeStart = start; }
    public void setEnd(String end) { this.timeEnd = end; }
    public void setLocation(String location) { this.location = location; }
    public void setPosition(String position) { this.position = position; }
    public void setPay(double pay) { this.pay = pay; }

    //default ToString method

    public String toString(){
        return String.format("%-15s%-15s%.2f    %5s%9s", field, position, pay, timeStart, timeEnd);
    }
}