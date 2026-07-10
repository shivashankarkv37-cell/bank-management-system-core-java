public class Bank {
    public void deposit(Customer c,int Depositamount) {
        int currentBalance = c.getAmount();
        currentBalance =currentBalance + Depositamount;
        c.setAmount(currentBalance);
        System.out.println("Deposit Successfully:");
        System.out.println("Current Balance:"+c.getAmount());

    }
    public void withdraw(Customer c, int withdrawamount) {
        if(withdrawamount <= c.getAmount()) {
            int currentBalance = c.getAmount();
             currentBalance = currentBalance - withdrawamount;
            c.setAmount(currentBalance);
            System.out.println("Withdraw Successfully:");
            System.out.println("Balance:"+ c.getAmount());
        }
        else {
            System.out.println("Insufficient Balance:");
        }

    }

}
