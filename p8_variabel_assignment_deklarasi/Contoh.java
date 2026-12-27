package p8_variabel_assignment_deklarasi;

public class Contoh {
    public static void main(String[] args) {
        // ini adalah komen
        System.out.println("hello");
        /* ini buat multi komen
        komen baris 1
        komen baris 2
        komen baris 3 */

        // Variabel
        int a = 10;
        int b = 20;
        int c = 30;
        System.out.println("Nilai a adalah = " + a);
        System.out.printf("Nilai b adalah = %d\n", b);
        System.out.println("Nilai c adalah = " + c);
        System.out.println("" + a + "," + "" + b + "," + "" + c);

        a = 40; // bisa diganti yang baru
        System.out.println("nilai a yang baru = " + a);


        int x; // deklarasi
        x = 50; // inisialisasi
        System.out.println("nilai X adalah = " + x);
    
    }
    
}
