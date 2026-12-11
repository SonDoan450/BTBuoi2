import java.util.Scanner;

public class PhepTinh {
    int x;
    int y;

    // Constructor nhận 2 tham số
    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phương thức tính tổng
    public int tinhTong() {
        return x + y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap x: ");
        int x = sc.nextInt();

        System.out.print("Nhap y: ");
        int y = sc.nextInt();

        PhepTinh pt = new PhepTinh(x, y);

        System.out.println("Tong = " + pt.tinhTong());
    }
}