package p10_Operator_Aritmatika;
       /*
        Nama   : Valent ridho putra santoso
        Kelas  : TI-2C
        NIM    : 254107020050
        JUDUL : Praktikum Operator Aritmatika di Java
        */
public class OperatorAritmatika {
    public static void main(String[] args) {

       // deklarasi & assignment langsung
        int angka1 = 27;
        int angka2 = 6;
        float a = 27;
        float b = 6;

        // deklarasi saja 
        int hasil; 

        // Bagian 1 : Contoh Operator Aritmatika di Java
        System.out.println("=== PRAKTIKUM OPERATOR ARITMATIKA ===");
        hasil = angka1 + angka2; // assignment
        System.out.println("1. Penjumlahan       : " + angka1 + " + " + angka2 + " = " + hasil);
        hasil = angka1 - angka2; //reassignment
        System.out.printf("%-21s: %d - %d = %d\n","2. Pengurangan",angka1,angka2,hasil);
        hasil = angka1 * angka2; //reassignment
        System.out.printf("%-21s: %d * %d = %d\n","3. Perkalian",angka1,angka2,hasil);
        hasil = angka1 / angka2; //reassignment
        System.out.printf("%-21s: %d / %d = %d\n","4. Pembagian (int)",angka1,angka2,hasil);
        hasil = angka1 % angka2; //reassignment
        System.out.printf("%-21s: %d %% %d = %d\n","5. Modulus",angka1,angka2,hasil);
        System.out.println();

        // Bagian 2 : Eksperimen Pembagian Desimal di Java
        System.out.println("=== EKSPERIMEN PEMBAGIAN DESIMAL ===");
        float hasilFloat = a / b; 
        System.out.printf("%-21s: %.1f / %.1f = %.1f\n","Float / Float",a,b,hasilFloat );
        float jebakanFloat = angka1 / angka2;
        System.out.printf("%-21s: %d / %d = %.1f (desimal terpotong!) \n","Int / Int ke Float",angka1,angka2,jebakanFloat );
        System.out.println();
        
        // Bagian 3 : Reassignment
        System.out.println("=== REASSIGNMENT (HABIS DIBAGI) ===");
        hasil = angka1 / angka2;
        System.out.printf("%-21s: %d\n","Pembagian (24 / 6)",hasil);
        angka1 = 24;
        hasil = angka1 % angka2;
        System.out.printf("%-21s: %d\n","Modulus (24 % 6)",hasil);
        System.out.println();

        // Bagian 4 : Contoh Studi Kasus
        System.out.println("=== STUDI KASUS: DISTRIBUSI & DISKON ===");
        String namaPaket = "Modul Java";
        System.out.printf("%-21s: %s \n","Nama Paket", namaPaket);
        int totalPeserta = 27;
        int isiPerKelompok = 6;
        int jumlahKelompok = totalPeserta / isiPerKelompok;
        System.out.printf("%-21s: %d kelompok\n","Jumlah Kelompok",jumlahKelompok);
        int sisaPeserta = totalPeserta % isiPerKelompok;
        System.out.printf("%-21s: %d orang\n","Sisa Peserta",sisaPeserta);
        float hargaPaket = 50000.0f;
        System.out.printf("%-21s: Rp%.2f\n","Harga Awal",hargaPaket);
        float persenDiskon = 12.5f;
        float nilaiDiskon = hargaPaket * (persenDiskon / 100);
        System.out.printf("%-21s: Rp%.2f\n","Diskon (12.5%%)",nilaiDiskon);
        float totalBayar = hargaPaket - nilaiDiskon;
        System.out.printf("%-21s: Rp%.2f\n","Total Bayar",totalBayar);
        System.out.printf("%-21s: %d byte (%d bit)","Ukuran Memori hasil", Integer.BYTES,Integer.SIZE);




        
    }
}