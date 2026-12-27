package p8_variabel_assignment_deklarasi;
public class PraktikumVariabel {
    public static void main(String[] args) {

        /* 
        Nama   : Valent Ridho Putra Santoso
        Kelas  : TI -2C 
        NIM    : 254107020050
        PRAKTIKUM VARIABEL
        */

        int tingkat = 2; // assignment langsung
        int nomorMateri = 8; // assignment langsung 
        int targetLatihan; // deklarasi
        targetLatihan = 5; // assignment
        int skorLatihan; // deklarasi
        skorLatihan = 70; // assignment

        
        System.out.println("=====================================");
        System.out.println("LAPORAN PROSES BELAJAR JAVA VALENT");
        System.out.print("Kelas : TI-2C | ");
        System.out.print("Politeknik Negeri Malang \n");
        System.out.println("=====================================");
        System.out.println();


        System.out.println("[1] Status Awal");
        System.out.printf("Bab dipelajari        : %d\n", nomorMateri );
        System.out.println("Target Latihan soal   : " + targetLatihan + " soal");
        System.out.println("Skor uji coba awal    : " + skorLatihan);
        System.out.println();

        nomorMateri = 9; //reassignment
        skorLatihan = 95; // reassignment

        System.out.println("[2] Pembaruan Progress (Setelah revisi)");
        System.out.println("Bab dipelajari        : " + nomorMateri);
        System.out.println("Skor uji coba terbaru : " + skorLatihan);
        System.out.println();

        System.out.println("[3] Ringkasan Data Terkini");
        System.out.printf("Tingkat : %d | Bab : %d | Target : %d soal | Skor : %d ", tingkat,nomorMateri,targetLatihan,skorLatihan);

    }
}