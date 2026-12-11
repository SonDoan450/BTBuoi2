import java.util.Scanner;
public class SinhVien {

    String hoTen;
    int maSV;

    public SinhVien() {
        
    }
    


    public SinhVien(int maSV, String hoTen) {
        this.hoTen = hoTen;
        this.maSV = maSV;
    }

    void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap ma SV: ");
        this.maSV = sc.nextInt();
    }

    void hienthi() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Ma SV: " + this.maSV);
    }

    public static void main(String[] args) {
        SinhVien sv = new SinhVien();
        sv.nhap();
        sv.hienthi();
    }

}
