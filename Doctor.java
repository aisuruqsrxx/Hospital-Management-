public class Doctor extends Person{
    private String specialization;
    private double salary;
    public Doctor() {
        super();
        specialization="Not assigned";
        salary=0;
    }
    public Doctor(String name,int age,String specialization,double salary){
        super(name, age);
        this.specialization="Not assigned";
        setSpecialization(specialization);
        setSalary(salary);
    }
    public String getSpecialization(){
        return specialization;
    }
    public boolean setSpecialization(String specialization){
        if (isNonBlank(specialization)){
            this.specialization=specialization;
        }
        return false;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        if (Double.isFinite(salary) && salary>=0){
            this.salary = salary;
        }
    }
    @Override
    public void displayInfo() {
        System.out.println(toString());
    }
    @Override
    public String toString() {
        return "Doctor | ID: " +id+ ", Name: "+getName()+", Age: "+getAge()
                +", Specialization: "+specialization+", Salary: "+salary+" KZT";
    }
}