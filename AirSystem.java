import java.util.*;
public class AirSystem {
    private static void clearScreen(){
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }
    public static void main(String[] args){
       Scanner scan = new Scanner(System.in);
        List<String> bookingdata = new ArrayList<>();
        List<String> payment = new ArrayList<>();
        try{
            System.out.println("System loading...");
           Thread.sleep(2500);
            clearScreen();
            while(true){
                System.out.println("::::::::::::::::::::::::::::::");
                System.out.println("      [ Air Line System ]".toUpperCase());
                System.out.println("::::::::::::::::::::::::::::::");
                System.out.println("Menu:");
                System.out.println(">>>Enter A: |Flight Booking| ");
                System.out.println(">>>Enter D: |DataBase|");
                System.out.println(">>>Enter S: |Setting|");
                System.out.println(">>>Enter X: |Quit System|");
                    System.out.println("______________________________"); 
                char menu = scan.next().charAt(0);
                clearScreen();
                Thread.sleep(500);
                if(Character.toLowerCase(menu) == 'a'){
                    while(true){
                        System.out.println("     | Availaible Flight |\n        _______________");        
                        System.out.println("Countries: ");
                    System.out.println("1. ••| France Flight |>>$3500");
                    System.out.println("2. ••| Japan Flight |>>$6000");
                        System.out.println("3. ••| USA Flight |>>$8000");
                        System.out.println("4. ••| Polland Flight |>>$5000");
                        System.out.println("5. ••| Germany Flight |>>$6000");
                        System.out.println("6. ••| Canada Flight |>>$5500");
                        System.out.println("\n>>Enter b: Book Flight");
                        System.out.println(">>Enter x: Back");
                               System.out.println("______________________________"); 
                        char flight = scan.next().charAt(0);
                        clearScreen();
                        Thread.sleep(500);
                        if(Character.toLowerCase(flight) == 'x'){
                            break;
                        }else if(Character.toLowerCase(flight) == 'b'){
                            System.out.println("   •••| Flight Booking |•••\n       _______________");
                System.out.println("\nFirst Name");
                scan.nextLine();
                String fName = scan.nextLine();
                bookingdata.add(fName);
                System.out.println("\nMiddle Name");
                String secondName = scan.nextLine();
                bookingdata.add(secondName);
                System.out.println("\nLast Name");
                String lastName = scan.nextLine();
                clearScreen();
                bookingdata.add(lastName);
                System.out.println("\nNationality");
                String nation = scan.nextLine();
                bookingdata.add(nation);
                System.out.println("\nDate_Of_Birth");
                String dateofbirth = scan.nextLine();
                bookingdata.add(dateofbirth);
                System.out.println("\nCity");
                String city  = scan.nextLine();
                bookingdata.add(city);
                clearScreen();
                System.out.println("\nTravel To:");
                String travelto = scan.nextLine();
                bookingdata.add(travelto);
                        payment.add(travelto);
                System.out.println("\nSeat preference:\n  VIP/Normal Seat");
                String seat = scan.nextLine();
                bookingdata.add(seat);
                System.out.println("\nWhy "+travelto+"?");
                String why = scan.nextLine();
                bookingdata.add(why);
                clearScreen();
                        if(travelto.equalsIgnoreCase("canada")){
                            System.out.println(travelto+": $ 5500");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name1 = scan.nextLine();
                            payment.add(name1);
                            System.out.println("\nEnter password: ");
                            String pin1 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner1 = scan.nextLine();
                            payment.add(bankpartner1);
                            payment.add("payment: $ 5500");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                        }else if(travelto.equalsIgnoreCase("usa")){
                            System.out.println(travelto+": $ 8000");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name2 = scan.nextLine();
                            payment.add(name2);
                            System.out.println("\nEnter password: ");
                            String pin2 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner2 = scan.nextLine();
                            payment.add(bankpartner2);
                            payment.add("payment: $ 8000");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                    }else if(travelto.equalsIgnoreCase("germany")){
                            System.out.println(travelto+": $ 3500");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name3 = scan.nextLine();
                            payment.add(name3);
                            System.out.println("\nEnter password: ");
                            String pin3 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner3 = scan.nextLine();
                            payment.add(bankpartner3);
                            payment.add("payment: $ 3500");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                    }else if(travelto.equalsIgnoreCase("japan")){
                            System.out.println(travelto+": $ 6000");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name4 = scan.nextLine();
                            payment.add(name4);
                            System.out.println("\nEnter password: ");
                            String pin4 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner4 = scan.nextLine();
                            payment.add(bankpartner4);
                            payment.add("payment: $ 6000");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                    }else if(travelto.equalsIgnoreCase("polland")){
                            System.out.println(travelto+": $ 5000");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name5 = scan.nextLine();
                            payment.add(name5);
                            System.out.println("\nEnter password: ");
                            String pin5 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner5 = scan.nextLine();
                            payment.add(bankpartner5);
                            payment.add("payment: $ 5000");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                    }else if(travelto.equalsIgnoreCase("France")){
                            System.out.println(travelto+": $ 5500");
                            System.out.println("\nMake Payment\nEnter Your Account:");
                            String name6 = scan.nextLine();
                            payment.add(name6);
                            System.out.println("\nEnter password: ");
                            String pin6 = scan.nextLine();
                            System.out.println("\nEnter Bank Partner: ");
                            String bankpartner6 = scan.nextLine();
                            payment.add(bankpartner6);
                            payment.add("payment: $ 5500");
                            clearScreen();
                            System.out.println("Booked successfully");
                            Thread.sleep(1500);
                            clearScreen();
                    }else{
                        
                            System.out.println("No Deal with this country");
                            Thread.sleep(1000);
                            clearScreen();
                    }
                        
                        
                            clearScreen();
                        }else{
                            System.out.println("wrong input....");
                            Thread.sleep(700);
                            clearScreen();
                        }
                    }
                    
                }else if(menu == 'b'){
                    
                
                
                }else if(Character.toLowerCase(menu) == 'd'){
                    System.out.println("Pasword: ");
                        System.out.println("______________________________");
                    scan.nextLine();
                String password = scan.nextLine();
                clearScreen();
                System.out.println("checking...");
                Thread.sleep(2000);
                clearScreen();
                switch(password){
                case "lionheart360":
                    System.out.println("Access granted");
                    Thread.sleep(1500);
                    clearScreen();
                    while(true){
                             System.out.println("         | DataBase |\n        _______________");        
                System.out.println("Options:");
                        System.out.println("Enter 1: Passengers info");
                        System.out.println("Enter 2: Payment info");
                        System.out.println("Enter x: back");
                               System.out.println("______________________________"); 
                        char database = scan.next().charAt(0);
                        clearScreen();
                        if(database == '1'){
                              
                            while(true){
                                System.out.println("      | Passengers info |\n       _________________");       
                                  if(bookingdata.isEmpty()){
                                    System.out.println("There is no Passenger Data".toUpperCase());
                                    
                                }
                            for(String i : bookingdata){
                                System.out.println(i);
                            }
                                System.out.println("\n>>Enter x:  back");
                                 
                                char databack = scan.next().charAt(0);
                                clearScreen();
                                Thread.sleep(700);
                                if(Character.toLowerCase(databack) == 'x'){
                                    Thread.sleep(500);
                                    break;
                                }else{
                                    System.out.println("\nenter x: to go back");
                                    Thread.sleep(1000);
                                }
                                
                            }
                        }else if(database == 'x'){
                            Thread.sleep(200);
                                break;
                    }else if(database == '2'){
                        while(true){
                                System.out.println("      | Payment Details |\n       _________________");
                        for(String p: payment){
                            System.out.println(p);
                        }
                        if(payment.isEmpty()){
                            System.out.println("There is no Payment Data".toUpperCase());
                        }
                        System.out.println("\nEnter x: | Back |");
                               System.out.println("______________________________");
                        char payback = scan.next().charAt(0);
                        clearScreen();
                        if(Character.toLowerCase(payback) == 'x'){
                            Thread.sleep(500);
                            break;
                        }else{
                            System.out.println("Enter x: Go back");
                            Thread.sleep(700);
                            clearScreen();
                        }
                        
                    }
                    }else{ 
                        System.out.println("wrong input!!");
                        Thread.sleep(1500);
                        clearScreen();
                    }
                    }     
                        
                        break;
                    default:
                    System.out.println("Wrong Password");
                    Thread.sleep(700);
                    clearScreen();
                   break;     
                    }
                }else if(Character.toLowerCase(menu) == 's'){
                    System.out.println("Pasword: ");
                        System.out.println("______________________________");
                    scan.nextLine();
                String settingpassword = scan.nextLine();
                clearScreen();
                System.out.println("checking...");
                Thread.sleep(2000);
                clearScreen();
                if(settingpassword.equalsIgnoreCase("lionheart251006")){
                    System.out.println("Access granted");
                    Thread.sleep(1500);
                    clearScreen();
                    while(true){
                    System.out.println("         | Setting |\n        _____________");
                   System.out.println(">Enter R: Reset Passenger info");
                System.out.println(">Enter P: Reset payment info ");
                System.out.println(">Enter X: Back ");
                       System.out.println("______________________________"); 
                char setting = scan.next().charAt(0);
                clearScreen();
                Thread.sleep(700);
                if(Character.toLowerCase(setting) == 'r'){
                             System.out.println("  Reset Passenger information");
                System.out.println("\n       Enter Password");
                       System.out.println("______________________________"); 
                    scan.nextLine();
                    String reset = scan.nextLine();
                    clearScreen();
                    if(reset.equalsIgnoreCase("lionheart360")){
                        if(bookingdata.isEmpty()){
                            System.out.println("Booking Data is Empty");
                            Thread.sleep(1500);
                            clearScreen();
                        }else{
                        for(int j = 0; j < 100; j ++){
                            System.out.println("Reseting "+j+"%");
                            Thread.sleep(100);
                            clearScreen();
                        }
                        bookingdata.clear();
                        System.out.println("Reset Successfully");
                        Thread.sleep(2000);
                        clearScreen();
                        }
                    }else{
                        System.out.println("Wrong password");
                        Thread.sleep(800);
                        clearScreen();
                    }
                }else if(Character.toLowerCase(setting) == 'p'){
                    System.out.println("  Reset Payment information");
                System.out.println("\n       Enter Password");
                       System.out.println("______________________________"); 
                scan.nextLine(); 
                String resetpayment = scan.nextLine();
                        clearScreen();
                if(resetpayment.equalsIgnoreCase("lionheart360")){
                    if(payment.isEmpty()){
                        System.out.println("Payment Information Is Empty");
                        Thread.sleep(1500);
                        clearScreen();
                    }else{
                Thread.sleep(700);
                for(int j = 0; j < 100; j ++){
                            System.out.println("Reseting "+j+"%");
                            Thread.sleep(100);
                            clearScreen();
                        }
                payment.clear();
                        System.out.println("Reset Successfully");
                        Thread.sleep(2000);
                        clearScreen();
                    }
                }else{
                        System.out.println("Wrong password");
                        Thread.sleep(800);
                        clearScreen();
                }
                    }else if(Character.toLowerCase(setting)  == 'x'){
                        Thread.sleep(800);
                break;
                    }
            }     
                }else{
                    System.out.println("Wrong password");
                        Thread.sleep(800);
                        clearScreen();
                }             
                
                    
                }else if(Character.toLowerCase(menu) == 'x'){
                     clearScreen();
                for(int x = 0; x<101; x++){
                    System.out.println("exiting... \n"+x+"%");
                    Thread.sleep(20);
                    clearScreen();
                }
                System.exit(0);
                }else{
                    System.out.println("wrong input");
                    Thread.sleep(800);
                    clearScreen();
                }
                
        
            }
            
        }catch(Exception e){
            System.out.println("Error!!!");
            e.printStackTrace();
        }
        }
    }
    
