import java.util.Scanner;
public class ATM{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int Pin=2006;
        int EnteredPin;
        double Balance=100000;
        int option;
        double Amount;
        System.out.print("Enter your ATM PIN:");
        EnteredPin=s.nextInt();
        if(EnteredPin==Pin){
            System.out.print("Login Successful");
        
        while(true){
            System.out.println("\n----ATM MENU----");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit Money");
            System.out.println("3.Wthdraw Money");
            System.out.println("4.Exit");
            System.out.print("Choose an option:");
            option=s.nextInt();
            switch(option){
                case 1:
                    System.out.println("Your Current Balance is $"+Balance);
                    break;
                case 2:
                    System.out.print("Enter Amount to Deposit:$");
                    Amount=s.nextDouble();
                    Balance+=Amount;
                    System.out.println("Amount Deposited Successfuly.");
                    System.out.println("Updated Balance: $"+Balance);
                    break;
                case 3:
                    System.out.print("Enter Amount to Withdraw:$");
                    Amount=s.nextDouble();
                    if(Amount<=Balance){
                        Balance-=Amount;
                        System.out.println("Please Collect Your Cash.");
                        System.out.println("Remaining Balance: $"+Balance);
                    }
                    else{
                        System.out.println("Not Enough Balance.");
                    }
                    break;
                case 4:
                    System.out.println("Thank You for using our ATM!");
                    s.close();
                    return;
                default:
                    System.out.println("Invalid Option,Please Try Again");
            }
            }
                    
            }
            else{
                System.out.println("Wrong PIN.Login Failed.");
            }
        }
    }
