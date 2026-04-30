import java.util.*;
public class grade_avg {
    // calculate student grade averages using arrays
public static double average( int marks[]){
    int sum =0;
    for(int i=0; i < marks.length; i++){
        sum += marks[i];
    }
    return (double)sum / marks.length;
}
public static void main (String argss[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter number of subjects ");
    int n = sc.nextInt();
    int marks[]= new int[n];
    for(int i =0 ; i< n ; i++){
        System.out.print("enter marks of subject " + (i+1) + " :");
        marks[i] = sc.nextInt();
    }
    double avg = average(marks);
    System.out.println("average is "+ avg);
    if(avg >=80 && avg<= 100){
 System.out.println("grade A");
    }
    if(avg>=60 && avg < 80){
        System.out.println("grade B");
    }
   if(avg >= 40 && avg < 60){
    System.out.println("grade c");
   }
}
    
}
