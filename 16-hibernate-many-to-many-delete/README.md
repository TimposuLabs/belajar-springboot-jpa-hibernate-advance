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

## Delete

Khusus untuk menghapus entitas `Course` Dalam relasi **Many-to-Many** secara bersih (tanpa meninggalkan data sampah atau menyebabkan error constraint), di dalam DAO sebagai berikut:

```java
@Override
@Transactional
public void deleteCourseById(Integer id) {
    Course course = entityManager.find(Course.class, id);
    
    if (course != null) {
        // get a student
        Set<Student> students = course.getStudents();
        
        // break association
        for (Student student : students) {
            student.getCourses().remove(course);
        }
    
        entityManager.remove(course);
    }
}
```

Berikut adalah penjelasan langkah demi langkahnya:

#### 1. `@Transactional`

Anotasi ini memastikan seluruh proses di dalam metode ini berada dalam satu transaksi database. Jika salah satu langkah gagal, seluruh perubahan akan dibatalkan (rollback). Ini sangat penting karena kita melakukan perubahan pada beberapa tabel sekaligus (`course` dan tabel penghubung `course_student`).

#### 2. `entityManager.find(Course.class, id)`

Mencari data `Course` berdasarkan ID di database. Objek yang ditemukan akan berstatus **Persistent/Managed** (terkelola oleh Hibernate).

#### 3. `course.getStudents()`

Mengambil koleksi siswa yang mengambil kursus tersebut. Karena relasinya **Many-to-Many**, data ini biasanya diambil dari tabel penghubung (junction table) seperti `course_student`.

#### 4. Break Association (Memutus Relasi)

```java
for (Student student : students) {
    student.getCourses().remove(course);
}
```
Ini adalah bagian paling krusial dalam relasi **Bi-directional Many-to-Many**.

* **Masalah**: Jika Anda langsung menghapus `course`, Hibernate mungkin akan error karena data `course` tersebut masih direferensikan oleh objek `Student` di memori Java atau di tabel penghubung.

* **Solusi**: Anda harus melakukan iterasi ke setiap siswa yang mengambil kursus tersebut, lalu menghapus kursus itu dari daftar kursus (`Set<Course>`) milik masing-masing siswa. Ini secara otomatis akan menghapus baris terkait di tabel penghubung (`course_student`) saat transaksi selesai.

#### 5. `entityManager.remove(course)`

Setelah hubungan dengan semua siswa diputus, barulah objek course itu sendiri aman untuk dihapus dari tabel course di database.

### ❓Kenapa harus ada loop "Break Association"?

Dalam relasi Many-to-Many yang menggunakan `mappedBy` (sisi Inverse), sisi `Course` bukanlah "pemilik" sah dari tabel penghubung. Pemiliknya adalah sisi `Student`.

Jika Anda menghapus `Course` tanpa memutus hubungan dari sisi `Student`, database akan menolak penghapusan karena adanya **Foreign Key Constraint Violation** (ada data di tabel penghubung yang masih menunjuk ke ID kursus tersebut).

✍️ Implementasi ini sangat standar untuk aplikasi berbasis Hibernate  atau Spring Boot agar integritas data tetap terjaga. 




