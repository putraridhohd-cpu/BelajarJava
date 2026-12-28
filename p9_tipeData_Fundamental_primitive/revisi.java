package p9_tipeData_Fundamental_primitive;

/*
 * Program: ProfilTipeData.java
 * Tujuan : Menampilkan profil 8 tipe data primitif, inspeksi wrapper class,
 *          serta simulasi integer overflow.
 */
public class revisi {
    public static void main(String[] args) {

        // deklarasi & assignment terpisah untuk byte
        byte semester;
        semester = 2;

        // deklarasi & inisialisasi 7 tipe primitif lainnya (camelCase)
        short tahunMasuk = 2025;
        int idRegistrasi = 2147483647;
        long totalByteServer = 8000000000L;
        float versiAplikasi = 1.5f;
        double indeksPresisi = 3.85d;
        char kelas = 'C';
        boolean statusAktif = true;

        // bagian 1: profil data aplikasi
        System.out.print("=== PROFIL DATA APLIKASI ===\n");
        System.out.println("Semester        : " + semester + " (byte)");
        System.out.println("Tahun Masuk     : " + tahunMasuk + " (short)");
        System.out.println("ID Registrasi   : " + idRegistrasi + " (int)");
        System.out.println("Total Byte Srv  : " + totalByteServer + " (long)");
        System.out.printf("Versi Aplikasi  : %.1f (float)\n", versiAplikasi);
        System.out.printf("Indeks Presisi  : %.2f (double)\n", indeksPresisi);
        System.out.printf("Kelas           : %c (char)\n", kelas);
        System.out.printf("Status Aktif    : %b (boolean)\n", statusAktif);
        System.out.println();

        // bagian 2: inspeksi kapasitas memori via wrapper class
        System.out.println("=== INSPEKSI KAPASITAS MEMORI ===");
        System.out.printf("%-7s | min: %d | max: %d | %d bytes (%d bit)\n",
                "BYTE", Byte.MIN_VALUE, Byte.MAX_VALUE, Byte.BYTES, Byte.SIZE);
        System.out.printf("%-7s | min: %d | max: %d | %d bytes (%d bit)\n",
                "SHORT", Short.MIN_VALUE, Short.MAX_VALUE, Short.BYTES, Short.SIZE);
        System.out.printf("%-7s | min: %d | max: %d | %d bytes (%d bit)\n",
                "INT", Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.BYTES, Integer.SIZE);
        System.out.printf("%-7s | min: %d | max: %d | %d bytes (%d bit)\n",
                "LONG", Long.MIN_VALUE, Long.MAX_VALUE, Long.BYTES, Long.SIZE);
        System.out.printf("%-7s | min: %s | max: %s | %d bytes (%d bit)\n",
                "FLOAT", Float.MIN_VALUE, Float.MAX_VALUE, Float.BYTES, Float.SIZE);
        System.out.printf("%-7s | min: %s | max: %s | %d bytes (%d bit)\n",
                "DOUBLE", Double.MIN_VALUE, Double.MAX_VALUE, Double.BYTES, Double.SIZE);
        System.out.printf("%-7s | %d bytes (%d bit)\n",
                "CHAR", Character.BYTES, Character.SIZE);
        System.out.printf("%-7s | %b / %b\n",
                "BOOLEAN", Boolean.FALSE, Boolean.TRUE);
        System.out.println();

        // bagian 3: simulasi integer overflow
        System.out.println("=== SIMULASI INTEGER OVERFLOW ===");
        System.out.println("ID awal         : " + idRegistrasi);
        System.out.println("ID + 1          : " + (idRegistrasi + 1)); // output: -2147483648
    }
}