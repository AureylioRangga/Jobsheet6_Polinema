import java.util.Scanner;

public class CaseMethod1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        // Deklarasi variabel
            String hasilHuruf1, hasilHuruf2, keterangan1, keterangan2;

        // Mengambil input nama dan NIM mahasiswa dari pengguna
            System.out.println("===== INPUT DATA MAHASISWA =====");
            System.out.print("Masukkan Nama Mahasiswa : ");
            String nama = masukan.nextLine();

            System.out.print("Masukkan NIM Mahasiswa  : ");
            String nim = masukan.nextLine();

        // Input nilai UTS, UAS Mata Kuliah 1 
            System.out.println("\n--- Mata Kuliah 1 : Algoritma dan Pemrograman ---");
           
            System.out.print("Masukkan Nilai UTS   : ");
            int uts1 = masukan.nextInt();

            System.out.print("Masukkan Nilai UAS   : ");
            int uas1 = masukan.nextInt();

            System.out.print("Masukkan Nilai Tugas : ");
            int tugas1 = masukan.nextInt();

        // Input nilai UTS, UAS Mata Kuliah 2
            System.out.println("\n--- Mata Kuliah 2 : Struktur Data ---");
           
            System.out.print("Masukkan Nilai UTS   : ");
            int uts2 = masukan.nextInt();
            
            System.out.print("Masukkan Nilai UAS   : ");
            int uas2 = masukan.nextInt();

            System.out.print("Masukkan Nilai Tugas : ");
            int tugas2 = masukan.nextInt();

        //  Hitung Nilai Akhir
            double akhir1 = (tugas1 * 0.3) + (uts1 * 0.3) + (uas1 * 0.4);
            double akhir2 = (tugas2 * 0.3) + (uts2 * 0.3) + (uas2 * 0.4);


        
    }
}