# Catatan Belajar Java Dasar — Operator Aritmatika

- **Sumber Materi:** Belajar Java [Dasar] - 10 - Operator Aritmatika (*Kelas Terbuka*)
- **Referensi Video:** http://www.youtube.com/watch?v=FlbBdWUC0YU
- **Lingkungan IDE di Video:** IntelliJ IDEA (template *Command Line App*, nama project `10-Operator Aritmatika`, *base package* `com.tutorial`, class `Main` di `src/com/tutorial/Main.java`, JDK `10.0.2`)
- **Prasyarat Terkait:** `print`/`println`/`printf`, *escape sequence* `\n`, variabel & *reassignment*, tipe data primitif (`int`, `float`, `double`), *string concatenation* (`+`), aturan literal & sufiks (`f`), serta *wrapper class*

---

## 1. Gambaran Umum & Persiapan Struktur Program

Dalam pemrograman Java, **operator aritmatika** digunakan untuk melakukan perhitungan matematis dasar terhadap nilai numerik (baik literal maupun variabel). Java menyediakan lima operator aritmatika biner (*binary operators*, artinya membutuhkan dua operan di kiri dan kanan operator):

| No | Operasi | Simbol di Kode Java | Contoh Ekspresi | Fungsi Utama |
| :-: | :--- | :-: | :--- | :--- |
| 1 | Penjumlahan | `+` | `a + b` | Menjumlahkan dua nilai numerik (atau menggabungkan teks jika bertemu `String`) |
| 2 | Pengurangan | `-` | `a - b` | Mengurangi operan kiri dengan operan kanan |
| 3 | Perkalian | `*` | `a * b` | Mengalikan dua nilai numerik (bukan huruf `x` atau simbol `×`) |
| 4 | Pembagian | `/` | `a / b` | Membagi operan kiri dengan operan kanan (*truncation* jika kedua operan bertipe bulat) |
| 5 | Modulus | `%` | `a % b` | Menghasilkan **sisa pembagian** bilangan bulat (atau sisa bagi *floating-point*) |

> **Catatan Konvensi Project vs `package`:**
> Pada demo di video, folder project diberi nama `10-Operator Aritmatika` (mengandung angka di awal dan spasi). Itu valid untuk **nama folder/project di IDE**, tetapi **tidak valid** sebagai nama `package` Java. Di dalam kode sumbernya, nama *package* tetap menggunakan aturan yang benar: `package com.tutorial;` (huruf kecil semua, tanpa angka di awal, tanpa spasi). Saat mengerjakan di VS Code, biasakan nama folder *package* pun selalu huruf kecil tanpa awalan angka.

### Deklarasi Variabel Awal

Seluruh eksperimen pada materi ini diawali dengan dua variabel operan dan satu variabel penampung hasil yang dideklarasikan secara terpisah (tanpa nilai awal):

```java
// Operasi Aritmatika

int variable1 = 10;
int variable2 = 5;

int hasil;
```

Perhatikan dua konsep penting dari materi sebelumnya yang langsung diterapkan di sini:
1. Variabel `hasil` boleh dideklarasikan tanpa inisialisasi terlebih dahulu (`int hasil;`), **asalkan** diberi nilai melalui *assignment* sebelum pertama kali dibaca atau dicetak. Jika langsung dicetak sebelum diisi nilai, kompilator akan menampilkan galat `variable hasil might not have been initialized`.
2. Karena setiap operasi di bawahnya merujuk ke `variable1` dan `variable2`, mengubah nilai di dua baris atas saja akan otomatis memperbarui hasil seluruh perhitungan di bawahnya saat program dijalankan ulang dari atas ke bawah.

---

## 2. Pembahasan Mendalam Lima Operator Aritmatika

### 2.1 Penjumlahan (`+`)

Bentuk paling dasar untuk menjumlahkan dua variabel bertipe `int` lalu menampilkannya:

```java
// 1. Penjumlahan
hasil = variable1 + variable2;
System.out.println(variable1 + " + " + variable2 + " = " + hasil);
```

- **Alur kerja:** Java mengevaluasi sisi kanan tanda `=` terlebih dahulu (`variable1 + variable2`), menyimpan nilai hasilnya ke RAM di slot `hasil`, lalu meneruskannya ke `System.out.println`.
- **Dua peran berbeda dari simbol `+`:**
  - Pada baris `hasil = variable1 + variable2;`, kedua sisi adalah `int`, sehingga `+` berperan sebagai **operator penjumlahan aritmatika** (`5 + 3` menghasilkan `8`).
  - Pada baris `System.out.println(variable1 + " + " + variable2 + " = " + hasil);`, begitu bertemu literal `String` (`" + "`), simbol `+` berperan sebagai **penggabungan teks (*string concatenation*)**.
- **Kerapian spasi pada teks output:** Jika ditulis `"+"` dan `"="` tanpa spasi di kiri-kanannya, output akan menempel menjadi `5+3=8`. Menambahkan spasi (`" + "` dan `" = "`) menghasilkan format yang jauh lebih terbaca: `5 + 3 = 8`.
- **Sifat dinamis variabel:** Saat nilai `variable2` diubah dari `3` menjadi `6`, hasil cetak otomatis ikut berubah dari `5 + 3 = 8` menjadi `5 + 6 = 11` tanpa perlu menyentuh baris rumus atau baris cetak.

---

### 2.2 Pengurangan (`-`)

Operasi pengurangan menggunakan tanda minus (`-`) dan pada demo ini ditampilkan dengan `System.out.printf`:

```java
// 2. Pengurangan
hasil = variable1 - variable2;
System.out.printf("%d - %d = %d \n",variable1,variable2,hasil);
```

- **Mekanisme *reassignment*:** Variabel `hasil` diisi ulang (*reassign*) **tanpa menulis ulang tipe data `int`**. Nilai lama hasil penjumlahan di memori otomatis **ditimpa** oleh nilai baru hasil pengurangan. Menulis `int hasil = ...;` lagi di dalam blok `main` yang sama akan menyebabkan *compile error* (`variable hasil is already defined`).
- **Hasil bilangan negatif:** Karena `int` di Java bersifat *signed* (*two's complement*), operasi seperti `5 - 6` menghasilkan `-1` secara normal tanpa galat.
- **Aturan `printf` yang tampak jelas:**
  - *Format specifier* `%d` digunakan untuk bilangan bulat desimal (*decimal integer*).
  - Urutan argumen setelah string format **harus sesuai** urutan kemunculan `%d`: argumen ke-1 (`variable1`) mengisi `%d` pertama, argumen ke-2 (`variable2`) mengisi `%d` kedua, dan argumen ke-3 (`hasil`) mengisi `%d` ketiga.
  - `printf` **tidak** otomatis berpindah baris, sehingga *escape sequence* `\n` wajib ditambahkan di akhir teks agar output operasi berikutnya turun ke baris baru.
- **Catatan kerapian spasi & argumen (perlu diperbaiki di kode kamu):**
  - String format `"%d - %d = %d \n"` memiliki **spasi berlebih di akhir baris** sebelum `\n` (*trailing space*). Biasakan menulis tanpa spasi sebelum `\n`: `"%d - %d = %d\n"`.
  - Setelah tanda koma antar argumen, standar kerapian Java memberi satu spasi: `(..., variable1, variable2, hasil);`, bukan dempet tanpa spasi.

---

### 2.3 Perkalian (`*`)

Di Java (dan mayoritas bahasa pemrograman lain), simbol perkalian adalah **tanda bintang (*asterisk*) `*`**:

```java
// 3. Perkalian
hasil = variable1 * variable2;
System.out.printf("%d x %d = %d \n",variable1,variable2,hasil);
```

- **Bedakan simbol operasi vs teks tampilan:**
  - Di dalam ekspresi matematika kode Java, **wajib** memakai `*` (`variable1 * variable2`). Memakai huruf `x` atau karakter `×` di ekspresi kode akan menyebabkan *syntax error*.
  - Di dalam tanda petik dua `"%d x %d = %d\n"`, karakter `x` **boleh** digunakan karena bagian tersebut hanyalah teks tampilan (*string literal*) yang dibaca manusia, bukan kode yang dihitung oleh Java.
- Dengan `variable1 = 5` dan `variable2 = 6`, output yang muncul adalah `5 x 6 = 30`. Dengan `10` dan `5`, output menjadi `10 x 5 = 50`.

---

### 2.4 Pembagian (`/`) — Perilaku Bilangan Bulat vs Desimal

Operator pembagian di Java adalah **garis miring maju (*forward slash*) `/`**. Bagian ini menyimpan salah satu perilaku paling penting dan paling sering menjadi jebakan bagi pemula.

#### A. Pembagian Bilangan Bulat (`int / int`)

```java
// 4. Pembagian
hasil = variable1 / variable2;
System.out.printf("%d / %d = %d \n",variable1,variable2,hasil);
```

- Saat `variable1 = 5` dan `variable2 = 6`, secara matematis nilai sebenarnya adalah $5 \div 6 = 0.8333\ldots$ *(koreksi kecil dari ucapan di video yang sempat menyebut $0.13333\ldots$ — nilai eksaknya adalah $0.8333\ldots$)*.
- Namun output di konsol Java adalah:
  ```text
  5 / 6 = 0
  ```
- **Mengapa bisa `0`, bukan `1` atau `0.83`?**
  - Kedua operan (`variable1` dan `variable2`) bertipe `int`, dan wadah penampung `hasil` juga bertipe `int`.
  - Dalam Java, pembagian `int / int` melakukan **pemotongan bagian desimal (*truncation toward zero*)** — **bukan pembulatan** (*rounding*). Angka di belakang koma langsung dibuang begitu saja, sehingga `0.8333...` menjadi `0` (dan `11 / 5 = 2.2` menjadi `2`).
- Jika dua nilai habis dibagi, misalnya `10 / 5`, hasilnya tepat dan bersih: `10 / 5 = 2`.

#### B. Pembagian Bilangan Desimal (`float / float`)

Untuk memperoleh hasil pembagian berkoma, operan-operannya perlu bertipe *floating-point* (`float` atau `double`):

```java
float a = 6;
float b = 5;
float hasilFloat = a / b;
System.out.println(a + " / " + b + " = " + hasilFloat);
```

- Output yang dihasilkan:
  ```text
  6.0 / 5.0 = 1.2
  ```
- **Mengapa `float a = 6;` berhasil di-*compile* tanpa sufiks `f`?**
  - Literal `6` dan `5` tanpa titik desimal adalah literal **`int`**, bukan `double`. Java mengizinkan **pelebaran otomatis (*implicit widening conversion*)** dari nilai `int` ke `float` (`6` otomatis disimpan sebagai `6.0f`).
  - Sebaliknya, jika kamu menulis `float a = 6.0;` (pakai titik desimal tanpa sufiks `f`), Java akan **menolak kompilasi** karena `6.0` dianggap literal `double` (64-bit) yang tidak muat secara otomatis ke `float` (32-bit) — saat itulah sufiks `f` wajib ditulis (`6.0f`).
- **Jebakan klasik yang wajib diwaspadai (catatan tambahan penting):**
  - Menulis `float hasilFloat = variable1 / variable2;` saat `variable1` dan `variable2` **masih bertipe `int`** **TIDAK** akan menghasilkan desimal!
  - Java mengevaluasi sisi kanan `=` terlebih dahulu: `int / int` (`5 / 6`) dipotong menjadi `0` (*int*), baru setelah itu `0` diubah ke `float` dan disimpan sebagai `0.0`.
  - Solusinya ada dua: ubah tipe operannya menjadi `float`/`double` (seperti contoh `a` dan `b` di atas), atau lakukan **konversi tipe data (*type casting*)** — topik yang diperkenalkan sebagai kelanjutan setelah materi ini.
- **Catatan klarifikasi istilah:** Saat menjelaskan `int / int`, dalam video sempat terucap "hasilnya tidak akan bulat" — maksud sebenarnya adalah kebalikannya: *"hasilnya tidak akan berkoma (hanya mengambil bilangan bulatnya)"*.
- **Catatan tambahan terkait pembagian dengan nol:**
  - `10 / 0` pada tipe bulat (`int`) menyebabkan *runtime error* `ArithmeticException: / by zero`.
  - `6.0f / 0.0f` pada tipe *floating-point* tidak *crash*, melainkan menghasilkan nilai khusus `Infinity` (dan `0.0f / 0.0f` menghasilkan `NaN`).

---

### 2.5 Modulus / Sisa Pembagian (`%`)

Operator modulus (`%`) menghitung **sisa** dari operasi pembagian:

```java
// 5. Modulus (sisa pembagian)
hasil = variable1 % variable2;
System.out.printf("%d %% %d = %d \n",variable1,variable2,hasil);
```

- **Cara membaca dan menghitung modulus:**
  - `11 % 5` → $11 \div 5 = 2$ (karena $2 \times 5 = 10$), sisanya $11 - 10 = \mathbf{1}$. Jadi `11 % 5 = 1`.
  - `12 % 5` → $12 \div 5 = 2$ (karena $2 \times 5 = 10$), sisanya $12 - 10 = \mathbf{2}$. Jadi `12 % 5 = 2`.
  - `10 % 5` → $10 \div 5 = 2$ (habis terbagi tanpa sisa). Jadi `10 % 5 = 0`.
- **Kegunaan nyata modulus di pemrograman:** mengecek apakah bilangan habis dibagi bilangan lain (misalnya genap/ganjil dengan `% 2`), menghitung sisa barang yang tidak muat dalam kotak penuh, mengatur perulangan siklus (*wrap-around*), atau mengonversi detik menjadi jam–menit–detik.

---

## 3. Jebakan Umum & Error Penting yang Wajib Dihindari

### Jebakan 1: `IllegalFormatFlagsException` saat Mencetak `%` di `printf`

Ini adalah *error* nyata yang langsung terjadi saat demo modulus dijalankan. Jika di dalam `printf` kamu menulis satu tanda persen `%` seperti ini:

```java
// SALAH — menyebabkan crash saat program dijalankan!
System.out.printf("%d % %d = %d \n", variable1, variable2, hasil);
```

Program **tetap berhasil di-*compile*** dan empat operasi pertama tetap tercetak, lalu program **berhenti mendadak (*crash*) di baris modulus** (*runtime error*, `exit code 1`) dengan pesan:

```text
Exception in thread "main" java.util.IllegalFormatFlagsException: Flags = ' '
    at java.base/java.util.Formatter$FormatSpecifier.checkText(Formatter.java:3104)
    ...
    at com.tutorial.Main.main(Main.java:38)
Process finished with exit code 1
```

- **Penyebab:** Di dalam *format string* `printf`, karakter `%` tunggal **selalu** dianggap sebagai awal dari *format specifier* (seperti `%d`, `%f`, `%s`, `%c`, `%b`). Karena karakter setelah `%` adalah spasi (`"% "`), Java `Formatter` menganggapnya sebagai *flag* yang tidak lengkap/tidak valid.
- **Solusi (*escaping* persen):** Tulis **dua tanda persen berurutan (`%%`)** agar Java mencetaknya sebagai **satu karakter `%` literal**:
  ```java
  // BENAR
  System.out.printf("%d %% %d = %d\n", variable1, variable2, hasil);
  ```
- **Perbandingan dengan `println` / `print`:** Pada `println` dan `print`, karakter `%` biasa (`" % "`) aman digunakan tanpa digandakan, karena kedua *method* tersebut tidak memproses *format specifier*. `%%` hanya wajib di *method* berformat seperti `printf` dan `String.format`.

### Jebakan 2: Salah Simbol di String Template `printf` (Bug Logika Tersembunyi)

Pada demo pengurangan, baris kode sempat tertulis:

```java
hasil = variable1 - variable2; // yang dihitung adalah PENGURANGAN
System.out.printf("%d + %d = %d \n", variable1, variable2, hasil); // SALAH simbol teks!
```

Java **tidak memprotes** baik saat kompilasi maupun saat *runtime*, sehingga konsol menampilkan pernyataan yang menyesatkan: `5 + 6 = -1`. Selalu pastikan simbol operator di dalam teks tampilan sesuai dengan simbol operator pada rumus perhitungannya.

### Jebakan 3: Memakai `x`, `×`, atau `:` sebagai Operator Kode

- Perkalian di ekspresi kode **harus** `*`, bukan `x` atau `×`.
- Pembagian di ekspresi kode **harus** `/`, bukan `:` atau `÷`.

### Jebakan 4: Mengira `int / int` Bisa Menghasilkan Desimal Jika Disimpan di `float`

Ingat urutan evaluasi Java: **sisi kanan `=` diselesaikan lebih dulu** mengikuti tipe data operan di sisi kanan, baru hasilnya ditempatkan ke tipe data variabel di sisi kiri.

### Jebakan 5: Membedakan *Exit Code* `0` vs `1`

- `Process finished with exit code 0` → program berjalan tuntas tanpa *exception*.
- `Process finished with exit code 1` → program berhenti paksa karena terjadi galat saat *runtime*.

### Jebakan 6: Pemisahan *Locale* (Titik `.` vs Koma `,`) pada `printf`

Saat mencetak bilangan pecahan dengan `printf` (misalnya `%.2f`), JVM menampilkan pemisah desimal sesuai *locale* sistem operasi (`.` pada setelan bahasa Inggris / US, `,` pada beberapa setelan wilayah Indonesia), sementara `println` selalu menggunakan titik (`.`).

---

## 4. Kode Lengkap Referensi & Output Akhir

Berikut adalah gabungan seluruh kode dari materi (dengan penulisan spasi argumen dan string format yang konsisten sebagai acuan belajar):

```java
package com.tutorial;

public class Main {
    public static void main(String[] args) {
        // Operasi Aritmatika
        int variable1 = 10;
        int variable2 = 5;

        int hasil;

        // 1. Penjumlahan
        hasil = variable1 + variable2;
        System.out.println(variable1 + " + " + variable2 + " = " + hasil);

        // 2. Pengurangan
        hasil = variable1 - variable2;
        System.out.printf("%d - %d = %d\n", variable1, variable2, hasil);

        // 3. Perkalian
        hasil = variable1 * variable2;
        System.out.printf("%d x %d = %d\n", variable1, variable2, hasil);

        // 4. Pembagian (integer division vs floating-point division)
        hasil = variable1 / variable2;
        System.out.printf("%d / %d = %d\n", variable1, variable2, hasil);

        float a = 6;
        float b = 5;
        float hasilFloat = a / b;
        System.out.println(a + " / " + b + " = " + hasilFloat);

        // 5. Modulus (sisa pembagian)
        hasil = variable1 % variable2;
        System.out.printf("%d %% %d = %d\n", variable1, variable2, hasil);
    }
}
```

Output yang dihasilkan:

```text
10 + 5 = 15
10 - 5 = 5
10 x 5 = 50
10 / 5 = 2
6.0 / 5.0 = 1.2
10 % 5 = 0
```

---

## 5. Tugas Praktikum: Kalkulator Operator Aritmatika, Distribusi & Diskon

Tugas ini menguji penguasaan **seluruh 5 operator aritmatika**, perbedaan pembagian `int` vs `float`, jebakan `int / int` ke `float`, penggunaan `%%` pada `printf`, serta materi prasyarat (deklarasi terpisah, *reassignment*, sufiks literal `f`, perataan kolom `%-21s`, konstanta *wrapper class*, komentar `//` dan `/* ... */`, dan kerapian kode).

### Ketentuan Pengerjaan

1. **Struktur File & Package:**
   - Nama `package`: `operatoraritmatika` (huruf kecil semua, tanpa angka di awal).
   - Nama file / class: `OperatorAritmatika.java` / `public class OperatorAritmatika`.
2. **Komentar:**
   - Tambahkan **komentar blok `/* ... */`** tepat di bawah baris `package` (sebelum deklarasi `public class`) yang berisi: judul praktikum, nama mahasiswa, kelas/NIM, serta deskripsi singkat program.
   - Gunakan **komentar satu baris `//`** yang rapi untuk memisahkan setiap bagian logika (Bagian 1 sampai Bagian 4 + penanda `// output` atau keterangan per sub-bagian).
3. **Variabel & Tipe Data Wajib:**
   - `int angka1 = 27;` dan `int angka2 = 6;`
   - `int hasil;` (dideklarasikan terpisah tanpa nilai awal, lalu di-*reassign* berulang kali untuk penjumlahan, pengurangan, perkalian, pembagian bulat, modulus, dan ulangi pada bagian *habis dibagi* — **tanpa** menulis ulang tipe data `int`).
   - `float a = 27;` dan `float b = 6;` (tanpa sufiks `f`, memanfaatkan *implicit widening* dari literal bulat), lalu `float hasilFloat = a / b;`.
   - `float jebakanFloat = angka1 / angka2;` (untuk membuktikan pemotongan desimal sebelum *assignment*).
   - `String namaPaket = "Modul Java";`
   - `int totalPeserta = 27;` dan `int isiPerKelompok = 6;`
   - `int jumlahKelompok = totalPeserta / isiPerKelompok;` dan `int sisaPeserta = totalPeserta % isiPerKelompok;`
   - `float hargaPaket = 50000.0f;` dan `float persenDiskon = 12.5f;` (**wajib** memakai sufiks `f`).
   - `float nilaiDiskon = hargaPaket * (persenDiskon / 100);` dan `float totalBayar = hargaPaket - nilaiDiskon;`
   - Gunakan konstanta *wrapper class* **`Integer.BYTES`** dan **`Integer.SIZE`** (dilarang *hardcode* angka `4` dan `32`).
4. **Aturan Pencetakan Output:**
   - Baris **1. Penjumlahan** wajib menggunakan `System.out.println` dengan *string concatenation* (`+`) dan spasi rapi di sekitar simbol `+` dan `=`.
   - Seluruh baris lainnya yang memakai placeholder wajib menggunakan **`System.out.printf` murni** (tanpa mencampur operator `+` di dalam argumen `printf`).
   - Gunakan *format specifier* perataan lebar kiri **`%-21s`** agar seluruh tanda titik dua (`:`) sejajar lurus secara vertikal (total lebar teks sebelum `:` tepat 21 karakter).
   - Wajib menggunakan **`%%`** setiap kali mencetak karakter `%` di dalam `printf` (baik pada baris modulus maupun baris diskon `(12.5%)`).
   - Gunakan `%.1f` untuk `hasilFloat`, `jebakanFloat`, dan `persenDiskon`; serta `%.2f` untuk nilai uang (`hargaPaket`, `nilaiDiskon`, `totalBayar`).
   - Pastikan **tidak ada spasi berlebih sebelum `\n`** (*trailing space*) dan **gunakan satu spasi setelah setiap tanda koma** antar argumen.
5. **Reassignment Habis Dibagi:**
   - Ubah nilai `angka1` menjadi `24` (tanpa menulis ulang `int`), lalu hitung ulang `hasil = angka1 / angka2;` dan `hasil = angka1 % angka2;` untuk membuktikan nilai modulus `0` saat habis dibagi.
   - Beri tepat satu baris kosong di antara setiap blok bagian menggunakan `\n` atau `System.out.println();`.
   - *(Catatan locale)* Jika terminalmu menampilkan koma `,` alih-alih titik `.` pada `printf`, itu wajar akibat setelan bahasa sistem operasi. Untuk memaksakan titik `.` sesuai contoh output di bawah, kamu boleh membiarkannya default atau menambahkan `Locale.US` (opsional, belum wajib).

### Output yang Diharapkan

```text
=== PRAKTIKUM OPERATOR ARITMATIKA ===
1. Penjumlahan       : 27 + 6 = 33
2. Pengurangan       : 27 - 6 = 21
3. Perkalian         : 27 x 6 = 162
4. Pembagian (int)   : 27 / 6 = 4
5. Modulus           : 27 % 6 = 3

=== EKSPERIMEN PEMBAGIAN DESIMAL ===
Float / Float        : 27.0 / 6.0 = 4.5
Int / Int ke Float   : 27 / 6 = 4.0 (desimal terpotong!)

=== REASSIGNMENT (HABIS DIBAGI) ===
Pembagian (24 / 6)   : 4
Modulus (24 % 6)     : 0

=== STUDI KASUS: DISTRIBUSI & DISKON ===
Nama Paket           : Modul Java
Jumlah Kelompok      : 4 kelompok
Sisa Peserta         : 3 orang
Harga Awal           : Rp50000.00
Diskon (12.5%)       : Rp6250.00
Total Bayar          : Rp43750.00
Ukuran Memori hasil  : 4 byte (32 bit)
```

### Checklist Pengecekan Mandiri Sebelum Mengumpulkan

- [ ] Nama `package` huruf kecil semua tanpa angka di awal (`package operatoraritmatika;`), sesuai nama folder.
- [ ] Nama file dan class sama persis (`OperatorAritmatika.java` / `public class OperatorAritmatika`).
- [ ] Komentar blok `/* ... */` terpasang rapi di bawah `package` (memuat judul, identitas, dan deskripsi program).
- [ ] Komentar `//` rapi, konsisten huruf kapital/spasi setelah `//`, dan memisahkan setiap bagian kode secara jelas.
- [ ] Variabel `hasil` dideklarasikan terpisah (`int hasil;`), lalu di-*reassign* berulang kali tanpa menulis ulang tipe `int`.
- [ ] Variabel `angka1` di-*reassign* menjadi `24` (tanpa `int`) untuk bagian pembagian & modulus habis dibagi.
- [ ] Literal `hargaPaket` dan `persenDiskon` memakai sufiks `f` (`50000.0f` dan `12.5f`), sedangkan `a` dan `b` menguji `int` ke `float` (`27` dan `6`).
- [ ] Baris `1. Penjumlahan` memakai `System.out.println` dengan `+`, sedangkan baris lain memakai `System.out.printf` murni tanpa mencampur `+`.
- [ ] Semua tanda `%` literal di dalam `printf` sudah ditulis sebagai `%%` (tidak ada `IllegalFormatFlagsException`, `exit code 0`).
- [ ] Simbol operator di teks tampilan sesuai dengan operasi yang dihitung (`+` penjumlahan, `-` pengurangan, `x` perkalian dengan `*`, `/` pembagian, `%` modulus).
- [ ] Seluruh tanda titik dua (`:`) lurus sejajar di kolom ke-22 (lebar label tepat 21 karakter), termasuk baris `Modulus (24 % 6)` dan `Diskon (12.5%)`.
- [ ] Tidak ada *trailing space* sebelum `\n` pada string format `printf`, dan terdapat tepat satu spasi setelah setiap tanda koma antar argumen.
- [ ] Baris terakhir menggunakan `Integer.BYTES` dan `Integer.SIZE` (bukan angka *hardcode* `4` dan `32`).
- [ ] Hasil perhitungan, huruf besar-kecil, tanda kurung, tanda baca, dan baris kosong antar bagian sama persis dengan output yang diharapkan.