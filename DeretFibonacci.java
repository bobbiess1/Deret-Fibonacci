package tugasPROGDAS;
import java.util.Scanner;

public class DeretFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===PROGRAM DERET FIBONACCI KELOMPOK 01===");
        System.out.print("Masukkan jumlah angka dalam deret Fibonacci: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
        } else {
            int a = 0, b = 1;
            System.out.print("Deret Fibonacci: ");
            for (int i = 1; i <= n; i++) {
                System.out.print(a + " ");
                int next = a + b;
                a = b;
                b = next;
            }
            System.out.println();
        }
        scanner.close();
    }
}
