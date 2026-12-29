public class Person{
    protected int id;
    private String name;
    private int age;
    private static int idGenerator=1;
    public Person(){
        this("Unknown", 0);
    }
    public Person(String name, int age){
        id=idGenerator++;
        this.name="Unknown";
        this.age=0;
        setName(name);
        setAge(age);
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void setName(String name){
        if (isNonBlank(name)){
            this.name=name;
        }
    }
    public void setAge(int age){
        if (age>=0 && age<=120){
            this.age=age;
        }
    }
    static boolean isNonBlank(String value){
        return value!=null&&!value.isBlank();
    }
    public void displayInfo() {
        System.out.println(toString());
    }
    @Override
    public String toString() {
        return "ID: "+id+", Name: "+name +", Age: "+age;
    }
}