import java.util.*;

public class vd8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên của bạn: ");
        String name = sc.nextLine();
        System.out.println("Độ dài tên = " + name.length());
        sc.close();
    }
}
