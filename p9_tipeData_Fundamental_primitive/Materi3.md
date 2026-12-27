# Tipe Data Fundamental (Primitive) di Java

**Referensi:** [Belajar Java [Dasar] - 09 - Tipe data fundamental atau Primitive — Kelas Terbuka](http://www.youtube.com/watch?v=IRis_1jMi1w)

---

## 1. Konsep Dasar Tipe Data Primitif

Dalam bahasa pemrograman Java, **tipe data primitif** (sering disebut juga *fundamental data type*) adalah tipe data paling dasar yang menyimpan nilai secara langsung dengan **ukuran memori yang tetap (*fixed*)** serta **rentang nilai minimum dan maksimum yang sudah pasti**.

Terdapat **8 tipe data primitif** di Java yang dikelompokkan berdasarkan jenis nilainya:

1. **Bilangan bulat (*integer / satuan*):** `byte`, `short`, `int`, `long`
2. **Bilangan pecahan (*floating-point / bilangan real*):** `float`, `double`
3. **Karakter tunggal:** `char`
4. **Logika (*truth value*):** `boolean`

### Tabel Perbandingan Lengkap 8 Tipe Data Primitif

| Tipe Data | Kategori | Ukuran (Bytes) | Ukuran (Bit) | Nilai Minimum (`MIN_VALUE`) | Nilai Maksimum (`MAX_VALUE`) | Sufiks / Tanda Literal | *Wrapper Class* |
| :--- | :--- | :---: | :---: | :--- | :--- | :--- | :--- |
| `byte` | Bilangan bulat | 1 byte | 8 bit | `-128` | `127` | Tidak ada | `Byte` |
| `short` | Bilangan bulat | 2 bytes | 16 bit | `-32768` | `32767` | Tidak ada | `Short` |
| `int` | Bilangan bulat | 4 bytes | 32 bit | `-2147483648` | `2147483647` | Tidak ada (*default*) | `Integer` |
| `long` | Bilangan bulat | 8 bytes | 64 bit | `-9223372036854775808` | `9223372036854775807` | `L` (atau `l`) | `Long` |
| `float` | Bilangan real | 4 bytes | 32 bit | `1.4E-45`\* | `3.4028235E38` | `f` (atau `F`) — **wajib** | `Float` |
| `double` | Bilangan real | 8 bytes | 64 bit | `4.9E-324`\* | `1.7976931348623157E308` | `d` (atau `D`) — opsional | `Double` |
| `char` | Karakter | 2 bytes | 16 bit | `\u0000` (nilai `0`) | `\uffff` (nilai `65535`) | Petik tunggal `'...'` | `Character` |
| `boolean` | Logika | -\*\* | -\*\* | Tidak punya batas angka (`false`) | Tidak punya batas angka (`true`) | `true` / `false` | `Boolean` |

*\*Untuk `float` dan `double`, `MIN_VALUE` adalah **nilai positif terkecil selain nol**, bukan nilai negatif paling kecil (nilai negatif terjauhnya adalah `-Float.MAX_VALUE` dan `-Double.MAX_VALUE`).*

*\*\*Kelas `Boolean` tidak menyediakan konstanta `BYTES` maupun `SIZE`. Secara logika hanya merepresentasikan 1 bit informasi (benar/salah), tetapi pada implementasi memori/JVM nilainya tidak dialokasikan sebagai 1 bit tunggal yang berdiri sendiri (umumnya dialokasikan minimal 1 byte di memori).*

---

## 2. Bit, Byte, dan Cara Menghitung Rentang Nilai

Setiap tipe data memiliki batas nilai karena ukuran memori yang dialokasikan terbatas.

* **Hubungan *byte* dan *bit*:**
  $$1 \text{ byte} = 8 \text{ bit}$$
  Contohnya: tipe `int` berukuran `4 bytes`, sehingga total kapasitasnya adalah $4 \times 8 = 32 \text{ bit}$. Tipe `short` berukuran `2 bytes` atau $16 \text{ bit}$, sedangkan `long` berukuran `8 bytes` atau $64 \text{ bit}$.
* **Konsep biner:** Setiap 1 bit hanya mampu menyimpan dua kemungkinan keadaan: `0` atau `1`. Dengan demikian, kapasitas $n$ bit memiliki total $2^n$ kombinasi nilai yang berbeda.
* **Alokasi tanda positif/negatif (*signed*):** Pada tipe bilangan bulat di Java (`byte`, `short`, `int`, `long`), **1 bit paling kiri dipakai untuk tanda** (negatif/non-negatif) menggunakan sistem *two's complement*. Sisa $n - 1$ bit menentukan besar angkanya:
  * **Rentang negatif:** $-2^{n-1}$ sampai $-1$
  * **Rentang non-negatif:** $0$ sampai $2^{n-1} - 1$

Contoh perhitungan untuk setiap tipe bilangan bulat:

* **`byte` (8 bit):** $-2^7$ s.d. $2^7 - 1$ $\rightarrow$ `-128` sampai `127` (total $128 + 1 + 127 = 256 = 2^8$ nilai).
* **`short` (16 bit):** $-2^{15}$ s.d. $2^{15} - 1$ $\rightarrow$ `-32768` sampai `32767`.
* **`int` (32 bit):** $-2^{31}$ s.d. $2^{31} - 1$ $\rightarrow$ `-2147483648` sampai `2147483647`.
* **`long` (64 bit):** $-2^{63}$ s.d. $2^{63} - 1$ $\rightarrow$ `-9223372036854775808` sampai `9223372036854775807`.

> **Catatan Koreksi Matematis:** Batas maksimum negatif selalu lebih besar 1 angka secara absolut dibanding batas positif (misalnya `-128` dibanding `127`) karena angka **`0`** mengambil 1 slot pada sisi non-negatif (bukan karena $2^8 - 1 = 254$ — hasil yang tepat adalah $2^8 = 256$ kombinasi nilai, sehingga jika dibagi dua sisi menjadi 128 nilai negatif `[-128..-1]` dan 128 nilai non-negatif `[0..127]`).

### Mengapa Perlu Banyak Tipe Bilangan Bulat?

Tujuannya adalah **efisiensi memori**. Jika data yang disimpan selalu berada pada rentang kecil (misalnya `-128` hingga `127`), penggunaan `byte` (1 byte) jauh lebih hemat dibandingkan memaksakan `int` (4 bytes) atau `long` (8 bytes).

---

## 3. *Helper Class* (*Wrapper Class*) untuk Inspeksi Tipe Data

Java menyediakan *wrapper class* (sering disebut juga *helper class*) di paket `java.lang` yang berpasangan dengan setiap tipe data primitif. Penulisannya selalu diawali **huruf kapital** — perhatikan terutama `Integer` (bukan `Int`) dan `Character` (bukan `Char`).

Konstanta statis yang bisa diakses pada tipe numerik dan `Character`:

* `NamaKelas.MAX_VALUE` $\rightarrow$ menampilkan nilai maksimum.
* `NamaKelas.MIN_VALUE` $\rightarrow$ menampilkan nilai minimum.
* `NamaKelas.BYTES` $\rightarrow$ menampilkan ukuran memori dalam satuan *byte*.
* `NamaKelas.SIZE` $\rightarrow$ menampilkan ukuran memori dalam satuan *bit*.

Khusus untuk `Boolean`:

* Tidak memiliki `MAX_VALUE`, `MIN_VALUE`, `BYTES`, atau `SIZE`.
* Hanya memiliki konstanta nilai kebenaran: `Boolean.TRUE` dan `Boolean.FALSE`.

---

## 4. Pembahasan Detail & Contoh Kode per Tipe Data

Sebelum menjalankan contoh kode, pastikan nama `package` tidak diawali angka (gunakan misalnya `package com.tutorial;` atau `package tipedata;`).

### 4.1. Bilangan Bulat: `int`, `byte`, `short`, `long`

```java
package com.tutorial;

public class Main {
    public static void main(String[] args) {

        // integer (satuan / default bilangan bulat)
        int i = 10;
        System.out.println("=====INTEGER=====");
        System.out.println("nilai integer i = " + (i + 1));
        System.out.println("Nilai max = " + Integer.MAX_VALUE);
        System.out.println("Nilai min = " + Integer.MIN_VALUE);
        System.out.println("Besar integer = " + Integer.BYTES + " bytes");
        System.out.println("Besar integer = " + Integer.SIZE + " bit");

        // byte (satuan / ukuran terkecil)
        byte b = 10;
        System.out.println("=====BYTE=====");
        System.out.println("nilai byte b = " + b);
        System.out.println("Nilai max = " + Byte.MAX_VALUE);
        System.out.println("Nilai min = " + Byte.MIN_VALUE);
        System.out.println("Besar byte = " + Byte.BYTES + " bytes");
        System.out.println("Besar byte = " + Byte.SIZE + " bit");

        // short (satuan)
        short s = 10;
        System.out.println("=====SHORT=====");
        System.out.println("nilai short s = " + s);
        System.out.println("Nilai max = " + Short.MAX_VALUE);
        System.out.println("Nilai min = " + Short.MIN_VALUE);
        System.out.println("Besar short = " + Short.BYTES + " bytes");
        System.out.println("Besar short = " + Short.SIZE + " bit");

        // long (satuan / kapasitas terbesar)
        long l = 10L;
        System.out.println("=====LONG=====");
        System.out.println("nilai long l = " + l);
        System.out.println("Nilai max = " + Long.MAX_VALUE);
        System.out.println("Nilai min = " + Long.MIN_VALUE);
        System.out.println("Besar long = " + Long.BYTES + " bytes");
        System.out.println("Besar long = " + Long.SIZE + " bit");
    }
}
```

**Aturan sufiks `L` pada `long`:**

* Angka bulat literal tanpa sufiks di Java otomatis dianggap bertipe `int`.
* Menambahkan `L` di belakang angka (disarankan huruf besar `L`, bukan huruf kecil `l` agar tidak mirip angka `1`) menandai secara eksplisit bahwa literal tersebut bertipe `long`.
* Jika nilai yang ditulis melebihi batas `int` (lebih besar dari `2147483647`), sufiks `L` **wajib** ditulis.
* Sebaliknya, menulis `int i = 10L;` akan menghasilkan **error kompilasi** (`incompatible types`) karena tipe `long` (64 bit) tidak dapat langsung dimasukkan ke wadah `int` (32 bit).

#### Fenomena *Integer Overflow* ("Berputar" ke Nilai Minimum)

Jika sebuah variabel `int` diisi tepat di batas maksimumnya lalu ditambah `1`:

```java
int i = 2147483647;
System.out.println("nilai integer i = " + (i + 1));
```

Output yang dihasilkan adalah:

```text
nilai integer i = -2147483648
```

Nilai tersebut **berputar (*wrap around*) kembali ke `Integer.MIN_VALUE`** karena kapasitas 32 bit tidak lagi cukup menampung hasil penjumlahan sehingga bit tanda ikut berubah. Java **tidak memunculkan pesan error** saat overflow terjadi, sehingga hal ini berbahaya jika tidak diwaspadai pada perhitungan angka besar.

### 4.2. Bilangan Real (Pecahan): `double` dan `float`

```java
// double (bilangan real / presisi ganda)
double d = -10.5d;
System.out.println("=====DOUBLE=====");
System.out.println("nilai double d = " + d);
System.out.println("Nilai max = " + Double.MAX_VALUE);
System.out.println("Nilai min = " + Double.MIN_VALUE);
System.out.println("Besar double = " + Double.BYTES + " bytes");
System.out.println("Besar double = " + Double.SIZE + " bit");

// float (bilangan real / presisi tunggal)
float f = -8.5f;
System.out.println("=====FLOAT=====");
System.out.println("nilai float f = " + f);
System.out.println("Nilai max = " + Float.MAX_VALUE);
System.out.println("Nilai min = " + Float.MIN_VALUE);
System.out.println("Besar float = " + Float.BYTES + " bytes");
System.out.println("Besar float = " + Float.SIZE + " bit");
```

**Aturan sufiks `d` dan `f`:**

* Secara *default*, setiap angka desimal di Java (misalnya `-10.5` atau `-8.5`) dianggap bertipe **`double`** (64 bit).
* Menambahkan `d` pada `double` sifatnya opsional, namun baik untuk kejelasan kode.
* Menambahkan `f` (atau `F`) pada `float` sifatnya **wajib**. Penulisan `float f = -8.5;` tanpa `f` akan ditolak oleh kompiler karena potensi kehilangan presisi dari `double` (64 bit) ke `float` (32 bit).
* **Notasi ilmiah (`E`):** Output batas `double`/`float` menggunakan format eksponensial, misalnya `3.4028235E38` berarti $3.4028235 \times 10^{38}$ dan `1.4E-45` berarti $1.4 \times 10^{-45}$.

### 4.3. Karakter: `char`

```java
// char (1 karakter tunggal)
char c = 'c';
System.out.println("=====CHAR=====");
System.out.println("nilai char c = " + c);
System.out.println("Nilai max = " + Character.MAX_VALUE);
System.out.println("Nilai min = " + Character.MIN_VALUE);
System.out.println("Besar char = " + Character.BYTES + " bytes");
System.out.println("Besar char = " + Character.SIZE + " bit");
```

**Aturan sintaks & catatan penting:**

* Nilai `char` **wajib diapit tanda petik tunggal** (`'c'`), bukan petik ganda (`"c"`).
* Hanya boleh berisi **1 karakter** tunggal (huruf, angka, atau simbol).
* Di balik layar, setiap karakter dipetakan ke kode angka. Pada penjelasan dasar sering dikaitkan dengan **ASCII** (0–127); secara presisi di Java, `char` menggunakan standar **Unicode (UTF-16)** 16-bit tanpa tanda (*unsigned*) dengan rentang kode `0` (`\u0000`) hingga `65535` (`\uffff`), di mana ASCII adalah bagian awalnya.
* Saat `Character.MAX_VALUE` dan `Character.MIN_VALUE` langsung dicetak ke konsol, keduanya tampil sebagai simbol khusus/kosong (karakter non-cetak), bukan angka `65535` dan `0`.

### 4.4. Logika: `boolean`

```java
// boolean (nilai logika true atau false)
boolean val = false;
System.out.println("=====BOOLEAN=====");
System.out.println("nilai boolean val = " + val);
System.out.println("Nilai max = " + Boolean.TRUE);
System.out.println("Nilai min = " + Boolean.FALSE);
```

* Hanya menerima dua keyword literal: `true` atau `false` (semua huruf kecil).
* Tidak bisa diisi angka `1` atau `0` seperti pada bahasa C/C++.
* Konstanta `Boolean.TRUE` dan `Boolean.FALSE` dapat dipakai untuk menampilkan nilai kebenaran, namun `boolean` **tidak memiliki** konsep urutan nilai maksimum/minimum numerik ataupun atribut `.BYTES`/`.SIZE`.

---

## 5. Konsep Tambahan Penting

### 5.1. Mengapa `String` Bukan Tipe Data Primitif?

`String` (contoh: `"=====CHAR====="`) merupakan tipe data **non-primitif / *reference* (*high-level*)**, bukan primitif, karena:

* **Ukurannya dinamis (tidak *fixed*):** Panjang teks bisa berupa 1 huruf, 1 kata, 1 kalimat, hingga paragraf panjang.
* **Tersusun dari primitif:** `String` pada dasarnya dibentuk oleh rangkaian beberapa karakter `char`.
* **Memiliki kapabilitas manipulasi:** Sebagai objek, `String` menyediakan banyak operasi/method bawaan yang tidak dimiliki tipe primitif.

### 5.2. Tidak Ada Tipe `unsigned` pada Bilangan Bulat Java

Berbeda dengan bahasa **C** atau **C++**, Java **tidak memiliki keyword `unsigned`** untuk `byte`, `short`, `int`, dan `long`:

* Pada C/C++, `unsigned byte` (8 bit) menghilangkan nilai negatif sehingga rentangnya menjadi `0` hingga `255` (batas atasnya dua kali lipat dari tipe bertanda).
* Di Java, seluruh tipe bilangan bulat bersifat ***signed*** (selalu memiliki sisi negatif dan non-negatif). Satu-satunya tipe primitif Java yang bersifat *unsigned* adalah **`char`** (0–65535).

---

## 6. Jebakan Umum (*Common Pitfalls*)

1. **Lupa tanda kurung saat menjumlahkan di dalam `println`:**
   * `"nilai integer i = " + i + 1` menghasilkan **penggabungan teks** (*string concatenation*). Jika `i = 10`, outputnya menjadi `101`, bukan `11`.
   * Gunakan tanda kurung: `"nilai integer i = " + (i + 1)` agar penjumlahan dieksekusi lebih dulu.
2. **Lupa sufiks `f` pada `float` atau `L` pada nilai `long` besar:**
   * `float f = -8.5;` $\rightarrow$ error kompilasi (dianggap `double`).
   * `long l = 3000000000;` $\rightarrow$ error kompilasi (dianggap `int` yang melampaui batas).
3. **Salah memasukkan literal bertipe besar ke tipe kecil:**
   * `int i = 10L;` $\rightarrow$ error kompilasi.
4. **Salah mengira `Double.MIN_VALUE` dan `Float.MIN_VALUE` bernilai negatif:**
   * Keduanya bernilai positif mendekati nol (`4.9E-324` dan `1.4E-45`).
5. **Menulis `Int.MAX_VALUE` atau `Char.BYTES`:**
   * Nama *wrapper class* yang benar adalah `Integer` dan `Character`.
6. **Memakai petik ganda untuk `char`:**
   * `char c = "A";` $\rightarrow$ error kompilasi karena `"A"` adalah `String`. Wajib gunakan `'A'`.
7. **Mengira `boolean` punya `.BYTES` atau `.SIZE`:**
   * `Boolean.BYTES` dan `Boolean.SIZE` tidak ada di Java dan akan menyebabkan error kompilasi.
8. **Menguji overflow langsung pada `byte`/`short` lewat `(b + 1)`:**
   * Pada Java, ekspresi `b + 1` otomatis dipromosikan ke `int` sehingga `byte b = 127; println(b + 1);` mencetak `128`, bukan `-128`. Demo overflow langsung dengan `+ 1` terjadi pada `int` (atau `long`).
9. **Salah penamaan `package`:**
   * Nama `package` tidak boleh diawali angka (misalnya `package 9TipeData;`). Gunakan huruf kecil tanpa awalan angka, misalnya `package tipedata;`.
10. **Format desimal pada `printf` berbeda antar sistem:**
    * Pada OS/JVM ber-locale Indonesia (`id_ID`), `%.2f` dapat mencetak koma (`3,85`), sedangkan pada locale `en_US` mencetak titik (`3.85`).

---

## 7. Tugas Praktikum

### Judul: Program Profil & Inspeksi Tipe Data Primitif (`ProfilTipeData.java`)

Buat sebuah program Java yang menggabungkan materi sebelumnya (**deklarasi & assignment terpisah**, **`println` / `print` / `printf`**, dan *escape sequence* **`\n`**) dengan seluruh **8 tipe data primitif** serta *wrapper class* yang telah dipelajari.

### Ketentuan Pengerjaan

1. **Struktur File & Package:**
   * Buat folder `tipedata` di dalam workspace VS Code kamu.
   * Buat file `ProfilTipeData.java` dengan deklarasi `package tipedata;` (ingat: nama package tidak boleh diawali angka).
   * Nama class wajib `public class ProfilTipeData` dengan method `main`.
2. **Deklarasi 8 Tipe Data Primitif:**
   * Deklarasikan dan isi **seluruh 8 tipe data primitif** berikut dengan nilai persis seperti di bawah ini:
     * `byte semester` diisi `2` (**wajib dipisah**: baris deklarasi dulu, lalu baris assignment).
     * `short tahunMasuk` diisi `2025`
     * `int idRegistrasi` diisi `2147483647` (batas maksimum `int`)
     * `long totalByteServer` diisi `8000000000L` (wajib memakai sufiks `L`)
     * `float versiAplikasi` diisi `1.5f` (wajib memakai sufiks `f`)
     * `double indeksPresisi` diisi `3.85d` (memakai sufiks `d`)
     * `char kelas` diisi `'C'` (wajib petik tunggal)
     * `boolean statusAktif` diisi `true`
3. **Variasi Output & Escape Sequence:**
   * Gunakan kombinasi `System.out.println()`, `System.out.print()`, `System.out.printf()`, dan minimal 2 buah `\n`.
   * Gunakan *format specifier* yang tepat pada `printf`: `%d` (bilangan bulat), `%.1f` dan `%.2f` (bilangan desimal), `%c` (karakter), dan `%b` (boolean).
4. **Inspeksi *Wrapper Class*:**
   * Tampilkan `MAX_VALUE`, `MIN_VALUE`, `BYTES`, dan `SIZE` untuk `byte`, `short`, `int`, dan `long`.
   * Tampilkan `MAX_VALUE`, `MIN_VALUE`, `BYTES`, dan `SIZE` untuk `float` dan `double`.
   * Tampilkan `BYTES` dan `SIZE` untuk `char` (gunakan `Character`).
   * Tampilkan nilai `Boolean.TRUE` dan `Boolean.FALSE` untuk `boolean`.
5. **Simulasi *Integer Overflow*:**
   * Tampilkan hasil `(idRegistrasi + 1)` di dalam `println` menggunakan tanda kurung agar tidak terjadi *string concatenation*.
6. **Batasan Materi:**
   * Jangan gunakan `Scanner` (input pengguna), `if/else`, perulangan, ataupun operator aritmatika lain selain `(idRegistrasi + 1)`.

### Hasil Output yang Diharapkan

*(Catatan: pada locale Indonesia, angka desimal pada `printf` dapat tampil menggunakan koma `1,5` dan `3,85`; keduanya valid.)*

```text
=== PROFIL DATA APLIKASI ===
Semester        : 2 (byte)
Tahun Masuk     : 2025 (short)
ID Registrasi   : 2147483647 (int)
Total Byte Srv  : 8000000000 (long)
Versi Aplikasi  : 1.5 (float)
Indeks Presisi  : 3.85 (double)
Kelas           : C (char)
Status Aktif    : true (boolean)

=== INSPEKSI KAPASITAS MEMORI ===
BYTE    | min: -128 | max: 127 | 1 bytes (8 bit)
SHORT   | min: -32768 | max: 32767 | 2 bytes (16 bit)
INT     | min: -2147483648 | max: 2147483647 | 4 bytes (32 bit)
LONG    | min: -9223372036854775808 | max: 9223372036854775807 | 8 bytes (64 bit)
FLOAT   | min: 1.4E-45 | max: 3.4028235E38 | 4 bytes (32 bit)
DOUBLE  | min: 4.9E-324 | max: 1.7976931348623157E308 | 8 bytes (64 bit)
CHAR    | 2 bytes (16 bit)
BOOLEAN | false / true

=== SIMULASI INTEGER OVERFLOW ===
ID awal         : 2147483647
ID + 1          : -2147483648
```

### Checklist Pengecekan Mandiri

* [ ] Folder bernama `tipedata` dan file bernama `ProfilTipeData.java` (nama file sama persis dengan nama class `public`).
* [ ] Baris pertama kode berisi `package tipedata;` (tidak diawali angka, tidak ada error merah di VS Code).
* [ ] Kedelapan tipe data primitif (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`) seluruhnya terpakai.
* [ ] Minimal ada satu variabel (`semester`) yang deklarasi dan *assignment*-nya dipisah baris.
* [ ] Literal `long` memakai sufiks `L`, literal `float` memakai sufiks `f`, literal `double` memakai sufiks `d`, dan `char` memakai petik tunggal `'C'`.
* [ ] Kode mengombinasikan `System.out.println()`, `System.out.print()`, `System.out.printf()`, dan escape sequence `\n`.
* [ ] `Wrapper class` ditulis tepat dengan huruf kapital (`Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character`, `Boolean`) dan tidak mencoba memanggil `Boolean.BYTES` atau `Boolean.SIZE`.
* [ ] Simulasi overflow mencetak **`-2147483648`**, bukan `21474836471` (tanda kurung `(idRegistrasi + 1)` terpasang benar).
* [ ] Program terkompilasi dan berjalan bersih tanpa error (`javac tipedata/ProfilTipeData.java && java tipedata.ProfilTipeData`).