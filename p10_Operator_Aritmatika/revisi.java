package p10_Operator_Aritmatika;
/*
 * Judul     : Praktikum Operator Aritmatika di Java
 * Nama      : Valent Ridho Putra Santoso
 * Kelas/NIM : TI-2C / 254107020050
 * Deskripsi : Demonstrasi 5 operator aritmatika, perbandingan pembagian int vs float,
 *             reassignment habis dibagi, serta studi kasus distribusi dan diskon.
 */


public class revisi {

    public static void main(String[] args) {
        // Deklarasi & inisialisasi awal
        int angka1 = 27;
        int angka2 = 6;
        float a = 27;
        float b = 6;

        // Deklarasi terpisah (diisi via assignment)
        int hasil;

        // Bagian 1: Contoh Operator Aritmatika di Java
        System.out.println("=== PRAKTIKUM OPERATOR ARITMATIKA ===");
        hasil = angka1 + angka2; // assignment
        System.out.println("1. Penjumlahan       : " + angka1 + " + " + angka2 + " = " + hasil); // output
        hasil = angka1 - angka2; // reassignment
        System.out.printf("%-21s: %d - %d = %d\n", "2. Pengurangan", angka1, angka2, hasil); // output
        hasil = angka1 * angka2; // reassignment
        System.out.printf("%-21s: %d x %d = %d\n", "3. Perkalian", angka1, angka2, hasil); // output
        hasil = angka1 / angka2; // reassignment
        System.out.printf("%-21s: %d / %d = %d\n", "4. Pembagian (int)", angka1, angka2, hasil); // output
        hasil = angka1 % angka2; // reassignment
        System.out.printf("%-21s: %d %% %d = %d\n", "5. Modulus", angka1, angka2, hasil); // output
        System.out.println();

        // Bagian 2: Eksperimen Pembagian Desimal di Java
        System.out.println("=== EKSPERIMEN PEMBAGIAN DESIMAL ===");
        float hasilFloat = a / b;
        System.out.printf("%-21s: %.1f / %.1f = %.1f\n", "Float / Float", a, b, hasilFloat); // output
        float jebakanFloat = angka1 / angka2;
        System.out.printf("%-21s: %d / %d = %.1f (desimal terpotong!)\n", "Int / Int ke Float", angka1, angka2, jebakanFloat); // output
        System.out.println();

        // Bagian 3: Reassignment (Habis Dibagi)
        System.out.println("=== REASSIGNMENT (HABIS DIBAGI) ===");
        angka1 = 24; // reassignment sebelum perhitungan baru
        hasil = angka1 / angka2;
        System.out.printf("%-21s: %d\n", "Pembagian (24 / 6)", hasil); // output
        hasil = angka1 % angka2;
        System.out.printf("%-21s: %d\n", "Modulus (24 % 6)", hasil); // output
        System.out.println();

        // Bagian 4: Studi Kasus Distribusi & Diskon
        System.out.println("=== STUDI KASUS: DISTRIBUSI & DISKON ===");
        String namaPaket = "Modul Java";
        System.out.printf("%-21s: %s\n", "Nama Paket", namaPaket); // output

        int totalPeserta = 27;
        int isiPerKelompok = 6;
        int jumlahKelompok = totalPeserta / isiPerKelompok;
        System.out.printf("%-21s: %d kelompok\n", "Jumlah Kelompok", jumlahKelompok); // output
        int sisaPeserta = totalPeserta % isiPerKelompok;
        System.out.printf("%-21s: %d orang\n", "Sisa Peserta", sisaPeserta); // output

        float hargaPaket = 50000.0f;
        float persenDiskon = 12.5f;
        float nilaiDiskon = hargaPaket * (persenDiskon / 100);
        float totalBayar = hargaPaket - nilaiDiskon;
        System.out.printf("%-21s: Rp%.2f\n", "Harga Awal", hargaPaket); // output
        System.out.printf("%-21s: Rp%.2f\n", "Diskon (12.5%)", nilaiDiskon); // output
        System.out.printf("%-21s: Rp%.2f\n", "Total Bayar", totalBayar); // output
        System.out.printf("%-21s: %d byte (%d bit)\n", "Ukuran Memori hasil", Integer.BYTES, Integer.SIZE); // output
    }
}

