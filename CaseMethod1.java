import java.util.Scanner;

public class CaseMethod1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        // Deklarasi variabel
            String hasilHuruf1, hasilHuruf2, keterangan1, keterangan2;

        // Mengambil input nama dan NIM mahasiswa dari pengguna
            System.out.println("===== INPUT DATA MAHASISWA =====");
            System.out.print("Masukkan Nama Mahasiswa : ");
            String nama = input.nextLine();

            System.out.print("Masukkan NIM Mahasiswa  : ");
            String nim = input.nextLine();

         // Input nilai UTS, UAS Mata Kuliah 1 
            System.out.println("\n--- Mata Kuliah 1 : Algoritma dan Pemrograman ---");
           
            System.out.print("Masukkan Nilai UTS   : ");
            int uts1 = input.nextInt();

            System.out.print("Masukkan Nilai UAS   : ");
            int uas1 = input.nextInt();

            System.out.print("Masukkan Nilai Tugas : ");
            int tugas1 = input.nextInt();

        // Input nilai UTS, UAS Mata Kuliah 2
            System.out.println("\n--- Mata Kuliah 2 : Struktur Data ---");
           
            System.out.print("Masukkan Nilai UTS   : ");
            int uts2 = input.nextInt();
            
            System.out.print("Masukkan Nilai UAS   : ");
            int uas2 = input.nextInt();

            System.out.print("Masukkan Nilai Tugas : ");
            int tugas2 = input.nextInt();

        //  Hitung Nilai Akhir
            double akhir1 = (tugas1 * 0.3) + (uts1 * 0.3) + (uas1 * 0.4);
            double akhir2 = (tugas2 * 0.3) + (uts2 * 0.3) + (uas2 * 0.4);

        //  Konversi Nilai ke Huruf dan Status 
        if (akhir1 >= 80) {
            hasilHuruf1 = "A";
            keterangan1 = "LULUS";
        } else if (akhir1 >= 70) {
            hasilHuruf1 = "B";
            keterangan1 = "LULUS";
        } else if (akhir1 >= 60) {
            hasilHuruf1 = "C";
            keterangan1 = "LULUS";
        } else if (akhir1 >= 50) {
            hasilHuruf1 = "D";
            keterangan1 = "TIDAK LULUS";
        } else {
            hasilHuruf1 = "E";
            keterangan1 = "TIDAK LULUS";
        }

        if (akhir2 >= 80) {
            hasilHuruf2 = "A";
            keterangan2 = "LULUS";
        } else if (akhir2 >= 70) {
            hasilHuruf2 = "B";
            keterangan2 = "LULUS";
        } else if (akhir2 >= 60) {
            hasilHuruf2 = "C";
            keterangan2 = "LULUS";
        } else if (akhir2 >= 50) {
            hasilHuruf2 = "D";
            keterangan2 = "TIDAK LULUS";
        } else {
            hasilHuruf2 = "E";
            keterangan2 = "TIDAK LULUS";
        }

        // Hitung Status Semester (Nested If)
            double rataRataSemester = (akhir1 + akhir2) / 2;
            String statusSemester;

            if (keterangan1.equals("LULUS") && keterangan2 .equals("LULUS")) {
            if (rataRataSemester >= 70) {
                statusSemester = "LULUS";
            } else {
                statusSemester = "TIDAK LULUS";
            }
            } else {
            statusSemester = "TIDAK LULUS";
            }

         //  Menampilkan laporan hasil penilaian mahasiswa
            System.out.println("\n=========== HASIL PENILAIAN AKADEMIK ===========");
            System.out.println("Nama Mahasiswa : " + nama);
            System.out.println("NIM  Mahasiswa : " + nim);

            System.out.println("------------------------------------------------------------------------------------------");
            System.out.println("Mata Kuliah\t\tUTS\tUAS\tTUGAS\tNILAI AKHIR\tNILAI HURUF\tSTATUS");
            System.out.println("------------------------------------------------------------------------------------------");
            System.out.println("Algoritma Pemrograman\t" + uts1 + "\t" + uas1 + "\t" + tugas1 + "\t" + akhir1 + "\t\t" + hasilHuruf1 + "\t\t" + keterangan1);
            System.out.println("Struktur Data\t\t" + uts2 + "\t" + uas2 + "\t" + tugas2 + "\t" + akhir2 + "\t\t" + hasilHuruf2 + "\t\t" + keterangan2);
            System.out.println("\t");
            System.out.println("Rata-rata Semester : " + rataRataSemester);
            System.out.println("Status Semester : " + statusSemester);

            

    }
}