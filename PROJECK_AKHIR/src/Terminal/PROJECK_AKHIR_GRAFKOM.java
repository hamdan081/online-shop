package Terminal;

import java.util.Scanner;

public class PROJECK_AKHIR_GRAFKOM {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n===== PROJEK AKHIR GRAFIKA KOMPUTER =====");
            System.out.println("1. DDA (Digital Differential Analyzer)");
            System.out.println("2. Bresenham Circle");
            System.out.println("3. Transformasi 2D (Translasi)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    dda();
                    break;
                case 2:
                    bresenhamCircle();
                    break;
                case 3:
                    translasi();
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);
    }

    // =====================
    // DDA
    // =====================
    public static void dda() {

        System.out.println("\n=== DDA ===");

        System.out.print("Masukkan x1 : ");
        int x1 = input.nextInt();

        System.out.print("Masukkan y1 : ");
        int y1 = input.nextInt();

        System.out.print("Masukkan x2 : ");
        int x2 = input.nextInt();

        System.out.print("Masukkan y2 : ");
        int y2 = input.nextInt();

        int dx = x2 - x1;
        int dy = y2 - y1;

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        double xIncrement = (double) dx / steps;
        double yIncrement = (double) dy / steps;

        double x = x1;
        double y = y1;

        System.out.println("\nHasil Perhitungan:");
        System.out.println("dx = " + dx);
        System.out.println("dy = " + dy);
        System.out.println("steps = " + steps);

        System.out.println("\nTitik-Titik Garis:");

        for (int i = 0; i <= steps; i++) {
            System.out.printf("(%.0f , %.0f)%n", x, y);

            x += xIncrement;
            y += yIncrement;
        }
    }

    // =====================
    // BRESENHAM CIRCLE
    // =====================
    public static void bresenhamCircle() {

        System.out.println("\n=== BRESENHAM CIRCLE ===");

        System.out.print("Masukkan titik pusat X : ");
        int xc = input.nextInt();

        System.out.print("Masukkan titik pusat Y : ");
        int yc = input.nextInt();

        System.out.print("Masukkan radius : ");
        int r = input.nextInt();

        int x = 0;
        int y = r;

        int d = 3 - (2 * r);

        System.out.println("\nTitik-Titik Lingkaran:");

        while (x <= y) {

            System.out.println("(" + (xc + x) + "," + (yc + y) + ")");
            System.out.println("(" + (xc - x) + "," + (yc + y) + ")");
            System.out.println("(" + (xc + x) + "," + (yc - y) + ")");
            System.out.println("(" + (xc - x) + "," + (yc - y) + ")");

            System.out.println("(" + (xc + y) + "," + (yc + x) + ")");
            System.out.println("(" + (xc - y) + "," + (yc + x) + ")");
            System.out.println("(" + (xc + y) + "," + (yc - x) + ")");
            System.out.println("(" + (xc - y) + "," + (yc - x) + ")");

            if (d < 0) {
                d = d + (4 * x) + 6;
            } else {
                d = d + 4 * (x - y) + 10;
                y--;
            }

            x++;
        }
    }

    // =====================
    // TRANSFORMASI 2D
    // =====================
    public static void translasi() {

        System.out.println("\n=== TRANSFORMASI 2D (TRANSLASI) ===");

        System.out.print("Masukkan koordinat X : ");
        int x = input.nextInt();

        System.out.print("Masukkan koordinat Y : ");
        int y = input.nextInt();

        System.out.print("Masukkan Tx : ");
        int tx = input.nextInt();

        System.out.print("Masukkan Ty : ");
        int ty = input.nextInt();

        int xBaru = x + tx;
        int yBaru = y + ty;

        System.out.println("\nSebelum Translasi");
        System.out.println("(" + x + "," + y + ")");

        System.out.println("\nSetelah Translasi");
        System.out.println("(" + xBaru + "," + yBaru + ")");
    }
}