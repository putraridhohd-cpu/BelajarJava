# Catatan Belajar Java Dasar — Variabel, Assignment, dan Deklarasi

**Referensi:** [Kelas Terbuka — Belajar Java [Dasar] - 08 - Variabel, Assignment dan Deklarasi](http://www.youtube.com/watch?v=ddK6hExKhmM)  
**Konteks:** Mahasiswa D4 Teknik Informatika Politeknik Negeri Malang (Kelas 2C)  
**Materi Prasyarat:** Pengenalan Print dan Alur Eksekusi (`System.out.println`, `System.out.print`, `System.out.printf`, *escape sequence* seperti `\n`, titik koma `;`, dan alur eksekusi dari atas ke bawah)

---

## 1. Setup Struktur Proyek di IDE

Dalam praktik penulisan kode Java terstruktur, file program biasanya diletakkan di dalam *package*. Contoh struktur dasar yang digunakan:

- **Project:** `08-Variabel`
- **Package:** `com.tutorial` (berada di dalam folder `src`)
- **Java Class:** `Main`
- **Method utama (titik masuk program):** `public static void main(String[] args)`

```java
package com.tutorial;

public class Main {
    public static void main(String[] args) {
        // Seluruh instruksi program ditulis di dalam blok ini
    }
}
```

> **Catatan IDE:** Pada IntelliJ IDEA, mengetik `sout` lalu menekan `Tab`/`Enter` merupakan *live template* (shortcut) yang otomatis menghasilkan `System.out.println();`. Jika menggunakan editor lain seperti Visual Studio Code, fungsinya sama persis dan tetap bisa diketik manual atau menggunakan snippet serupa.

---

## 2. Komentar (*Comment*) di Java

Sebelum masuk ke pembuatan variabel, terdapat materi penting yang sering terlewat pada tahap awal, yaitu **komentar (*comment*)**.

### Pengertian dan Fungsi

Komentar adalah baris atau blok teks di dalam *source code* yang **tidak akan pernah dieksekusi** oleh compiler maupun JVM. Saat proses kompilasi berlangsung, seluruh komentar diabaikan sepenuhnya.

Jika isi method `main` hanya berisi komentar tanpa instruksi apa pun:

```java
public class Main {
    public static void main(String[] args) {
        // ini adalah komen
    }
}
```

Program tetap berhasil dikompilasi dan berjalan normal (`Process finished with exit code 0`), tetapi **tidak menghasilkan output apa pun** di layar konsol. Ketika digabungkan dengan perintah print:

```java
// ini adalah komen
System.out.println("hello");
```

Hasil yang tampil di konsol hanya:

```text
hello
```

Fungsi utama komentar dalam pemrograman:
- Memberi penjelasan atau dokumentasi tentang maksud potongan kode tertentu.
- Mencatat identitas file/praktikum atau penanda bagian program.
- Menonaktifkan baris kode sementara waktu saat proses *debugging* tanpa harus menghapusnya.

### Dua Jenis Komentar yang Digunakan

| Jenis Komentar | Sintaks | Cakupan | Contoh |
| :--- | :--- | :--- | :--- |
| **Single-line comment** | `//` | Hanya berlaku sampai akhir satu baris tersebut | `// ini adalah komen` |
| **Multi-line comment** | `/* ... */` | Berlaku untuk beberapa baris sekaligus di antara pasangan pembuka dan penutup | `/* baris 1 \n baris 2 */` |

Contoh *multi-line comment*:

```java
/*
baris komentar pertama
baris komentar kedua
baris komentar ketiga
*/
System.out.println("hello");
```

> **Keterkaitan dengan Alur Eksekusi:** Karena komentar diabaikan oleh compiler, keberadaan komentar tidak mengubah urutan eksekusi baris kode di bawahnya dan tidak memerlukan titik koma `;` di akhir baris.

---

## 3. Konsep Dasar Variabel (*Variable*)

### Analogi Matematika dan Definisi Pemrograman

Dalam matematika, kita terbiasa mengenal bentuk seperti:

```text
x = 10
y = 11
```

Di Java (dan pemrograman pada umumnya), konsep **variabel** berangkat dari ide yang mirip: **variabel adalah tempat atau wadah untuk menyimpan data**, yang **nilainya dapat berubah-ubah (*bervariasi*)** selama program berjalan.

### Di Mana Nilai Variabel Disimpan?

Saat kita menulis instruksi pembuatan variabel beserta nilainya — misalnya menyimpan angka `10` ke dalam variabel `a` — komputer akan mengalokasikan ruang di **memori utama (RAM)** untuk menampung angka `10` tersebut, lalu mengaitkannya dengan nama `a`. Selanjutnya, setiap kali program menyebut nama `a`, Java akan mengambil nilai terbaru yang tersimpan di lokasi memori tersebut.

### Pengenalan Singkat Tipe Data

Java merupakan bahasa pemrograman bertipe statis (*statically typed*). Artinya, kita **tidak bisa** langsung menulis `x = 10;` seperti di matematika atau bahasa *dynamically typed*. Setiap variabel wajib diberi **tipe data** untuk menentukan jenis data apa yang boleh disimpan di dalamnya.

Beberapa contoh tipe data yang disebutkan sebagai pengantar (dan akan dibahas lebih mendalam pada topik berikutnya):
- **`int` (*integer*):** menyimpan **bilangan bulat** (tanpa angka desimal/koma), misalnya `1`, `2`, `3`, `10`, `20`, `7`.
- **`double`:** contoh tipe data numerik lain yang disinggung untuk materi lanjutan (bilangan berkoma/desimal).

### Sintaks Membuat dan Menampilkan Variabel

Bentuk umum pembuatan variabel yang langsung diberi nilai:

```java
<tipe_data> <nama_variabel> = <nilai>;
```

Contoh konkret menggunakan tipe `int`:

```java
int x = 10;
System.out.println("nilai x = " + x);
```

Output:

```text
nilai x = 10
```

Hal penting pada baris `System.out.println("nilai x = " + x);`:
1. **`"nilai x = "`** adalah *string literal* (teks biasa).
2. Operator **`+`** di antara teks (*String*) dan variabel bertipe angka berfungsi untuk **menggabungkan teks dengan isi variabel (*string concatenation*)**, bukan menjumlahkan secara matematis.
3. **`x`** ditulis **tanpa tanda kutip** agar yang dicetak adalah **nilai di dalam variabel** (`10`), bukan huruf `"x"`.
4. Setiap perintah pembuatan variabel maupun pencetakan wajib diakhiri titik koma **`;`**.

**Keterkaitan dengan Materi Sebelumnya (`printf`, `print`, dan `\n`):**  
Selain penggabungan string dengan `+` di `System.out.println`, nilai variabel `int` juga dapat dicetak menggunakan `System.out.printf` dengan *format specifier* **`%d`** (desimal/integer) atau dipisah dengan `System.out.print`:

```java
int x = 10;
System.out.println("nilai x = " + x);       // concatenation dengan println
System.out.printf("nilai x = %d\n", x);     // format specifier %d dengan printf
System.out.print("nilai x = ");             // tanpa pindah baris
System.out.println(x);                      // mencetak isi variabel langsung
```

---

## 4. Mengubah Nilai Variabel (*Reassignment*) dan Alur Eksekusi

Sesuai namanya (*variable*), isi sebuah variabel boleh diganti kapan saja di baris berikutnya setelah variabel tersebut dibuat.

```java
int a = 10;
System.out.println("nilai a = " + a);

a = 20;
System.out.println("nilai a baru = " + a);
```

Output:

```text
nilai a = 10
nilai a baru = 20
```

### Aturan Penting saat Mengubah Nilai
- **Jangan tulis ulang tipe datanya** saat mengubah nilai variabel yang sudah ada. Cukup tulis `a = 20;`, **bukan** `int a = 20;` (menulis ulang `int a` di ruang lingkup yang sama dianggap mendeklarasikan variabel kembar dan memicu error kompilasi).
- **Hubungan langsung dengan Alur Eksekusi Atas ke Bawah:**
  1. Program menjalankan `int a = 10;` → memori `a` berisi `10`.
  2. Program menjalankan `System.out.println("nilai a = " + a);` → mengambil isi `a` saat itu, lalu mencetak `10`.
  3. Program menjalankan `a = 20;` → nilai `10` di dalam `a` **ditimpa** menjadi `20`.
  4. Program menjalankan `System.out.println("nilai a baru = " + a);` → mengambil isi `a` terbaru, lalu mencetak `20`.

---

## 5. Identifier dan Aturan Penamaan Variabel

Nama yang kita berikan pada sebuah variabel — seperti `x`, `a`, atau `b` — disebut **identifier**. Identifier inilah yang dipakai di seluruh bagian program (dalam *scope*-nya) untuk mengakses atau memodifikasi data pada variabel tersebut.

### Larangan Utama: *Reserved Keywords*

Identifier **tidak boleh** menggunakan kata kunci bawaan (*keyword*) yang sudah dipesan oleh bahasa Java. Contoh keyword yang disinggung dan diuji:
- `void`
- `package`
- `class`

Jika memaksakan penggunaan `void` sebagai nama variabel:

```java
int void = 10;
System.out.println("nilai x = " + void);

void = 20;
System.out.println("nilai x baru = " + void);
```

Compiler Java akan langsung menolak kode tersebut dan menampilkan serangkaian pesan error kompilasi, antara lain:

```text
java: not a statement
java: illegal start of expression
java: ';' expected
```

Solusinya adalah mengganti identifier dengan nama lain yang tidak digunakan oleh Java, misalnya `a` atau nama deskriptif lain.

### Catatan Tambahan: Aturan Umum Penamaan Identifier di Java

Selain larangan memakai *reserved keyword*, standar bahasa Java juga memberlakukan ketentuan berikut (penting untuk pengembangan kode skala besar/perkuliahan):
- Hanya boleh mengandung huruf (`a-z`, `A-Z`), angka (`0-9`), garis bawah (`_`), atau tanda dolar (`$`).
- **Tidak boleh diawali dengan angka** (contoh tidak valid: `1angka`; contoh valid: `angka1`).
- Tidak boleh mengandung spasi (contoh tidak valid: `nilai akhir`; gunakan `nilaiAkhir`).
- Bersifat **case-sensitive**: variabel `nilai` dan `Nilai` dianggap dua identifier yang berbeda.
- Konvensi penulisan profesional (termasuk standar Java): gunakan gaya **camelCase** dengan nama yang bermakna agar kode mudah dibaca (misalnya `skorLatihan`, bukan sekadar `x` jika program makin panjang).

---

## 6. Assignment vs. Deklarasi

Dua istilah fundamental ini wajib dibedakan secara tegas karena sangat sering muncul di perkuliahan, *jobsheet*, maupun error kompilasi.

### A. Assignment (Penugasan / Pengisian Nilai)

**Assignment** adalah proses **memasukkan atau menempatkan sebuah nilai ke dalam variabel** menggunakan operator sama dengan (`=`).

```java
int a = 10; // pembuatan variabel sekaligus assignment nilai awal
a = 20;     // reassignment (assignment ulang untuk mengganti nilai lama)
```

#### Arah Eksekusi Operator `=` (Kanan ke Kiri)

Ini adalah konsep penting yang membedakan pemrograman dari matematika biasa. Pada aljabar, `a = 10` berarti "a bernilai sama dengan 10" (simetris, setara dengan `10 = a`).

Di Java, tanda `=` adalah **operator assignment** dengan arah kerja **dari kanan ke kiri**:

```text
a = 10;   →   nilai 10 (sisi kanan) dimasukkan ke dalam variabel a (sisi kiri)
```

Oleh sebab itu, menulis `10 = a;` tidak masuk akal dan pasti error karena angka literal `10` bukan tempat penyimpanan di memori.

> **Catatan Presisi Terminologi Akademik:** Dalam penjelasan pengantar, baris `int a = 10;` sering diberi komentar `// assignment` untuk membedakannya secara visual dari `int b;` yang tidak memiliki nilai. Secara formal di spesifikasi bahasa Java, `int a = 10;` sebenarnya terdiri atas dua hal dalam satu baris: **deklarasi** (`int a`) dan **inisialisasi / *assignment* pertama** (`= 10`). Adapun `a = 20;` murni merupakan **assignment ulang (*reassignment*)**.

### B. Deklarasi (*Declaration*)

**Deklarasi** adalah tindakan memperkenalkan atau **"berjanji"** kepada compiler Java bahwa sebuah variabel dengan nama dan tipe data tertentu akan digunakan, **tanpa langsung mengisinya dengan nilai awal**.

```java
int b; // deklarasi
```

Di sini, kita hanya menyatakan bahwa `b` adalah variabel bertipe `int`, tetapi belum ada nilai yang dimasukkan ke dalamnya.

### C. Pengisian Nilai Setelah Deklarasi

Nilai dapat dimasukkan ke variabel `b` di baris terpisah setelah proses deklarasi:

```java
int b; // deklarasi
b = 7; // assignment setelah deklarasi
System.out.println("nilai b = " + b);
```

Output:

```text
nilai b = 7
```

### Tabel Perbandingan Ringkas

| Istilah | Contoh Kode | Keterangan | Bisa Langsung Diprint? |
| :--- | :--- | :--- | :--- |
| **Deklarasi** | `int b;` | Memesan nama dan tipe data variabel tanpa memberi nilai | **Tidak** (error belum diinisialisasi) |
| **Deklarasi + Inisialisasi** | `int a = 10;` | Mengenalkan variabel sekaligus melakukan assignment nilai pertama | **Ya** |
| **Assignment (setelah deklarasi)** | `b = 7;` | Memasukkan nilai pertama ke variabel yang sebelumnya dideklarasikan | **Ya** (setelah baris ini dijalankan) |
| **Reassignment** | `a = 20;` | Menimpa nilai lama di variabel dengan nilai baru (tanpa menulis ulang tipe data) | **Ya** (mencetak nilai terbaru) |

---

## 7. Jebakan Umum (*Common Pitfalls*) dan Cara Menghindarinya

### 1. Mencetak Variabel Lokal yang Belum Diinisialisasi

Ini jebakan paling sering dialami pemula saat memisahkan deklarasi dan assignment:

```java
int b; // deklarasi saja, belum ada nilai
System.out.println("nilai b = " + b); // ERROR!
```

Pesan error dari compiler Java:

```text
java: variable b might not have been initialized
```

(Di editor IntelliJ juga muncul peringatan *tooltip*: `Variable 'b' might not have been initialized`).

**Penyebab:** Berbeda dari sebagian bahasa atau *field/attribute* pada class OOP, **variabel lokal di dalam method `main` tidak diberi nilai default (tidak otomatis bernilai `0`)**. Compiler menolak program agar tidak membaca data sampah atau kondisi tak menentu.

**Solusi:** Pastikan variabel selalu mendapat assignment nilai terlebih dahulu sebelum dibaca/dicetak (`b = 7;` diletakkan **sebelum** baris `println`).

### 2. Menggunakan *Keyword* Java sebagai Nama Variabel

Menulis `int void = 10;`, `int class = 5;`, atau `int package = 1;` akan menggagalkan kompilasi dengan pesan error `not a statement` / `illegal start of expression`. Gunakan nama lain yang bukan kata kunci Java.

### 3. Menganggap Teks di Dalam `"..."` Ikut Berubah Saat Variabel Di-rename

Ketika mengganti nama variabel dari `x` menjadi `a`, teks di dalam tanda kutip seperti `"nilai x = "` **tidak otomatis berubah** menjadi `"nilai a = "`:

```java
int a = 10;
System.out.println("nilai x = " + a); // Output tetap bertuliskan "nilai x = 10"
```

Teks literal di dalam tanda kutip benar-benar independen dari nama identifier. Pastikan label teks output selalu diselaraskan secara manual dengan konteks variabel agar tidak membingungkan saat membaca hasil eksekusi.

### 4. Mencetak Nama Variabel dengan Tanda Kutip

- `System.out.println(a);` → mencetak **isi** variabel (`10`).
- `System.out.println("a");` → mencetak **huruf** `a` secara literal.

### 5. Lupa Arah Kerja Operator Assignment dan Tanda Titik Koma

- Selalu tempatkan **variabel penerima di sebelah kiri** dan **nilai di sebelah kanan** (`b = 7;`, bukan `7 = b;`).
- Selalu akhiri deklarasi, assignment, reassignment, dan perintah print dengan `;`.

---

## 8. Kode Program Lengkap dan Bedah Output

Berikut kode utuh dari penerapan seluruh konsep variabel, assignment, reassignment, dan deklarasi:

```java
package com.tutorial;

public class Main {

    public static void main(String[] args) {

        // kita akan membuat variabel
        // tipe data
        int a = 10; // assignment
        System.out.println("nilai a = " + a);

        a = 20;
        System.out.println("nilai a baru = " + a);

        // kita akan membuat sebuah deklarasi
        int b; // deklarasi

        b = 7;

        System.out.println("nilai b = " + b);

    }
}
```

### Output di Konsol

```text
nilai a = 10
nilai a baru = 20
nilai b = 7
```

### Alur Eksekusi Baris demi Baris

1. **`int a = 10;`** → Memesan ruang memori bertipe `int` dengan identifier `a` dan langsung mengisinya dengan nilai `10` (dari kanan ke kiri).
2. **`System.out.println("nilai a = " + a);`** → Membaca nilai `a` (`10`), menggabungkannya dengan string `"nilai a = "`, lalu mencetak ke konsol dan pindah baris.
3. **`a = 20;`** → Menimpa isi memori `a` dengan nilai baru `20`. Nilai lama `10` hilang dan tidak dapat diambil kembali dari variabel `a`.
4. **`System.out.println("nilai a baru = " + a);`** → Membaca nilai `a` yang terbaru (`20`) lalu mencetaknya.
5. **`int b;`** → Mendeklarasikan variabel `b` bertipe `int` tanpa nilai awal (belum boleh dicetak di titik ini).
6. **`b = 7;`** → Melakukan assignment nilai `7` ke dalam variabel `b`.
7. **`System.out.println("nilai b = " + b);`** → Membaca isi `b` (`7`) lalu mencetaknya.

Materi berikutnya setelah pondasi ini adalah pembahasan mendalam mengenai jenis-jenis **tipe data** di Java.

---

## 9. Tugas Praktikum — Pelacakan Progres Belajar & Skor Latihan Java

### Tujuan Praktikum
Mempraktikkan pembuatan komentar, deklarasi terpisah, assignment awal, reassignment nilai, dan penamaan identifier yang valid — serta menggabungkannya dengan teknik output `println`, `print`, `printf` (`%d`), dan *escape sequence* `\n` sesuai alur eksekusi dari atas ke bawah.

### Ketentuan Pengerjaan

1. **Nama File dan Class:** Buat file bernama `PraktikumVariabel.java` dengan nama class `PraktikumVariabel` (boleh ditempatkan di dalam package latihan seperti `com.tutorial` maupun tanpa package sesuai setup folder proyekmu).
2. **Komentar Wajib:**
   - Tambahkan **komentar multi-line (`/* ... */`)** di bagian atas file yang berisi identitas praktikum (Nama, NIM, Kelas TI-2C, dan Judul Praktikum).
   - Tambahkan **komentar single-line (`//`)** untuk memberi penanda bagian: `deklarasi`, `assignment`, `reassignment`, dan `output`.
3. **Variabel Bertipe `int` yang Wajib Dibuat** (gunakan nama *camelCase* yang persis di bawah ini, dan **jangan** gunakan *reserved keyword* Java):
   - `tingkat` → langsung diberi nilai awal (assignment langsung) sebesar `2`.
   - `nomorMateri` → langsung diberi nilai awal sebesar `8`, kemudian setelah dicetak di bagian status awal, lakukan **reassignment** menjadi `9`.
   - `targetLatihan` → wajib dibuat dengan **deklarasi terpisah** (`int targetLatihan;`), lalu lakukan **assignment** bernilai `5` sebelum dicetak.
   - `skorLatihan` → wajib dibuat dengan **deklarasi terpisah**, lalu lakukan **assignment** bernilai `70`, cetak pada status awal, kemudian lakukan **reassignment** menjadi `95` dan cetak ulang pada bagian pembaruan progres.
4. **Ketentuan Output & Sintaks:**
   - Wajib menggunakan **ketiga** perintah output: `System.out.println`, `System.out.print`, dan `System.out.printf` (gunakan format specifier **`%d`** untuk menampilkan variabel `int`).
   - Wajib menggunakan minimal satu *escape sequence* **`\n`** untuk mengatur baris kosong pemisah/perpindahan baris.
   - **Tidak perlu** menggunakan operator aritmatika atau input `Scanner` — fokus hanya pada variabel, nilai tetap, reassignment, dan pemformatan output.
   - Pada bagian **`[3] Ringkasan Data Terkini`**, wajib menggunakan **satu** perintah `System.out.printf` untuk mencetak seluruh keempat variabel sekaligus.
   - Pastikan seluruh label teks dan spasi perataan titik dua `:` sejajar rapi seperti pada output yang diharapkan.
5. **Eksperimen Mandiri (Opsional — Kembalikan ke Kode Benar Setelah Diuji):**
   - Coba pindahkan sementara baris pencetakan `skorLatihan` ke **sebelum** baris `skorLatihan = 70;` lalu kompilasi ulang untuk melihat langsung error `variable skorLatihan might not have been initialized`.
   - Coba ubah sementara identifier `tingkat` menjadi `class` atau `void` lalu amati pesan error yang muncul di konsol/terminal.

### Hasil Output yang Diharapkan

```text
========================================
LAPORAN PROGRES BELAJAR JAVA
Kelas: TI-2C | Politeknik Negeri Malang
========================================

[1] Status Awal
Bab dipelajari        : 8
Target latihan harian : 5 soal
Skor uji coba awal    : 70

[2] Pembaruan Progres (Setelah Revisi)
Bab dipelajari        : 9
Skor uji coba terbaru : 95

[3] Ringkasan Data Terkini
Tingkat: 2 | Bab: 9 | Target: 5 soal | Skor: 95
```

### Checklist Pengecekan Mandiri

- [ ] Nama file dan nama public class sama persis (`PraktikumVariabel.java` / `public class PraktikumVariabel`).
- [ ] Terdapat komentar multi-line `/* ... */` berisi identitas dan minimal satu komentar single-line `//` di tiap bagian utama (deklarasi, assignment, reassignment, output).
- [ ] Tidak ada *reserved keyword* Java yang dipakai sebagai identifier, dan penamaan variabel menggunakan *camelCase*.
- [ ] Variabel `tingkat` dan `nomorMateri` dibuat dengan deklarasi sekaligus nilai awal, sedangkan `targetLatihan` dan `skorLatihan` dideklarasikan terlebih dahulu baru diisi nilai di baris terpisah.
- [ ] Proses reassignment `nomorMateri = 9;` dan `skorLatihan = 95;` **tidak** menulis ulang kata kunci `int`.
- [ ] Semua statement diakhiri tanda titik koma `;`.
- [ ] Tidak ada variabel yang dicetak sebelum mendapat assignment nilai.
- [ ] Program menggunakan kombinasi `System.out.println`, `System.out.print`, `System.out.printf` (`%d`), dan escape sequence `\n`.
- [ ] Bagian `[3] Ringkasan Data Terkini` dicetak dengan satu baris `System.out.printf` yang memanggil keempat variabel (`tingkat`, `nomorMateri`, `targetLatihan`, `skorLatihan`) sesuai nilai akhirnya.
- [ ] Perataan tanda titik dua `:`, spasi, baris kosong, dan angka pada hasil run di konsol cocok 100% dengan output yang diharapkan.
- [ ] Program berhasil dikompilasi dan dieksekusi tanpa error maupun warning variabel belum diinisialisasi.