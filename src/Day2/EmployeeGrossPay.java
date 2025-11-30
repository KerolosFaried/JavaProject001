package Day2;

import java.util.Scanner;

public class EmployeeGrossPay {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter your working hours");
        int hours=scanner.nextInt();
        while (hours>40){
            System.out.println("Enter number between 1 and 40");
            hours=scanner.nextInt();
        }
        int salary=hours*15;
        System.out.println("Your salary is "+salary);
        scanner.close();
    }
}
