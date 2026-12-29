public class AppointmentDetails{
    private final String date;
    private final String time;
    private final String room;
    public AppointmentDetails(String date, String time, String room){
        this.date=validate(date);
        this.time=validate(time);
        this.room=validate(room);
    }
    private String validate(String value){
        if (Person.isNonBlank(value)){
            return value;
        }
        return "Not assigned";
    }
    public String getDate(){
        return date;
    }
    public String getTime(){
        return time;
    }
    public String getRoom(){
        return room;
    }
    @Override
    public String toString(){
        return "Date: "+date+", Time: "+time
                +", Room: "+room;
    }
}