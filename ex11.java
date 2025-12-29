import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("Enter a character:");
    char c =sc.next().charAt(0);
    int no =c;//implicit conversion 
    System.out.println("Num : " + no);
    }
}
