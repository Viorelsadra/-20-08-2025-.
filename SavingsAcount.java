public class SavingsAcount{
    public double balance;
    public String name;
    public double interestrate;

    public void displaycustomer(){
    System.out.println("customer: " + name);
    System.out.println("balance: "+balance);
    System.out.println("rate: "+interestrate);
    }

    public void deposit(int x){
        balance +=x;
    }
    public double calcInterest(){
        double interest=balance*interestrate/12;
        return interest;
    }






}



