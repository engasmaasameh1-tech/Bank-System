
import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {

    String username;
    String password;
    int accountnumber;
    double balance;

public BankAccount(String username, String password, int accountNumber, double balance) {
    this.username = username;
    this.password = password;
    this.accountnumber = accountNumber; 
    this.balance = balance;
}

    public void deposit(double amount)
     {

        balance += amount;
        System.out.println(amount + "Deposited in new balance :" + balance);
    }

    public void withdraw(double amount) 
    {

        if (balance >= amount) {

            balance -= amount;
            System.out.println(amount + "withdrawn. Remaining balance:" + balance);

        }
         else
             {
            System.out.println("Insufficient balance!");
        }

    }

    public void displayAccount()
   {
    System.out.println("user name :"+username);
    System.out.println("Account number :"+accountnumber);
    System.out.println("Balance :"+balance);

    }

}

    class Banksystem 
    {

         ArrayList<BankAccount> accounts = new ArrayList<>();
        Scanner in = new Scanner(System.in);

       public void addAccount()
       {
        
        System.out.println("Enter username :");
        String username = in.nextLine();

        System.out.println("Enter password :");
        String password = in.nextLine();

        System.out.println("Do you want to save this password ? \n (Yes / No) :");
        String save = in.nextLine() ;
        if(save.equalsIgnoreCase("no"))
        {
           password = "";

        }      
        
        System.out.println("Enter Account number :");
        int accnum=in.nextInt();
        in.nextLine();

        System.out.println("Enter initial balance:");
        double balance = in.nextDouble();
        in.nextLine();

       accounts.add(new BankAccount(username, password, accnum, balance));
        System.out.println("Account created successfully!\n");
    
       }
       
       public  BankAccount login()
       {
        
        System.out.println("Enter username");
        String username = in.nextLine();

        System.out.println("Enter password");
        String password = in.nextLine();

       for(BankAccount acc : accounts)
        {
          if(acc.username.equals(username)&&acc.password.equals(password))
            {
                System.out.println("Login successful!\n");
                return acc;
            }
       }

             System.out.println("Invalid credentials!");
             return null;
    }
       
           public void listUsers() {
        System.out.println("---- List of Users ----");
        for(BankAccount acc : accounts) {
           System.out.println("Username: " + acc.username + ", Account Number: " + acc.accountnumber);
        }
        System.out.println("------------------------\n");
    }
  
}

       


public class Main {
    public static void main(String[] args) {
       
     Banksystem bank =new Banksystem();
     Scanner in =new Scanner(System.in);
     int choice;

        do{
            System.out.println("---- Bank Menu ----");
            System.out.println("1. Add Account");
            System.out.println("2. Login");
            System.out.println("3. List Users");
            System.out.println("0. Exit");
            System.out.println("Enter choice: ");
            choice = in.nextInt();
            in.nextLine(); 

          
            switch(choice) {
                case 1:
                    bank.addAccount();
                    break;
                case 2:
                    BankAccount user = bank.login();
                    if(user != null) {
                        int op;
                        do {
                            System.out.println("1. Display Account");
                            System.out.println("2. Deposit");
                            System.out.println("3. Withdraw");
                            System.out.println("0. Logout");
                            System.out.println("Choose operation: ");
                            op = in.nextInt();
                            in.nextLine();

                            switch(op) {
                                case 1: user.displayAccount(); break;
                                case 2:
                                    System.out.println("Enter amount to deposit: ");
                                    double dep = in.nextDouble();
                                    in.nextLine();
                                    user.deposit(dep);
                                    break;
                                case 3:
                                    System.out.println("Enter amount to withdraw: ");
                                    double wth = in.nextDouble();
                                    in.nextLine();
                                    user.withdraw(wth);
                                    break;
                                case 0: System.out.println("Logged out!\n"); break;
                                default: System.out.println("Invalid operation!");
                            }
                        } while(op != 0);
                    }
                    break;
                case 3:
                    bank.listUsers();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 0);
    }





}






