import java.util.Scanner;

public class HCN {
    int dai;
    int rong;

    // Constructor không tham số
    public HCN() {
        dai = 0;
        rong = 0;
    }

    // Constructor có tham số
    public HCN(int dai, int rong) {
        this.dai = dai;
        this.rong = rong;
    }

    // Nhập chiều dài và chiều rộng
    public void nhap_hcn() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        dai = sc.nextInt();

        System.out.print("Nhap chieu rong: ");
        rong = sc.nextInt();
    }

    // Tính diện tích
    public int dien_tich() {
        return dai * rong;
    }

    // Kiểm tra hình vuông hay hình chữ nhật
    public void isSquare() {
        if (dai == rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    // Hàm main
    public static void main(String[] args) {
        HCN hcn = new HCN();

        hcn.nhap_hcn();

        System.out.println("Dien tich HCN = " + hcn.dien_tich());

        hcn.isSquare();
    }
}