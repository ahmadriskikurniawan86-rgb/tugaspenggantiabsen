import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("=== Program Hitung Bangun Ruang ===");
            System.out.println("1. Balok");
            System.out.println("2. Kubus");
            System.out.println("3. Bola");
            System.out.println("4. Keluar");
            System.out.print("Pilih bangun ruang: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang: ");
                    double p = input.nextDouble();
                    System.out.print("Masukkan lebar: ");
                    double l = input.nextDouble();
                    System.out.print("Masukkan tinggi: ");
                    double t = input.nextDouble();
                    Balok balok = new Balok(p, l, t);
                    balok.tampilkanHasil();
                    break;

                case 2:
                    System.out.print("Masukkan sisi: ");
                    double s = input.nextDouble();
                    Kubus kubus = new Kubus(s);
                    kubus.tampilkanHasil();
                    break;

                case 3:
                    System.out.print("Masukkan jari-jari: ");
                    double r = input.nextDouble();
                    Bola bola = new Bola(r);
                    bola.tampilkanHasil();
                    break;

                case 4:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            System.out.println();
        } while (pilihan != 4);

        input.close();
    }
}
