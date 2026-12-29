public class Department{
    private final String name;
    private final Doctor[] doctors;
    public Department(String name,Doctor[] doctors){
        this.name=Person.isNonBlank(name) ? name : "Not assigned";
        this.doctors=doctors==null ? new Doctor[0] : doctors.clone();
    }
    public void displayInfo() {
        System.out.println("\nDepartment: "+name);
        for (Doctor doctor : doctors){
            if (doctor!=null){
                doctor.displayInfo();
            }
        }
    }
}