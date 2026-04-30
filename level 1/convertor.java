import java.util.*;
public class convertor {
//  create a temperature convertor celsius to fahrenheit
public static double convertor(double celsius){
    return ((9.0/5.0) * celsius) + 32;
    
}
public static void main (String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter temperature in celsius :");
    double celsius = sc.nextDouble();
    double fahrenheit = convertor(celsius);
    System.out.println("fahrenheit temperature is " + fahrenheit);
}
}
