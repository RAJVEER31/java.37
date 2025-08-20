import java.util.Scanner;
public class StringOperations {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String n = sc.nextLine();
        System.out.println("orignal string is "+n);
        String reverse = new StringBuilder(n).reverse().toString();
        System.out.println(reverse);
    }
}