import java.util.*;

public class vd5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập điểm: ");
        double score = sc.nextDouble();
        System.out.println((score >= 0 && score <= 10) ? "Hợp lý" : "Không hợp lý");
        sc.close();
    }
}
