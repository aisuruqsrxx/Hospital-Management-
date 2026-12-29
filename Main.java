import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        Patient p1=new Patient("Kamilla",20,"Migraine",5000);
        Patient p2=new Patient("Sayazhan",34,"Allergy",3500);
        Patient p3=new Patient();
        p3.setName("Nuraysa");
        p3.setAge(27);
        p3.setDiagnosis("Anemia");
        Doctor d1=new Doctor("Amina",35,"Neurology",450000);
        Doctor d2=new Doctor("Sara",42,"Allergology",500000);
        Doctor d3=new Doctor();
        d3.setName("Temyrlan");
        d3.setAge(31);
        d3.setSpecialization("Hematology");
        d3.setSalary(400000);
        Patient[] patients={p1,p2,p3};
        Doctor[] doctors={d1,d2,d3};
        Department[] departments={
                new Department("General Medicine",new Doctor[]{d1,d2}),
                new Department("Blood Disorders",new Doctor[]{d3})
        };
        Appointment[] appointments={
                new Appointment(p1,d1,"12.01.2027","09:00","505"),
                new Appointment(p2,d2,"17.01.2027","15:30","103"),
                new Appointment(p3,d3,"11.01.2027","16:45","214")
        };
        Person[] people={p1,p2,p3,d1,d2,d3};
        System.out.println("Hospital Management System");
        for(Person person:people){
            person.displayInfo();
        }
        while(true){
            printMenu();
            if(!scanner.hasNextInt()){
                System.out.println("Invalid input!");
                if(!scanner.hasNextLine()){
                    break;
                }
                scanner.nextLine();
                continue;
            }
            int choice=scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    for(Patient patient:patients){
                        patient.displayInfo();
                    }
                    break;
                case 2:
                    for(Doctor doctor:doctors){
                        doctor.displayInfo();
                    }
                    break;
                case 3:
                    for(Department department:departments){
                        department.displayInfo();
                    }
                    break;
                case 4:
                    for(Appointment appointment:appointments){
                        appointment.displayInfo();
                    }
                    break;
                case 5:
                    Person person=findPerson(people,readId(scanner));
                    if(person!=null){
                        person.displayInfo();
                    }else{
                        System.out.println("Person not found!");
                    }
                    break;
                case 6:
                case 7:
                    Patient patient=(Patient)findPerson(patients,readId(scanner));
                    if(patient==null){
                        System.out.println("Patient not found!");
                        break;
                    }
                    System.out.print("Enter amount: ");
                    if(!scanner.hasNextDouble()){
                        System.out.println("Invalid amount!");
                        if(scanner.hasNextLine()){
                            scanner.nextLine();
                        }
                        break;
                    }
                    double amount=scanner.nextDouble();
                    scanner.nextLine();
                    boolean success;
                    if(choice==6){
                        success= patient.addCharge(amount);
                    }else{
                        success= patient.payBill(amount);
                    }
                    if(success){
                        System.out.println("Operation successful!");
                    }else{
                        System.out.println("Operation rejected!");
                    }
                    System.out.println("Balance: "+patient.getOutstandingBalance());
                    break;
                case 8:
                    Doctor doctor=(Doctor)findPerson(doctors,readId(scanner));
                    if(doctor==null){
                        System.out.println("Doctor not found!");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    if(!scanner.hasNextLine()){
                        break;
                    }
                    String specialization=scanner.nextLine();
                    if(doctor.setSpecialization(specialization)){
                        System.out.println("Specialization updated!");
                    }else{
                        System.out.println("Invalid specialization!");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid menu choice!");
            }
        }
        scanner.close();
    }
    private static Person findPerson(Person[] people,int id){
        for(Person person:people){
            if(person.getId()==id){
                return person;
            }
        }
        return null;
    }
    private static int readId(Scanner scanner){
        System.out.print("Enter ID: ");
        if(!scanner.hasNextInt()){
            System.out.println("Invalid ID!");
            if(scanner.hasNextLine()){
                scanner.nextLine();
            }
            return -1;
        }
        int id=scanner.nextInt();
        scanner.nextLine();
        return id;
    }
    private static void printMenu(){
        System.out.println("\n--- MENU ---");
        System.out.println("1. Display patients");
        System.out.println("2. Display doctors");
        System.out.println("3. Display departments");
        System.out.println("4. Display appointments");
        System.out.println("5. Find person by ID");
        System.out.println("6. Add patient charge");
        System.out.println("7. Pay patient bill");
        System.out.println("8. Update doctor specialization");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }
}