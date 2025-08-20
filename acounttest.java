public class acounttest {
    public static void main(String[] args) {
    
    SavingsAcount sa0001=new SavingsAcount(); 
    sa0001.balance=2000;
    sa0001.name="banu";
    sa0001.deposit(2000);
    sa0001.interestrate=0.02;
    sa0001.displaycustomer();
    System.out.println("");
    SavingsAcount sa0002=new SavingsAcount();
    sa0002.balance=3000;
    sa0002.name="stepen";
    sa0002.deposit(100);
    sa0002.displaycustomer();
    System.out.println("");

    }
    
}
