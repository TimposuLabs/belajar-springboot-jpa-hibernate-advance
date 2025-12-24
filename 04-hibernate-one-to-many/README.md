## One to Many

Dalam relasi **One-to-Many** antara `Classes` (Satu/One) dan `Student` (Banyak/Many), pihak yang menggunakan atribut `mappedBy` adalah `Classes` (Sisi "`One`").

Berikut penjelasannya sesuai standar JPA/Hibernate:

### 1. Kenapa Classes yang menggunakan `mappedBy`?

Dalam aturan database relasional, `Foreign Key` (kolom kunci) selalu diletakkan di tabel yang "Banyak/Many" (`Student`). Karena tabel `Student` yang memegang kunci fisik di database, maka dalam kode Java:

* `Student` disebut sebagai **Owner** (Pemilik Relasi).
* `Classes` disebut sebagai **Inverse Side** (Sisi Referensi), sehingga ia harus menggunakan `mappedBy`.

### Contoh Implementasi Tabel

* #### Sisi `Student` (Pemilik Relasi)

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

* #### Sisi `Classes` (Yang Menggunakan `mappedBy`)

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
