import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Scanner;

class BankingApplication{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);



        try{
            ArrayList<Customer>customers  =new ArrayList<>();
            customers .add(new Customer("kavya",1000050101,20000,"IOBC1001","rampura"));
            customers .add(new Customer("ramya",1000050102,1000,"IOBC10023","ballari"));
            customers .add(new Customer("mahesh",1000050103,10000,"IOBC100250","banglore"));
            customers .add(new Customer("suhesh",1000050104,25000,"IOBC1001240","rampura"));
            customers .add(new Customer("manii",1000050105,100000,"IOBC1001102","ballari"));


            System.out.println("Welcome to Banking Application ");
            System.out.println("Enter  Account Number:");
            int acc=sc.nextInt();

            boolean found=false;
            for(Customer c:customers ) {
                if(c.getAccNo()== acc) {
                    System.out.println(c);
                    Bank bank=new Bank();
                    System.out.println("1.Deposit:");
                    System.out.println("2.Withdraw:");
                    System.out.println("3.CheckBalance:");
                    System.out.println("4.Exit:");
                    int choice = sc.nextInt();
                    if(choice == 1) {
                        System.out.println("Enter deposit amount:");
                        int amount = sc.nextInt();
                        if(amount <= 0) {
                            System.out.println("Invalid deposit amount.");
                        }else
                            bank.deposit(c,amount);
                    }
                    else if(choice ==2) {
                        System.out.println("Enter withdraw amount:");
                        int amount=sc.nextInt();
                        if(amount <= 0) {
                            System.out.println("Invalid withdrawal amount.");
                        }
                        else
                            bank.withdraw(c,amount);
                    }
                    else if(choice ==3) {
                        System.out.println("Current Balance :"+ c.getAmount());
                    }
                    else if(choice ==4) {
                        System.out.println("Thank you for banking with us.");

                    }
                    found = true;
                    break;
                }
            }
            if(!found) {
                throw new InvalidAccountNoException("Invalid AccNo:pleace enter the valid AccNo");
            }
        }
        catch (InvalidAccountNoException e) {
            System.out.println(e.getMessage());
        }
        sc.close();

    }
}