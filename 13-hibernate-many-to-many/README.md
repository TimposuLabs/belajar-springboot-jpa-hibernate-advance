## Many to Many

Dalam relasi **Many-to-Many**, penempatan `@JoinTable` dan `@JoinColumn` sebenarnya bebas diletakkan di entity mana saja (`Student` atau `Course`). Namun, ada aturan praktis (**best practice**) untuk menentukan siapa yang menjadi **Owner** (pemilik relasi).

Berikut adalah penjelasannya:

### 1️⃣ Siapa yang harus menjadi "Owner"?

Biasanya, sisi yang secara logis melakukan aksi dianggap sebagai pemilik relasi (Owner).

* Dalam kasus sekolah, Siswa (`Student`) yang mendaftar ke Mata Pelajaran (`Course`).
* Oleh karena itu, secara desain lebih masuk akal meletakkan `@JoinTable` dan `@JoinColumn` di entity `Student`.

### 2️⃣ Contoh Struktur di Sisi Student (Owner)

Jika Anda memilih `Student` sebagai _owner_, maka kodenya seperti ini:

```java
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(
        name = "student_courses", // Nama tabel penghubung
        joinColumns = @JoinColumn(name = "student_id"), // FK ke tabel Student
        inverseJoinColumns = @JoinColumn(name = "course_id") // FK ke tabel Course
    )
    private Set<Course> courses = new HashSet<>();
}
```

### 3️⃣ Apa yang terjadi di sisi Course (Inverse Side)?

Sisi satunya (`Course`)  **tidak boleh** menggunakan `@JoinColumn` lagi. Ia harus menggunakan atribut `mappedBy` untuk merujuk ke field yang ada di class `Student`.

```java
@Entity
public class Course {
    @Id
    private Long id;

    @ManyToMany(mappedBy = "courses") // "courses" adalah nama variabel di class Student
    private Set<Student> students = new HashSet<>();
}
```

### 🔁 Perbandingan Jika Terbalik

| Penempatan	| Kelebihan	| Keterangan |
| --- | --- | --- |
| **Di sisi `Student`**	| Logis secara bisnis.	| "Siswa mengambil Kursus". Paling umum digunakan. ✅ |
| **Di sisi `Course`** |	Secara teknis bisa.	| "Kursus diikuti oleh Siswa". Kurang lazim secara alur aplikasi. ⚠️ |

### 👍 Kesimpulan

* **Bisa** di mana saja, tetapi pilih salah satu. **Jangan** pasang `@JoinTable` di kedua sisi karena Hibernate akan membuat dua tabel penghubung yang berbeda, yang akan merusak integritas data Anda.
* **Sangat disarankan** meletakkannya di entitas yang paling sering menjadi titik awal operasi (dalam hal ini `Student`).
*Pastikan menggunakan `Set` daripada `List` untuk performa many-to-many yang lebih baik di Hibernate.
