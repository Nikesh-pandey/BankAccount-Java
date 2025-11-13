import java.util.Scanner;
class BankAccount{
    
 private double balance;
 
    public BankAccount(double initalBalance){
        balance=initalBalance;
    }
    public void AddBalance(Scanner sc){
        double amt;
        System.out.println("Enter amount to add balance");
         amt=sc.nextDouble();
        if(amt>0){
            balance+=amt;
            System.out.println("Amount Added Successfulluy");
        }
        else{
                        System.out.println("Amount Adding UnSuccessfullu");

        }
        
    }
    
    
    
    
    public void withDraw(Scanner sc){
        double amt;
        System.out.println("Enter amount to withDraw");
         amt=sc.nextDouble();
        if(amt>0 && balance>=amt){
            balance-=amt;
            System.out.println(amt+"WithDrawn Successfulluy");
            
        }
        else{
                        System.out.println(amt+"WithDrawn UnSuccessfulluy");

        }
        
    }
    
     public double getBalance() {
        return balance;
    }
    
}

class Main{
    
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter initalBalance");
        double initalBalance= sc.nextDouble();
        BankAccount B1= new BankAccount(initalBalance);
                B1.AddBalance(sc);
                B1.withDraw(sc);
                System.out.println("Final Balance: " + B1.getBalance());
                System.out.println("Now what would you like to do?- presss 1 to -Add Balance, press 2 to withdrawBalance");
                int AddBalance=1;
                AddBalance= sc.nextInt();

                if(AddBalance==1){
                                    B1.AddBalance(sc);

                }
                else if(AddBalance==2){
                B1.withDraw(sc);

                }
                else{
                    
                    System.out.println("Please enter correctly");
                }

        
    }
}