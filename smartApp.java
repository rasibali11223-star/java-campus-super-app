import java.util.Scanner;
public class smartApp {
    public static void main(String [] args){
        Scanner input= new Scanner(System.in);
        String order;
        int home;
        int limit=10;
        int quantity=0;
        int total=0;
        int menu;
        int options;
        System.out.print("------ WellCome To Campus Super App------- \n");

        System.out.print("1.Cafeteria Ordering  \n");
        System.out.print("2.Grade & Scholarship  \n");
        System.out.print("3.Library Fine Calculator \n");
        System.out.print("4.Parking Fee System  \n");
        System.out.print("5.Electricity/Internet Bill \n");
        System.out.print("WellCome Sir, What you Check About Our Uni:  ");
        home= input.nextInt();
        switch(home)
        {
            case 1:
                System.out.print("||----- Here is Our Menu-----||  \n\n");
                System.out.print("1. Pizza, Price(50k) \n");
                System.out.print("2. Burger Price(30k) \n");
                System.out.print("3. Shawarma Price(25k) \n");
                System.out.print("4. Nasi Goreng Price(20k) \n");
                System.out.print("5. Nasi Geprek Price(15k)\n");
                System.out.print("Please Select What you want to order : ");
                menu= input.nextInt();
                System.out.print("How many sir : ");
                quantity= input.nextInt();
                switch(menu)
                {
                    case 1:
                        System.out.print("How many Sir :  ");
                        if(quantity<=limit)
                        {
                        total= quantity*50;
                        System.out.print("Your Totsl Order Quantity: "+quantity);
                        System.out.println("Your total Bill is :  "+total);
                        }
                        else
                        {
                            System.out.print("Maaf Iya, Sir we dont have much Stock ! \n");
                        }
                        break;
                    case 2:
                       if(quantity<=limit)
                        {
                        total= quantity*30;
                         System.out.print("Your Totsl Order Quantity: "+quantity);
                        System.out.println("Your total Bill is :  "+total);
                        }
                        else
                        {
                            System.out.print("Maaf Iya, Sir we dont have much Stock ! \n");
                        }
                        break;
                    case 3:
                        if(quantity<=limit)
                        {
                        total= quantity*25;
                         System.out.print("Your Totsl Order Quantity: "+quantity);
                        System.out.println("Your total Bill is :  "+total);
                        }
                        else
                        {
                            System.out.print("Maaf Iya, Sir we dont have much Stock ! ");
                        }
                        break;
                     case 4:
                        if(quantity<=limit)
                        {
                        total= quantity*20;
                         System.out.print("Your Totsl Order Quantity: "+quantity);
                        System.out.println("Your total Bill is :  "+total);
                        }
                        else
                        {
                            System.out.print("Maaf Iya, Sir we dont have much Stock ! ");
                        }
                        break;
                     case 5:
                        if(quantity<=limit)
                        {
                        total= quantity*15;
                         System.out.println("Your Totsl Order Quantity: "+quantity);
                        System.out.println("Your total Bill is :  "+total);
                        }
                        else
                        {
                            System.out.print("Maaf Iya, Sir we dont have much Stock ! ");
                        }
                        break;
                    default:
                        System.out.print("Sorry, dont waste our time go a head !!");
                   }
                   break;
            case 2:
                System.out.print("||----WellCome To Grade & Scholarship Portion ----|| \n");

                System.out.print("1. For Check Your Grade \n");
                System.out.print("2. For Scholarships Updates \n");
                System.out.print("Choose What you want: ");
                options= input.nextInt();
                switch(options)
                {
                    case 1:
                        System.out.print("|| ---Wellcome to Grade Check Portion ---|| \n\n");

                        System.out.print("1. GPA Check \n");
                        System.out.print("2. Attendance Check \n");
                        int gradeCheckChoice;
                        System.out.print("What you want to Check : ");
                        gradeCheckChoice= input.nextInt();
                        switch(gradeCheckChoice)
                        {
                            case 1:
                                System.out.print("your Gpa is : 3.5 ");
                                break;
                            case 2:
                                System.out.print("Your Attendance is : 85% ");
                                break;
                            default:
                                System.out.print("Sorry, Server Error !!");
                        }
                        break;
                    case 2:
                        System.out.print("||-- Wellcome to Scholarship Information Portion----|| \n\n");
                         
                        System.out.print("1. Scholarship Percentage \n");
                        System.out.print("2. Requirements For Scholarship \n");
                        int scholarChoice;
                        System.out.print("Enter Your Choice : ");
                        scholarChoice= input.nextInt();
                        switch(scholarChoice)
                        {
                            case 1:
                                int marks;
                                double scholarshipPercentage1=100.00;
                                double scholarshipPercentage2=75.00;
                                double scholarshipPercentage3=50.00;
                                double scholarshipPercentage4=25.00;
                                System.out.print("Scholarship Percentage Is 100% !\n");
                                System.out.print("Enter Your Marks: ");
                                marks=input.nextInt();
                                if(marks>=90)
                                {
                                    System.out.print("Congrats, You got 100% Scholatship:" +scholarshipPercentage1);
                                }
                                else if(marks>=80 && marks<90)
                                {
                                    System.out.print("Congrats, You got 75% Scholatship:" +scholarshipPercentage2);
                                }
                                else if(marks>=70 && marks<80)
                                {
                                    System.out.print("Congrats, You got 50% Scholatship:" +scholarshipPercentage3);
                                }
                                else if(marks>=60 && marks<70)
                                {
                                    System.out.print("Congrats, You got 25% Scholatship:" +scholarshipPercentage4);
                                }
                                else 
                                {
                                    System.out.print("Sorry, You are not Eligible for Scholarship ! ");
                                }
                                break;
                            case 2:
                                System.out.print("||---Requirements For Scholarship---||\n\n");
                                System.out.print("You Have to 90% Plus Marks \n");
                                System.out.print("You Must Be SMA Graduated \n");
                                System.out.print("You Must Be Medically Fit \n");
                                break;
                            default:
                                System.out.print("Sorry, You Write Error !!");
                            } 
                            break;             
                    default:
                        System.out.print("Sorry, You Write Error !!");
                        }
                    break;
            case 3:
                int libraryChoice;
                System.out.print("Wellcome to Library Fine Calculator \n");

                System.out.print("1. Physics Book Fine Per Day(100) \n");
                System.out.print("2. Computer  Book Fine Per Day(200)\n");
                System.out.print("3. Math Book Fine Per Day(300) \n");
                System.out.print("4. Science Book Fine Per Day(400) \n");
                System.out.print("5. Pancasila Book Fine Per Day(500) \n");
                System.out.print("Enter your Book Which You Borrow: ");
                libraryChoice= input.nextInt();
                int dueDays;
                int totalFineOnBooks=0;
                switch(libraryChoice)
                {
                    case 1:
                        System.out.print("Enter number Delays Days:  ");
                        dueDays= input.nextInt();
                        if(dueDays>0)
                        { 
                           if(dueDays>=4)
                           {
                            totalFineOnBooks= dueDays*100 + (dueDays-4)*500;
                            System.out.println("Your Total With Extra Fine Is : "+totalFineOnBooks);
                           }
                           totalFineOnBooks= dueDays*100;
                           System.out.print("You total Fine : "+totalFineOnBooks);
                        }
                        break;
                    case 2:
                        System.out.print("Enter number Delays Days:  ");
                        dueDays= input.nextInt();
                        if(dueDays>0)
                        {
                            if(dueDays>=4)
                           {
                            totalFineOnBooks= dueDays*200 + (dueDays-4)*700;
                            System.out.println("Your Total With Extra Fine Is : "+totalFineOnBooks);
                           }
                           totalFineOnBooks= dueDays*200;
                           System.out.print("You total Fine : "+totalFineOnBooks);
                        }
                        break;
                    case 3:
                        System.out.print("Enter number Delays Days:  ");
                        dueDays= input.nextInt();
                        if(dueDays>0)
                        {
                            if(dueDays>=4)
                           {
                            totalFineOnBooks= dueDays*300 + (dueDays-4)*1000;
                            System.out.println("Your Total With Extra Fine Is : "+totalFineOnBooks);
                           }
                           totalFineOnBooks= dueDays*300;
                           System.out.print("You total Fine : "+totalFineOnBooks);
                        }
                        break;
                    case 4:
                        System.out.print("Enter number Delays Days:  ");
                        dueDays= input.nextInt();
                        if(dueDays>0)
                        {
                            if(dueDays>=4)
                           {
                            totalFineOnBooks= dueDays*400 + (dueDays-4)*1500;
                            System.out.println("Your Total  With Extra Fine Is : "+totalFineOnBooks);
                           }
                           totalFineOnBooks= dueDays*400;
                           System.out.print("You total Fine : "+totalFineOnBooks);
                        }
                        break;
                    case 5:
                        System.out.print("Enter number Delays Days:  ");
                        dueDays= input.nextInt();
                        if(dueDays>0)
                        {
                            if(dueDays>=4)
                           {
                            totalFineOnBooks= dueDays*500 + (dueDays-4)*2000;
                            System.out.println("Your Total wit Extra Fine Is : "+totalFineOnBooks);
                           }
                           totalFineOnBooks= dueDays*500;
                           System.out.print("You total Fine : "+totalFineOnBooks);
                        }
                        break;
                    default:
                        System.out.print("You  Dont borrow Any Book !");
                }
                break;
            case 4:
                int vehicleChoice;
                System.out.print("||----WellCome To Parking Fee System----|| \n");

                System.out.print("1. Cycle  (150) \n");
                System.out.print("2. MotorBike Fee (300) \n");
                System.out.print("3. Car  Fee (500) \n");
                System.out.print("4. Van Fee (700) \n");
                System.out.print("5. Bus Fee (1000)\n");

                System.out.print("Enter Your Vehicle Choice : ");
                vehicleChoice=input.nextInt();
                int parkAomunt=0;
                int parkTime;
                int vehicleQuantity;
                   switch(vehicleChoice)
                   {
                    case 1:
                        
                        System.out.print("Enter Your Vehicle Quantity: ");
                        vehicleQuantity= input.nextInt();
                        System.out.print("Enter Your Total Park Time: ");
                        parkTime= input.nextInt();

                        if(vehicleQuantity>0)
                        {
                            if(parkTime>6)
                            {
                                parkAomunt= vehicleQuantity*150 + (parkTime-6)*500;
                                System.out.println("Your Total Parking Fee with Fine: "+parkAomunt);
                            }
                            parkAomunt=vehicleQuantity*150;
                            System.out.print("The Total Fee For Your Parking: "+parkAomunt);
                        }
                        break;
                    case 2:
                        System.out.print("Enter Your Vehicle Quantity: ");
                        vehicleQuantity= input.nextInt();
                        System.out.print("Enter Your Total Park Time: ");
                        parkTime= input.nextInt();
                        if(vehicleQuantity>0)
                        {
                            if(parkTime>6)
                            {
                                parkAomunt= vehicleQuantity*300 + (parkTime-6)*700;
                                System.out.println("Your Total Parking Fee with Fine: "+parkAomunt);
                            }
                            parkAomunt=vehicleQuantity*300;
                            System.out.print("The Total Fee For Your Parking: "+parkAomunt);
                        }
                        break;
                    case 3:
                        System.out.print("Enter Your Vehicle Quantity: ");
                        vehicleQuantity= input.nextInt();
                        System.out.print("Enter Your Total Park Time: ");
                        parkTime= input.nextInt();
                        if(vehicleQuantity>0)
                        {
                            if(parkTime>6)
                            {
                                parkAomunt= vehicleQuantity*500 + (parkTime-6)*1000;
                                System.out.println("Your Total Parking Fee with Fine: "+parkAomunt);
                            }
                            parkAomunt=vehicleQuantity*500;
                            System.out.print("The Total Fee For Your Parking: "+parkAomunt);
                        }
                        break;
                    case 4:
                        System.out.print("Enter Your Vehicle Quantity: ");
                        vehicleQuantity= input.nextInt();
                        System.out.print("Enter Your Total Park Time: ");
                        parkTime= input.nextInt();
                        if(vehicleQuantity>0)
                        {
                            if(parkTime>6)
                            {
                                parkAomunt= vehicleQuantity*700 + (parkTime-6)*1500;
                                System.out.println("Your Total Parking Fee with Fine: "+parkAomunt);
                            }
                            parkAomunt=vehicleQuantity*700;
                            System.out.print("The Total Fee For Your Parking: "+parkAomunt);
                        }
                        break;
                    case 5:
                        System.out.print("Enter Your Vehicle Quantity: ");
                        vehicleQuantity= input.nextInt();
                        System.out.print("Enter Your Total Park Time: ");
                        parkTime= input.nextInt();
                        if(vehicleQuantity>0)
                        {
                            if(parkTime>6)
                            {
                                parkAomunt= vehicleQuantity*1000 + (parkTime-6)*2000;
                                System.out.println("Your Total Parking Fee with Fine: "+parkAomunt);
                            }
                            parkAomunt=vehicleQuantity*1000;
                            System.out.println("The Total Fee For Your Parking: "+parkAomunt);
                        }
                        break;
                    default:
                        System.out.print("Sorry, You Dont Park ANy vehicle !!");
                    break;
                   }
                   break;
            case 5:
                int electricChoice;
                 System.out.print("||--WellCome To Electricity/Internet Bill Portion --|| \n");

                 System.out.print("1. Electricity Portion\n ");
                System.out.print("2. Internet Portion \n ");
                System.out.print("Enter What you want to Check: ");
                electricChoice= input.nextInt();
                
                int electricBill=0;
                int internetBill=0;
                int oldBill;
                int currentBill;
                int oldBillInternet;
                int currentBillInternet;
                int monthsDue;
                int monthDueElect;
                switch(electricChoice)
                {
                    case 1:
                        
                        System.out.print("||---WellCome to Electric Bill Portion ---||\n");
                        System.out.print("Enter  Your Remaining Bill : ");
                        oldBill= input.nextInt();
                        System.out.print("Enter Your Current Month Bill: ");
                        currentBill= input.nextInt();
                        System.out.print("Enter The Number Of Due Months: ");
                        monthDueElect= input.nextInt();
                        if(oldBill>=15000)
                        {
                            if(monthDueElect>=2)
                            {
                               electricBill= (oldBill*2)+ currentBill;
                                System.out.println("The total Internet Bill With Your Late Fee: "+electricBill);
                            }
                        
                        electricBill= oldBill+ currentBill;
                        System.out.println("Your Total Bill Is : "+electricBill);
                        }  
                        break;
                    case 2:

                        System.out.print("||---WellCome to Internet Bill Portion ---||\n");
                        System.out.print("Enter  Your Remaining Bill : ");
                        oldBillInternet= input.nextInt();
                        System.out.print("Enter Your Current Month Bill: ");
                        currentBillInternet= input.nextInt();
                        System.out.print("Enter The Number Of Due Months: ");
                        monthsDue= input.nextInt();
                        if(oldBillInternet>=10000)
                        {
                            if(monthsDue>=2)
                            {
                                internetBill= (oldBillInternet*2)+ currentBillInternet;
                                System.out.println("The total Internet Bill With Your Late Fee: "+internetBill);
                            }
                        }
                        internetBill= oldBillInternet+ currentBillInternet;
                        System.out.println("Your Total Bill Is : "+internetBill);
                        break;
                    default:
                        System.out.print("You Dont Have Any Bills !!");
                break;
                }
                
             default:
                System.out.print("Sorry, You Write Error !!");         
            }
            input.close();
        }


    }
    

