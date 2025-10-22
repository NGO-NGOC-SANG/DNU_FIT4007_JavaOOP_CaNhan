import java.util.*;

public class vd5 {
    public static void main(String[] args) {
        final int NAM_TINH = 2023;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tuổi: ");
        int tuoi = sc.nextInt();
        int namSinh = NAM_TINH - tuoi;
        System.out.println("Năm sinh (ước tính) = " + namSinh);
        sc.close();
    }
}
