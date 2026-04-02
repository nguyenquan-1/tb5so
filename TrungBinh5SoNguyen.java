import java.util.Scanner;

public class TrungBinh5SoNguyen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c, d, e;
        int tong;
        double tb;

        System.out.print("Nhập số nguyên thứ nhất: ");
        a = sc.nextInt();

        System.out.print("Nhập số nguyên thứ hai: ");
        b = sc.nextInt();

        System.out.print("Nhập số nguyên thứ ba: ");
        c = sc.nextInt();

        System.out.print("Nhập số nguyên thứ tư: ");
        d = sc.nextInt();

        System.out.print("Nhập số nguyên thứ năm: ");
        e = sc.nextInt();

        tong = a + b + c + d + e;
        tb = tong / 5.0;

        System.out.println("Giá trị trung bình của 5 số nguyên là: " + tb);

        sc.close();
    }
}