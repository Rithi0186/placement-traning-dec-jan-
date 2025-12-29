import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number:");
    int r = sc.nextInt();
    float pi =3.144f;
    float area = pi*r*r;
    System.err.println("Area:"+area);
    }
}
//default decimal type is double .so use f in decimal value to convert as float value