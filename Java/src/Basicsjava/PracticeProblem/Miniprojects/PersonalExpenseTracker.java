package Basicsjava.PracticeProblem.Miniprojects;


import java.util.Scanner;

public class PersonalExpenseTracker {

    static void sayHello(){
        System.out.println("Hello world");
    }

    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        sayHello();

        System.out.println("How many expenses do you want to enter?");
        int numberOfExpenses=scanner.nextInt();

        while (numberOfExpenses<=0){
            System.out.println("Please enter a valid number");
            numberOfExpenses=scanner.nextInt();
        }

        double[] expenses=new double[numberOfExpenses];
        System.out.println("You can enter " + numberOfExpenses + " expenses.");

        for (int i=0;i<expenses.length;i++){
            System.out.println("Enter the expense "+(i+1)+":");
            expenses[i]=scanner.nextDouble();

            while (expenses[i]<=0){
                System.out.println("Please enter a valid expense "+(i+1)+":");
                expenses[i]=scanner.nextDouble();
            }
        }

        double total=0;

        for (int i=0;i<expenses.length;i++){
            total+=expenses[i];
        }

        System.out.println("Total expenses: "+total);

        double averageOfExpenses=total/numberOfExpenses;
        System.out.println("Average expenses: "+averageOfExpenses);

        double highestExpenses=expenses[0];

        for (int i=0;i<expenses.length;i++){

            if (expenses[i]>highestExpenses){
                highestExpenses=expenses[i];
            }
        }

        System.out.println("Highest expenses: "+highestExpenses);

        double lowestExpenses=expenses[0];

        for (int i=0;i<expenses.length;i++){

            if (expenses[i]<lowestExpenses){
                lowestExpenses=expenses[i];
            }
        }

        System.out.println("Lowest expenses: "+lowestExpenses);

        System.out.println("####List of expenses####");

        for (int i=0;i<expenses.length;i++){
            System.out.printf("Expenses "+(i+1)+": "+expenses[i]);
        }



        scanner.close();
    }

}
