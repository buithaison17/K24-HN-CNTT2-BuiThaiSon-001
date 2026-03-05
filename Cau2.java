import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> nums = new ArrayList<>();
        Map<Integer, Integer> frequently = new HashMap<>();
        System.out.print("Nhap so phan tu: ");
        int n = sc.nextInt();
        // Kiểm tra và nhập dữ liệu
        if (n <= 0) {
            System.out.println("Loi: So phan tu khong hop le");
            sc.close();
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap phan tu thu %d: ", i + 1);
            int num = sc.nextInt();
            nums.add(num);
        }
        // Đếm tần xuất
        for (Integer integer : nums) {
            // Kiểm tra nếu chưa xuất hiện thì đánh dấu xuất hiện 1 lần
            if (!frequently.containsKey(integer)) {
                frequently.put(integer, 1);
            } else {
                // Tăng số lần xuất hiện lên 1 nếu đã xuất hiện trước đó
                frequently.put(integer, frequently.get(integer) + 1);
            }
        }
        // In kết quả
        for (Map.Entry<Integer, Integer> entry : frequently.entrySet()) {
            System.out.printf("So %d xuat hien: %d lan\n", entry.getKey(), entry.getValue());
        }
        sc.close();
    }
}
