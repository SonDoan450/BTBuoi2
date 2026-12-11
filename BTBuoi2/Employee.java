import java.util.Scanner;

public class Employee {
    String hoTen;
    String cccd;

    // Constructor không tham số
    public Employee() {
    }

    // Constructor có tham số
    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    // Phương thức nhập
    public void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap CCCD: ");
        cccd = sc.nextLine();
    }

    // Phương thức xuất
    public void xuat() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }

    // Hàm main để kiểm tra
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.nhap();
        System.out.println("\nThong tin nhan vien:");
        emp.xuat();
    }
}