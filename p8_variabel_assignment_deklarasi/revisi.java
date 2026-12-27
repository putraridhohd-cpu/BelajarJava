package p8_variabel_assignment_deklarasi;

/*
Nama  : Valent Ridho Putra Santoso
Kelas : TI-2C
NIM   : 254107020050
Judul : Praktikum Variabel, Assignment, dan Deklarasi
*/
public class revisi {
    public static void main(String[] args) {

        // deklarasi & assignment langsung
        int tingkat = 2;
        int nomorMateri = 8;

        // deklarasi
        int targetLatihan;
        int skorLatihan;

        // assignment
        targetLatihan = 5;
        skorLatihan = 70;

        // output header & status awal
        System.out.println("========================================");
        System.out.println("LAPORAN PROGRES BELAJAR JAVA");
        System.out.print("Kelas: TI-2C | ");
        System.out.print("Politeknik Negeri Malang\n");
        System.out.println("========================================\n");

        System.out.println("[1] Status Awal");
        System.out.printf("Bab dipelajari        : %d\n", nomorMateri);
        System.out.println("Target latihan harian : " + targetLatihan + " soal");
        System.out.println("Skor uji coba awal    : " + skorLatihan);
        System.out.println();

        // reassignment
        nomorMateri = 9;
        skorLatihan = 95;

        // output pembaruan & ringkasan
        System.out.println("[2] Pembaruan Progres (Setelah Revisi)");
        System.out.println("Bab dipelajari        : " + nomorMateri);
        System.out.println("Skor uji coba terbaru : " + skorLatihan);
        System.out.println();

        System.out.println("[3] Ringkasan Data Terkini");
        System.out.printf("Tingkat: %d | Bab: %d | Target: %d soal | Skor: %d\n",
                tingkat, nomorMateri, targetLatihan, skorLatihan);
    }
}