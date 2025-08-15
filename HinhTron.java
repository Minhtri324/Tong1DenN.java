import java.util.Scanner;

public class HinhTron {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập bán kính r: ");
        double r = sc.nextDouble();
        double dientich = Math.PI * r * r;
        System.out.println("Diện tích hình tròn = " + dientich);
        sc.close();
    }
}
