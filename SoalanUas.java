import java.util.Scanner;

public class SoalanUAS {

    static String[] nama = new String[2];
    static String[] judul = new String[2];
    static String[] jenis = new String[2];
    static int[] hari = new int[2];
    static double[] totalBiaya = new double[2];
    static String[] kategori = new String[2];

    static int jumlahData = 0;

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilMenu();
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    inputData();
                    break;
                case 2:
                    tampilData();
                    break;
                case 3:
                    tampilRingkasan();
                    break;
                case 4:
                    keluar();
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);
    }

    static void tampilMenu() {
        System.out.println("=== MENU UTAMA ===");
        System.out.println("1. Mencatat Peminjaman Buku");
        System.out.println("2. Menampilkan Seluruh Data Peminjaman");
        System.out.println("3. Menampilkan Ringkasan Peminjaman");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    }

    static void inputData() {
        if (jumlahData >= 2) {
            System.out.println("Data peminjaman sudah penuh.");
            return;
        }

        for (int i = jumlahData; i < 2; i++) {
            System.out.println("Data Peminjaman ke-" + (i + 1));
            System.out.print("Nama Peminjam: ");
            nama[i] = input.nextLine();

            System.out.print("Judul Buku: ");
            judul[i] = input.nextLine();

            System.out.print("Jumlah Hari: ");
            hari[i] = input.nextInt();
            input.nextLine();

            System.out.print("Jenis Anggota (Siswa/Mahasiswa/Umum): ");
            jenis[i] = input.nextLine();

            totalBiaya[i] = hitungBiaya(jenis[i], hari[i]);
            kategori[i] = tentukanKategori(totalBiaya[i]);

            jumlahData++;
        }
    }

    static double hitungBiaya(String jenisAnggota, int lama) {
        double biayaPerHari = 0;

        if (jenisAnggota.equalsIgnoreCase("Siswa")) {
            biayaPerHari = 1000;
        } else if (jenisAnggota.equalsIgnoreCase("Mahasiswa")) {
            biayaPerHari = 1500;
        } else if (jenisAnggota.equalsIgnoreCase("Umum")) {
            biayaPerHari = 2000;
        }

        double total = biayaPerHari * lama;

        if (lama > 7) {
            total = total - (0.1 * total);
        }

        return total;
    }

    static String tentukanKategori(double biaya) {
        if (biaya < 10000) {
            return "Hemat";
        } else if (biaya <= 20000) {
            return "Standar";
        } else {
            return "Premium";     
        }
    }

    static void tampilData() {
        if (jumlahData == 0) {
            System.out.println("Data peminjaman belum tersedia.");
            return;
        }

        System.out.println("=== DATA PEMINJAMAN ===");
        for (int i = 0; i < jumlahData; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " | " + judul[i] + " | "
                    + jenis[i] + " | " + hari[i] + " hari | Rp" + totalBiaya[i]
                    + " | " + kategori[i]);
        }
    }

    static void tampilRingkasan() {
        if (jumlahData == 0) {
            System.out.println("Ringkasan belum dapat ditampilkan.");
            return;
        }

        double totalPendapatan = 0;
        int siswa = 0, mahasiswa = 0, umum = 0;

        for (int i = 0; i < jumlahData; i++) {
            totalPendapatan += totalBiaya[i];

            if (jenis[i].equalsIgnoreCase("Siswa")) {
                siswa++;
            } else if (jenis[i].equalsIgnoreCase("Mahasiswa")) {
                mahasiswa++;
            } else if (jenis[i].equalsIgnoreCase("Umum")) {
                umum++;
            }
        }

        System.out.println("=== RINGKASAN ===");
        System.out.println("Total Pendapatan: Rp" + totalPendapatan);
        System.out.println("Jumlah Siswa: " + siswa);
        System.out.println("Jumlah Mahasiswa: " + mahasiswa);
        System.out.println("Jumlah Umum: " + umum);
    }

    static void keluar() {
        System.out.println("Terima kasih! Sampai Jumpa Kembali!.");
        System.out.println("Total data peminjaman: " + jumlahData);
    }
}
