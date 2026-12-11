import java.util.Scanner;
public class Point {
    int x;
    int y;

    public Point() {
        this.x = 0;
        this.y = 0;
        
    }

    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap x: ");
        this.x = sc.nextInt();
        System.out.print("Nhap y: ");
        this.y = sc.nextInt();
    }

    void hien_thi() {
        System.out.print("Toa do : ");
        System.out.print("(x,y) = (" + x + ", " + y + ")\n");
    }

    public static void main(String[] args) {

        Point p1 = new Point();

        p1.hien_thi();

        p1.khoi_gan(3, 5);
        p1.hien_thi();

        p1.di_chuyen(2, 5);
        p1.hien_thi();
    }
}