## One to Many

Dalam relasi **One-to-Many** antara `Classes` (Satu/One) dan `Student` (Banyak/Many), pihak yang menggunakan atribut `mappedBy` adalah `Classes` (Sisi "`One`").

Berikut penjelasannya sesuai standar JPA/Hibernate:

### 1. Kenapa Classes yang menggunakan `mappedBy`?

Dalam aturan database relasional, `Foreign Key` (kolom kunci) selalu diletakkan di tabel yang "Banyak/Many" (`Student`). Karena tabel `Student` yang memegang kunci fisik di database, maka dalam kode Java:

* `Student` disebut sebagai **Owner** (Pemilik Relasi).
* `Classes` disebut sebagai **Inverse Side** (Sisi Referensi), sehingga ia harus menggunakan `mappedBy`.

### Contoh Implementasi Tabel

#### Sisi `Student` (Pemilik Relasi)

Sisi ini yang mengelola kolom `class_id` di database.

```java
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "class_id") // Nama kolom Foreign Key di tabel student
    private Classes classes;
}
```

#### Sisi `Classes` (Yang Menggunakan `mappedBy`)

Atribut `mappedBy` merujuk pada nama variabel `classes` yang ada di dalam class `Student`.

```java
@Entity
public class Classes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;

    // mappedBy = "classes" (merujuk ke field 'classes' di class Student)
    @OneToMany(mappedBy = "classes", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();
}
```

### 3. Ringkasan Aturan `mappedBy`

| Posisi |	Entitas	 | Anotasi	Menggunakan `mappedBy`? |	Keterangan |
| --- | --- | --- | --- |
| **One**	| `Classes` |	`@OneToMany` |	**Ya**	| Memberitahu Hibernate bahwa relasi diatur oleh entity `Student`.|
| **Many**	| `Student`	| `@ManyToOne`	| **Tidak** |	Menggunakan `@JoinColumn` karena ia pemilik `Foreign Key` secara fisik. |

### Tips

* __Inisialisasi List :__ Selalu inisialisasi `List<Student> students = new ArrayList<>();` di sisi `Classes` untuk menghindari `NullPointerException`.
* __Helper Method :__ Disarankan membuat method `addStudent(Student s)` di dalam entity `Classes` untuk memastikan kedua sisi terhubung secara konsisten dalam memori Java sebelum disimpan ke database menggunakan Spring Data JPA.

## Eager vs Lazy

Dalam Hibernate, Eager dan Lazy Fetching adalah strategi untuk mengambil/read data relasional dari database.

### 1. Lazy Fetching (Default untuk Collections)

**Lazy Fetching** adalah strategi "tunda". Hibernate hanya akan mengambil data entity utama terlebih dahulu. Data relasi baru akan diambil dari database jika dan hanya jika Anda memanggilnya (misalnya melalui method `getter`).

* **Cara Kerja:** Hibernate membuat objek "Proxy" (palsu). Query `SELECT` tambahan hanya dijalankan jika data tersebut dipanggil.
* **Kelebihan:** Menghemat memori dan mempercepat beban awal objek utama.
* **Kekurangan:** Berisiko menyebabkan `LazyInitializationException` jika data diakses setelah Session ditutup. Juga dapat memicu masalah **N+1 Query**.

```java
@OneToMany(mappedBy = "classes", fetch = FetchType.LAZY)
List<Student> students = new ArrayList<>();
```

### 2. Eager Fetching (Default untuk Single Object)

**Eager Fetching** adalah strategi di mana Hibernate akan mengambil entity utama beserta seluruh entity yang berelasi dengannya secara langsung dalam satu waktu (biasanya menggunakan `JOIN`).

* **Cara Kerja:** Saat kita mengambil objek utama, Hibernate otomatis mengambil semua data relasinya.
* **Kelebihan:** Data selalu tersedia, tidak ada risiko `LazyInitializationException`.
* **Kekurangan:** Performa menurun jika data relasi sangat besar atau banyak, karena query menjadi sangat berat.

```java
@ManyToOne(fetch = FetchType.EAGER)
@JoinColumn(name = "class_id")
private Classes classes;
```

### Perbandingan

| Fitur |	Lazy Fetching	| Eager Fetching |
| --- | --- | --- |
| **Waktu Load** |	Saat data dibutuhkan (On-demand)	| Langsung (Initial load) |
| **Performa**	| Lebih efisien untuk data besar	| Lebih lambat jika relasi banyak |
| **Default**	| `@OneToMany`, `@ManyToMany`	| `@ManyToOne`, `@OneToOne`
| **Metode Query** |	Multiple queries (kecuali di-join) |	Single query dengan JOIN |


### Default Fetch Type

| Tipe Relasi	| Default Fetch Type	| Penjelasan |
| --- | --- | --- |
| `@ManyToOne`	| **EAGER** |	Saat mengambil data anak (contoh: `Student`), data induk (contoh: `Classes`) otomatis ikut diambil. |
| `@OneToOne`	| **EAGER** |	Saat mengambil entitas utama, entitas yang berelasi 1-ke-1 langsung ikut dimuat. |
| `@OneToMany` |	**LAZY** |	Koleksi data anak tidak akan dimuat sampai Anda memanggil metode `.getStudents()`. |
| `@ManyToMany` |	**LAZY** |	Karena potensi data yang sangat besar, Hibernate tidak akan memuat relasi ini secara otomatis. |

### Rekomendasi Penggunaan
1. Gunakan **Lazy** secara default untuk hampir semua relasi guna menjaga performa aplikasi.
2. Gunakan **Eager** hanya jika Anda yakin 100% bahwa data relasi tersebut akan selalu digunakan setiap kali objek utama dipanggil.
3. Untuk mengatasi masalah performa pada Lazy, gunakan **Join Fetch** dalam query HQL/JPQL agar data diambil secara selektif dalam satu query.

> **TIPS Menghapal:**
> * Relasi yang berakhiran "**...ToOne**" secara default adalah **EAGER**.
> * Relasi yang berakhiran "**...ToMany**" secara default adalah **LAZY**.