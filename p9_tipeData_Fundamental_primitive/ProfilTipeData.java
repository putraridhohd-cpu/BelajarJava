package p9_tipeData_Fundamental_primitive;

public class ProfilTipeData {
    public static void main(String[] args) {
        
        byte semester;
        semester = 2;
        short tahunmasuk = 2025;
        int idRegistrasi = 2147483647;
        long totalByteServer = 8000000000L;
        float versiAplikasi = 1.5f;
        double indeksPresisi = 3.85d;
        char Kelas = 'C';
        boolean statusAktif = true;



        System.out.print("=== PROFIL DATA APLIKASI === \n");
        System.out.println("Semester        : " + semester + " (byte)");
        System.out.println("Tahun Masuk     : " + tahunmasuk + " (short)");
        System.out.println("ID registrasi   : " + idRegistrasi + " (int)");
        System.out.println("Total Byte Srv  : " + totalByteServer + " (long)");
        System.out.println("Versi aplikasi  : " + versiAplikasi + " (float)");
        System.out.println("Indeks Presisi  : " + indeksPresisi + " (double)");
        System.out.printf("Kelas           : %c (char)\n",Kelas);
        System.out.printf("Status aktif    : %b (Boolean)\n",statusAktif);
        System.out.println();
        System.out.println("=== INSPEKSI KAPASITAS MEMORI ===");
        System.out.printf("BYTE \t | min: " + Byte.MIN_VALUE + " | max: " + Byte.MAX_VALUE + " | %d bytes (%d bit) \n",1,8);
        System.out.printf("SHORT \t | min: " + Short.MIN_VALUE + " | max: " + Short.MAX_VALUE + " | %d bytes (%d bit) \n",2,16);
        System.out.printf("INT \t | min: " + Integer.MIN_VALUE + " | max: " + Integer.MAX_VALUE + " | %d bytes (%d bit)\n",4,32);
        System.out.printf("LONG \t | min: " + Long.MIN_VALUE + " | max: " + Long.MAX_VALUE + " | %d bytes (%d bit)\n",8,64);
        System.out.printf("FLOAT \t | min: " + Float.MIN_VALUE + " | max: " + Float.MAX_VALUE + " | %d bytes (%d bit)\n",4,32 );
        System.out.printf("DOUBLE \t | min:" + Double.MIN_VALUE + " | max: " + Double.MAX_VALUE + " | %d bytes (%d bit)\n",8,64);
        System.out.printf("CHAR \t | %d bytes (%d bit)\n",2,16);
        System.out.printf("BOOLEAN  | %b / %b\n",Boolean.FALSE,Boolean.TRUE);
        System.out.println();
        System.out.println(" === SIMULASI INTEGER OVERFLOW === ");
        System.out.println("ID awal         : " + idRegistrasi);
        System.out.println("ID + 1          : " + (idRegistrasi + 1) );


        
    }
    
}
