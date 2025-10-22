import java.util.*;

public class vd13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chuỗi a: ");
        String a = sc.nextLine();
        System.out.print("Chuỗi b: ");
        String b = sc.nextLine();
        System.out.println(a.equals(b) ? "a bằng b" : "a khác b");
        sc.close();
    }
}
