import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập bán kính: ");
        double radius = sc.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.printf("Diện tích hình tròn: %.2f", area);

        sc.close();
    }
}
