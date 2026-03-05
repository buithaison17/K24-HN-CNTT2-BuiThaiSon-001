import java.util.Scanner;
import java.util.Stack;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stacks = new Stack<>();
        // Nhập dữ liệu và kiểm tra
        System.out.print("Nhap so muon chuyen doi: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Loi: khong duoc nhap so am");
            sc.close();
            return;
        } else if (n == 0) {
            System.out.println(0);
        }
        // Chuyển đổi thành số ở hệ nhị phân
        while (n != 0) {
            int temp = n % 2;
            stacks.push(temp);
            n = n / 2;
        }
        // In kết quả
        for (int i = stacks.size(); i > 0; i--) {
            System.out.print(stacks.pop());
        }
        sc.close();
    }
}
