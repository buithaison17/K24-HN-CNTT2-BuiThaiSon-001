import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> expense = new ArrayList<>();
        System.out.print("Nhap so ngay: ");
        int n = sc.nextInt();
        double total = 0;
        // Kiểm tra điều kiện và nhập dữ liệu
        if (n <= 0) {
            System.out.println("Loi: So luong phan tu khong hop le");
            sc.close();
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap chi tieu ngay %d: ", i + 1);
            Double num = sc.nextDouble();
            expense.add(num);
            // Tính tổng
            total += num;
        }
        // Tìm ngày có mức chi tiêu cao nhất
        double expenseMax = expense.get(0);
        int dayMax = 0;
        for (int i = 0; i < expense.size(); i++) {
            if (expense.get(i) > expenseMax) {
                expenseMax = expense.get(i);
                dayMax = i + 1;
            }
        }
        // Tìm ngày có mức chi tiêu thấp nhất
        double expenseMin = expense.get(0);
        int dayMin = 0;
        for (int i = 0; i < expense.size(); i++) {
            if (expense.get(i) < expenseMin) {
                expenseMin = expense.get(i);
                dayMin = i + 1;
            }
        }
        // Tính trung bình
        double avgExpense = total / expense.size();
        // Số ngày vượt trung bình
        int dayBiggerAvg = 0;
        for (int i = 0; i < expense.size(); i++) {
            if (expense.get(i) > avgExpense) {
                dayBiggerAvg++;
            }
        }
        // In kết quả
        System.out.printf("Tong chi tieu: %.2f\n", total);
        System.out.printf("Chi tieu tieu cao nhat: %.2f (Ngay %d)\n", expenseMax, dayMax);
        System.out.printf("Chi tieu tieu thap nhat: %.2f (Ngay %d)\n", expenseMin, dayMin);
        System.out.printf("Trung binh / ngay: %.2f\n", avgExpense);
        System.out.printf("So ngay vuot trung binh: %d\n", dayBiggerAvg);
        sc.close();
    }
}