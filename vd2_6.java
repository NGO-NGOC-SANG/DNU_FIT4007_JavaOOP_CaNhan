import java.util.*;

public class vd6 {
    static boolean tamGiac(double a, double b, double c){
        return a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        double a = sc.nextDouble();
        System.out.print("b = ");
        double b = sc.nextDouble();
        System.out.print("c = ");
        double c = sc.nextDouble();
        System.out.println(tamGiac(a,b,c) ? "Là 3 cạnh của tam giác" : "Không phải 3 cạnh tam giác");
        sc.close();
    }
}
