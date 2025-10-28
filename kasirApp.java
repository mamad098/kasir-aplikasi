
import java.util.Scanner;

public class kasirApp {

    // Scanner untuk membaca input dari user
    static Scanner input = new Scanner(System.in);

    // Array untuk menyimpan data barang yang tersedia di toko
    // Menggunakan array parallel dimana index yang sama pada tiap array merepresentasikan satu barang
    static String[] namaBarang = new String[] {"Pensil", "Buku", "Penghapus", "Penggaris"}; // Menyimpan nama barang
    static int[] hargaBarang = new int[] {2000, 5000, 1500, 3000};                         // Menyimpan harga per barang
    static int[] stokBarang = new int[] {10, 15, 20, 25};                                  // Menyimpan jumlah stok barang

    // Array untuk menyimpan barang yang ada di keranjang belanja
    static String[] keranjangBarang = new String[10];    // Menyimpan nama barang di keranjang
    static int[] keranjangJumlah = new int[10];         // Menyimpan jumlah barang yang dibeli
    static int[] keranjangHarga = new int[10];          // Menyimpan harga satuan barang
    static int jumlahBarangDiKeranjang = 0;             // Menghitung jumlah jenis barang di keranjang
    

    // Method utama yang akan dijalankan pertama kali
    public static void main(String[] args) {
        // Loop tak terbatas agar program terus berjalan sampai user memilih untuk keluar
        while(true) {
            menu();
        }
    }

    // Method untuk menampilkan menu utama dan memproses pilihan user
    public static void menu() {
        System.out.println("\n=== APLIKASI KASIR SEDERHANA ===");
        System.out.println("1. Tambah ke Keranjang");
        System.out.println("2. Hapus dari Keranjang");
        System.out.println("3. Tampilkan Keranjang");
        System.out.println("4. Bayar");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
        
        String pilihan = input.nextLine();
        switch(pilihan) {
            case "1":
                tambahBarang();
                break;
            case "2":
                hapusBarang();
                break;
            case "3":
                tampilkanKeranjang();
                break;
            case "4":
                bayar();
                break;
            case "5":
                System.out.println("Terima kasih telah menggunakan aplikasi kasir.");
                System.exit(0);
            default:
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
        }
    }

    public static void input() {
        System.out.print("Pilih menu: ");
        input.nextLine();
    }


    // Method untuk menambahkan barang ke keranjang belanja
    public static void tambahBarang() {
        // Tampilkan daftar barang yang tersedia
        System.out.println("\nDaftar Barang:");
        System.out.println("=====================================");
        System.out.println(" No | Nama Barang | Harga | Stok");
        System.out.println("=====================================");
        // Loop untuk menampilkan setiap barang beserta detailnya
        for (int i = 0; i < namaBarang.length; i++) {
            if (namaBarang[i] != null) {
                // Printf untuk format tampilan yang rapi dengan alignment
                // %2d : angka dengan lebar 2 karakter
                // %-11s : string rata kiri dengan lebar 11 karakter
                System.out.printf(" %2d | %-11s | %5d | %4d\n", i + 1, namaBarang[i], hargaBarang[i], stokBarang[i]);
            } 
        }
        
        System.out.print("\nPilih nomor barang (1-" + namaBarang.length + "): ");
        int pilihan = Integer.parseInt(input.nextLine()) - 1;
        
        if (pilihan >= 0 && pilihan < namaBarang.length) {
            if (stokBarang[pilihan] > 0) {
                System.out.print("Jumlah yang dibeli (max " + stokBarang[pilihan] + "): ");
                int jumlah = Integer.parseInt(input.nextLine());
                
                if (jumlah > 0 && jumlah <= stokBarang[pilihan]) {
                    keranjangBarang[jumlahBarangDiKeranjang] = namaBarang[pilihan];
                    keranjangJumlah[jumlahBarangDiKeranjang] = jumlah;
                    keranjangHarga[jumlahBarangDiKeranjang] = hargaBarang[pilihan];
                    stokBarang[pilihan] -= jumlah;
                    jumlahBarangDiKeranjang++;
                    System.out.println("Barang berhasil ditambahkan ke keranjang!");
                } else {
                    System.out.println("Jumlah tidak valid!");
                }
            } else {
                System.out.println("Maaf, stok barang habis!");
            }
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    // Method untuk menghapus barang dari keranjang belanja
    public static void hapusBarang() {
        // Cek apakah keranjang kosong
        if (jumlahBarangDiKeranjang == 0) {
            System.out.println("Keranjang masih kosong!");
            return;
        }

        // Tampilkan isi keranjang agar user bisa memilih yang mau dihapus
        tampilkanKeranjang();
        System.out.print("\nPilih nomor barang yang akan dihapus (1-" + jumlahBarangDiKeranjang + "): ");
        // Kurangi 1 karena array dimulai dari index 0
        int pilihan = Integer.parseInt(input.nextLine()) - 1;

        if (pilihan >= 0 && pilihan < jumlahBarangDiKeranjang) {
            // Kembalikan stok
            for (int i = 0; i < namaBarang.length; i++) {
                if (namaBarang[i].equals(keranjangBarang[pilihan])) {
                    stokBarang[i] += keranjangJumlah[pilihan];
                    break;
                }
            }

            // Geser array untuk menghapus item
            for (int i = pilihan; i < jumlahBarangDiKeranjang - 1; i++) {
                keranjangBarang[i] = keranjangBarang[i + 1];
                keranjangJumlah[i] = keranjangJumlah[i + 1];
                keranjangHarga[i] = keranjangHarga[i + 1];
            }
            jumlahBarangDiKeranjang--;
            System.out.println("Barang berhasil dihapus dari keranjang!");
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }

    // Method untuk menampilkan isi keranjang belanja dan total harga
    public static void tampilkanKeranjang() {
        // Cek apakah keranjang kosong
        if (jumlahBarangDiKeranjang == 0) {
            System.out.println("\nKeranjang masih kosong!");
            return;
        }

        // Tampilkan header tabel keranjang
        System.out.println("\nIsi Keranjang:");
        System.out.println("======================================");
        System.out.println(" No | Nama Barang | Jumlah | Total");
        System.out.println("======================================");
        // Variabel untuk menyimpan total belanja keseluruhan
        int totalBelanja = 0;
        
        for (int i = 0; i < jumlahBarangDiKeranjang; i++) {
            int total = keranjangJumlah[i] * keranjangHarga[i];
            System.out.printf(" %2d | %-11s | %6d | %,d\n", 
                i + 1, keranjangBarang[i], keranjangJumlah[i], total);
            totalBelanja += total;
        }
        System.out.println("======================================");
        System.out.printf("Total Belanja: Rp %,d\n", totalBelanja);
    }

    // Method untuk memproses pembayaran
    public static void bayar() {
        // Cek apakah ada barang yang akan dibayar
        if (jumlahBarangDiKeranjang == 0) {
            System.out.println("\nKeranjang masih kosong!");
            return;
        }

        // Tampilkan keranjang agar user bisa melihat total yang harus dibayar
        tampilkanKeranjang();
        System.out.print("\nMasukkan jumlah uang: Rp ");
        // Baca input jumlah uang dari user
        int uang = Integer.parseInt(input.nextLine());
        
        int totalBelanja = 0;
        for (int i = 0; i < jumlahBarangDiKeranjang; i++) {
            totalBelanja += keranjangJumlah[i] * keranjangHarga[i];
        }

        if (uang >= totalBelanja) {
            int kembalian = uang - totalBelanja;
            System.out.println("Total Belanja  : Rp " + String.format("%,d", totalBelanja));
            System.out.println("Uang Dibayar  : Rp " + String.format("%,d", uang));
            System.out.println("Kembalian     : Rp " + String.format("%,d", kembalian));
            System.out.println("\nTerima kasih telah berbelanja!");
            
            // Reset keranjang
            jumlahBarangDiKeranjang = 0;
        } else {
            System.out.println("Maaf, uang tidak mencukupi!");
        }
    }




}