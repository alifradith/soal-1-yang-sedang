import java.util.Scanner;
public class sedang1 {
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Meminta input bilangan bulat positif dari pengguna
        System.out.print("Masukkan bilangan bulat positif: ");
        int n = scanner.nextInt();

        // Mengecek apakah bilangan positif
        if (n < 0) {
            System.out.println("Bilangan harus positif.");
        } else {
            // Menghitung faktorial
            long faktorial = 1;
            for (int i = 1; i <= n; i++) {
                faktorial *= i;
            }

            // Menampilkan hasil
            System.out.println("Faktorial dari " + n + " adalah " + faktorial);
        }

        scanner.close();
    }
}


