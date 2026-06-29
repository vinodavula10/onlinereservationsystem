import java.util.Scanner;
public class evenorodd {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number");
        int num = scanner.nextInt();
        if( num % 2 == 0){
            System.out.println("given number is even");
        }else{
            System.out.println("given number is odd");
        }
        scanner.close();
    }
    
}
