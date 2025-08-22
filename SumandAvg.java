import java.util.*;
public class SumandAvg {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the marks of subject 1:");
    int sub1 = sc.nextInt();
    System.out.println("Enter the marks of subject 2:");
    int sub2 = sc.nextInt();
    System.out.println("Enter the marks of subject 3:");
    int sub3 = sc.nextInt();
    int Sum = sub1+sub2+sub3;
    Double Average = Sum/3.0;
    System.out.println("The sum of all the marks are:"+Sum);
    System.out.println("The average of all the marks is:"+Average);

}

}
