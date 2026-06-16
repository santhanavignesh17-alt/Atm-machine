package atm;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class optionmenu extends account{
    Scanner menuinput=new Scanner(System.in);

    HashMap<Integer,Integer> data=new HashMap<>();
    public void getlogin() {
        int x=1;
        do{
            try{
               data.put(123456,4321) ;
               data.put(654321,1234);
                System.out.println("Welcome to atm project");
                System.out.println("Enter your  Account  number");
                setcustomerNumber(menuinput.nextInt());System.out.println("Enter your pin number");
                setPinNumber(menuinput.nextInt());

            }
            catch (Exception e){
                System.out.println("Invalid characters (s).only numbers" );
                x=2;

        }
        for(Map.Entry<Integer,Integer> entry:data.entrySet()){
        if(entry.getKey()==getCustomerNumber()&&entry.getValue()==getPinNumber()){
        getaccountType();
        }
        }
            System.out.println("\n"+"Wrong customer number or pin number."+"\n");

        }
        while(x==1);
    }
    public  void getaccountType(){
        System.out.println("Select the Account you want to access");
        System.out.println("Type 1 -Checking Account");
        System.out.println("Type 2 -Saving Account");
        System.out.println("Type 3 -Exit");
        System.out.println("Choice:");
        int   selection =menuinput.nextInt();
        switch(selection){
            case 1:
                getchecking();
                break;
            case 2:
                getsaving();
                break;
            case 3:
                System.out.println("Thank You for using this Atm machine");

                break;

            default:
                System.out.println("\n"+"Invalid Choice "+"\n");
                getaccountType();
        }

    }
    public void getchecking(){
        System.out.println("Checking account");
        System.out.println("Type 1 -View Balance");
        System.out.println("Type 2 -Withdraw Funds");
        System.out.println("Type 3 -Deposit Funds");
        System.out.println("Type 4 -Exit");
        System.out.println("Choice");
       selection =menuinput.nextInt();
        switch(selection){
            case 1:
                System.out.println(("Checking Account Balance: %s"+ moneyformat.format(getCheckingbalance())));
                        getaccountType();
                        break;
            case 2:
                getCheckingWithdrawinput();
                getaccountType();
                break;
            case 3:
                getCheckingDepositInput();
                getaccountType();
                break;
            case 4:
                System.out.println("Thank you for using this Atm ,bye");
                break;
            default:
                System.out.println("\n"+"Invalid Choice."+"\n");
                getchecking();



        }

    }
    public void getsaving(){
        System.out.println("Savings Account ");
        System.out.println("Type 1 -View Balance");
        System.out.println("Type 2 -Withdraw Funds");
        System.out.println("Type 3 -Deposit Funds");
        System.out.println("Type 4 -Exit");
        System.out.println("Choice");
        selection =menuinput.nextInt();
        switch(selection){
            case 1:
                System.out.println(
                       ("Savings Account Balance: %s"+ moneyformat.format(getSavingbalance())));
                getaccountType();
                break;
            case 2:
                getSavingWithdrawinput();
                getaccountType();
                break;
            case 3:
                getSavingDepositinput();
                getaccountType();
                break;
            case 4:
                System.out.println("Thank you for using this Atm ,bye");
                break;
            default:
                System.out.println("\n"+"Invalid Choice."+"\n");
                getsaving();



        }

    }
    int selection;
}
