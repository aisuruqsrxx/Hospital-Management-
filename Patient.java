public class Patient extends Person implements Billable{
    private String diagnosis;
    private double outstandingBalance;
    public Patient(){
        super();
        diagnosis="Not assigned";
        outstandingBalance=0;
    }
    public Patient(String name,int age,String diagnosis,double outstandingBalance){
        super(name, age);
        this.diagnosis="Not assigned";
        setDiagnosis(diagnosis);
        if (isValidMoney(outstandingBalance)){
            this.outstandingBalance=outstandingBalance;
        }
    }
    public String getDiagnosis(){
        return diagnosis;
    }
    public void setDiagnosis(String diagnosis){
        if (isNonBlank(diagnosis)){
            this.diagnosis=diagnosis;
        }
    }
    public double getOutstandingBalance(){
        return outstandingBalance;
    }
    private boolean isValidMoney(double amount){
        return Double.isFinite(amount) && amount>=0;
    }
    @Override
    public boolean addCharge(double amount){
        if (!isValidMoney(amount) || amount<=0 || !Double.isFinite(outstandingBalance + amount)){
            return false;
        }
        outstandingBalance+=amount;
        return true;
    }
    @Override
    public boolean payBill(double amount){
        if (!isValidMoney(amount) || amount<=0 || amount>outstandingBalance){
            return false;
        }
        outstandingBalance-=amount;
        return true;
    }
    @Override
    public void displayInfo(){
        System.out.println(toString());
    }
    @Override
    public String toString(){
        return "Patient | ID: "+id+", Name: "+getName()+", Age: "+getAge()
                +", Diagnosis: "+diagnosis+", Balance: "+outstandingBalance+" KZT";
    }
}