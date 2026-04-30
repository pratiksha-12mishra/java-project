import java.util.*;
public class grid{

    // display 3*3 number grid using array and check if number exists 

public static void grid(int arr[][] , int key){
    for(int i =0 ; i< 3 ; i++){
        for(int j=0; j<3;j++){
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }
    boolean found = false;
 for(int i =0 ; i< 3 ; i++){
    for(int j=0 ; j<3 ; j++){
        if(arr[i][j] == key ){
            found = true;
        
    }}
 }
 if (found){
    System.out.println("number exist on grid");
 }
 else{System.out.println("doesn't exist on grid");}
}  

public static void main (String args[]){
    int arr[][] = {
        {1 ,2 ,3 } , {5 ,7 ,8} , {4 ,6 ,9}};
    Scanner sc = new Scanner(System.in);
    System.out.print("enter key to find :");
    int key = sc.nextInt();
    grid(arr, key);
}}
 
