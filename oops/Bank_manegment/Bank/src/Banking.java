public class Banking {
    Customer[] customers;

    public Banking(int NoOfBankAcc){
        this.customers = new Customer[NoOfBankAcc];
    }
    

    public void addCustomer (String UserId, int accountNo, String holderName, int balance) {
        Customer newCustomer = new Customer();
        newCustomer.UserId = UserId;
        newCustomer.accountNo = accountNo;
        newCustomer.holderName = holderName;
        newCustomer.balance = balance;

        for (int i = 0; i < this.customers.length; i++) {
            if (this.customers[i] == null) {
                this.customers[i] = newCustomer;
                System.out.println(holderName + " Your account create successfull");
                break;
            }

        }
    }

    public void deposit(int accountNo, int amount){
       for (int i = 0; i < this.customers.length; i++) {
            if (this.customers[i].accountNo == accountNo) {
                 this.customers[i].balance += amount;
                 System.out.println(amount + " deposit succesfull on account no: " + this.customers[i].accountNo );
                 System.out.println("Now your balance is: " + this.customers[i].balance);
                break;
            }
    }

    }

    public void withdraw( int accountNo, int amount){
        for (int i = 0; i < this.customers.length; i++) {
            if (this.customers[i].accountNo == accountNo) {
                 this.customers[i].balance -= amount;

                 System.out.println( "Withdraw amount is: " + amount +  " Now your balance is: " + this.customers[i].balance);
                break;
            }
    }
    }
}
