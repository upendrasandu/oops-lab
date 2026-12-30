import java.util.Scanner;

class lab2a {
    public static void main(String args[]) {
    	
        Scanner input = new Scanner(System.in);
    	//Taking restaurant name
        System.out.print("Enter Restaurant Name:");
        String rname = input.next();
        //Taking Total bill amount
        System.out.print("Enter Total Bill Amount:");
        Float bill_amount = input.nextFloat();
         //Taking Tip Percentage
        System.out.print("Enter the Tip percentage:");
        int tip_percentage = input.nextInt();
        //Number of people
        System.out.print("Enter No.of people:");
        int people = input.nextInt();
        float final_bill = bill_amount+tip_percentage*bill_amount/100;
        float price_per_person = final_bill/people;
        System.out.println("Receipt");
        System.out.println("Restaurant:"+ rname);
        System.out.println("Total bill amount:"+ bill_amount);
        System.out.println("Tip percentage:"+ tip_percentage);
        System.out.println("No. of people:"+ people);
        System.out.println("Final Bill Amount: "+ final_bill);
        System.out.println("Price for each person: "+ price_per_person);

    }
}