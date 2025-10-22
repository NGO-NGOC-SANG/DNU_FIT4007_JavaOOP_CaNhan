import java.util.*;

public class vd14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chuỗi a: ");
        String a = sc.nextLine();
        System.out.print("Chuỗi b: ");
        String b = sc.nextLine();
        if (a.length() >= b.length()) System.out.println(a);
        else System.out.println(b);
        sc.close();
    }
}
