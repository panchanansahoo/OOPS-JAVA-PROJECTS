public class App {
    public static void main(String[] args) throws Exception {
        
       Banking b = new Banking(100);

       b.addCustomer(1, "panchanan", 100);
       b.addCustomer(2, "pan", 200);


       b.deposit(1, 100);

       b.withdraw(2, 100);
    }
}
