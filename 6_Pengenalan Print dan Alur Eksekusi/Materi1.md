# Belajar Java [Dasar] - 06: Pengenalan Print dan Alur Eksekusi

Materi ini membahas cara menampilkan output ke layar konsol menggunakan berbagai perintah cetak (*print*) di Java, struktur penulisan kode (*syntax*), serta bagaimana Java mengeksekusi baris-baris kode dalam sebuah program.

---

## 1. Persiapan Project dan Struktur Awal Java

Untuk menjalankan program Java menggunakan **IntelliJ IDEA**, langkah awal yang dilakukan adalah membuat *project* baru secara manual (tanpa menggunakan *template* otomatis). Di dalam folder `src` (*source*), kita perlu membuat struktur berikut:

1. **Package:** Wadah atau folder untuk mengelompokkan class agar rapi. Dalam standar penamaan Java, nama package biasanya ditulis dengan huruf kecil dan format domain terbalik, contohnya `com.tutorial`.
2. **Class:** Blueprint atau tempat utama kode Java ditulis. Nama class harus diawali dengan huruf kapital dan harus sama persis dengan nama file `.java`-nya, contohnya `Main` di dalam file `Main.java`.
3. **Method `main`:** Pintu masuk utama program Java. Tanpa method ini, program tidak dapat dijalankan. Strukturnya adalah:

```java
package com.tutorial;

public class Main {
    public static void main(String[] args) {
        // Semua kode yang akan dieksekusi ditulis di dalam sini
    }
}
```

---

## 2. Aturan Penulisan: Statement vs. Blok Kode

Di dalam Java, terdapat perbedaan aturan tanda baca yang sangat penting antara **statement** dan **blok kode (body)**:

* **Statement:** Merupakan satu perintah instruksi yang dijalankan oleh program (seperti perintah menampilkan teks). Setiap *statement* di dalam method **wajib diakhiri dengan tanda titik koma (`;`)**. Jika tanda ini terlewat, program akan mengalami *error* saat dikompilasi.
* **Blok Kode (Body):** Bagian yang dibungkus oleh kurung kurawal `{ ... }`, seperti isi dari `class Main` atau isi dari method `main`. Bagian ini **tidak** menggunakan tanda titik koma di akhir kurung kurawal tutupnya.

---

## 3. Alur Eksekusi Program

Java adalah bahasa pemrograman yang mengeksekusi kode secara **sekuensial (berurutan)**. Artinya:

* Program akan mulai membaca dan menjalankan instruksi dari baris paling atas di dalam method `main`, lalu turun baris demi baris ke bawah.
* Jika ada tiga perintah *print* yang ditulis berurutan dari baris 1, baris 2, hingga baris 3, maka output yang muncul di layar konsol akan selalu mengikuti urutan tersebut.
* Urutan penulisan sangat memengaruhi tampilan output, terutama ketika kita mencampur perintah cetak yang menambah baris baru dan yang tidak.

---

## 4. Tiga Jenis Perintah Print di Java

Untuk menampilkan teks atau nilai ke layar konsol (*standard output*), Java menyediakan objek `System.out` dengan tiga method utama yang memiliki perilaku berbeda:

### A. `System.out.println(...)`
Singkatan dari *print line*. Perintah ini berfungsi untuk mencetak teks atau nilai ke layar, lalu **secara otomatis menambahkan baris baru (*enter*) di akhir teks tersebut**. Akibatnya, perintah cetak apa pun yang dieksekusi setelahnya pasti akan dimulai di baris baru di bawahnya.

```java
System.out.println("Baris pertama");
System.out.println("Baris kedua");
```

**Output:**
```text
Baris pertama
Baris kedua
```

### B. `System.out.print(...)`
Perintah ini berfungsi untuk mencetak teks atau nilai ke layar **tanpa menambahkan baris baru di akhirnya**. Kursor teks akan berhenti tepat di karakter terakhir yang dicetak. Jika ada perintah cetak lain sesudahnya, teksnya akan langsung menyambung (menempel) di sebelah kanan pada baris yang sama.

```java
System.out.print("Baris ke-1 ");
System.out.print("lanjutan di baris yang sama");
```

**Output:**
```text
Baris ke-1 lanjutan di baris yang sama
```

### C. `System.out.printf(...)`
Singkatan dari *print format*. Perintah ini digunakan untuk mencetak teks dengan format khusus menggunakan **placeholder (penanda format)**. Placeholder ini nantinya akan digantikan oleh nilai atau variabel yang kita tulis setelah tanda koma.

Beberapa penanda format dasar yang sering digunakan:
* `%d` : Digunakan untuk menampilkan angka bulat (*integer* / desimal).
* `%s` : Digunakan untuk menampilkan teks (*String*).
* `%n` : Penanda baris baru khusus untuk `printf` (aman digunakan di berbagai sistem operasi seperti Windows, macOS, atau Linux).

```java
System.out.printf("Wiro Sableng naga geni %d%n", 212);
```

**Output:**
```text
Wiro Sableng naga geni 212
```

*Catatan:* `printf` tidak otomatis menambahkan baris baru di akhir kalimat. Jika kamu ingin baris berikutnya turun ke bawah, kamu harus menambahkan `\n` atau `%n` secara manual di akhir string formatnya.

---

## 5. Escape Sequence untuk Baris Baru (`\n`)

Ketika menggunakan `System.out.print(...)` atau `System.out.printf(...)`, terkadang kita tetap membutuhkan perpindahan baris di posisi tertentu. Untuk melakukannya secara manual di dalam tanda kutip ganda (`"..."`), kita dapat menggunakan karakter khusus (*escape sequence*) yaitu **`\n`** (*newline*).

```java
System.out.print("Halo\n");
System.out.print("Dunia\n");
System.out.print("Baris ini\nterpisah menjadi dua");
```

**Output:**
```text
Halo
Dunia
Baris ini
terpisah menjadi dua
```

Karakter `\n` tidak akan ikut tercetak sebagai huruf, melainkan diterjemahkan oleh Java sebagai instruksi untuk menekan tombol *Enter* (pindah ke baris baru).

---

## 6. Contoh Kode Lengkap

Berikut adalah penggabungan seluruh konsep yang dibahas dalam satu file program utuh:

```java
package com.tutorial;

public class Main {
    public static void main(String[] args) {
        // Menggunakan println (otomatis pindah baris di akhir)
        System.out.println("hello teman-teman");
        System.out.println("baris ke-2 : hai juga kang pukis");

        // Menggunakan print (menyambung di baris yang sama)
        System.out.print("baris ke-3 : ini adalah baris ketiga");
        System.out.print("baris ke-4 : saya meneruskan baris ketiga");

        // Kombinasi print dan println dengan manual newline (\n)
        System.out.print("baris ke-5 : hallo mahmuy???\n");
        System.out.print("baris ke-6 : hallo juga hobloh\n");
        System.out.println("baris ke-7 : hai bro, mari kita kongkow \n");

        // Menggunakan printf untuk format teks dan angka
        System.out.printf("wiro sableng naga geni %d%n", 212);
    }
}
```

## 7. Tugas Praktikum
Tugas Praktikum: Kartu Profil Singkat di Konsol
Buatlah program Java di dalam package com.tutorial dengan class Main yang menampilkan Kartu Profil Singkat menggunakan ketiga jenis print (println, print, dan printf) serta karakter baris baru \n.

Ketentuan wajib:

* Judul kartu dicetak menggunakan println.
* Label dan isi Nama serta Jurusan digabung dalam satu baris menggunakan print (dan/atau \n untuk pindah baris).
* Angkatan dan Skor Latihan dicetak menggunakan printf dengan placeholder %d.
* Tambahkan satu baris penutup di paling bawah yang membuktikan alur eksekusi berjalan dari atas ke bawah.

### Hasil Output yang Diharapkan
```
=== KARTU PROFIL MAHASISWA ===
Nama: Andi Pratama | Jurusan: Teknik Informatika
Angkatan: 2026, Skor Latihan: 95/100
Status: Baris ini dieksekusi paling akhir.
```