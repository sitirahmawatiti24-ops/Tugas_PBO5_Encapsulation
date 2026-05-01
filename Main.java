import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SIMULASI DATA AKADEMIK ===");

        // 1. Simulasi Input Mahasiswa
        System.out.print("Masukkan Nama Mahasiswa: ");
        String namaMhs = input.nextLine();
        System.out.print("Masukkan Alamat Mahasiswa: ");
        String alamatMhs = input.nextLine();

        Student mhs = new Student(namaMhs, alamatMhs);
        
        // Menambah 2 mata kuliah contoh
        mhs.addCourseGrade("PBO", 90);
        mhs.addCourseGrade("Basis Data", 85);

        // 2. Simulasi Input Dosen
        System.out.println("\n--- Input Data Dosen ---");
        System.out.print("Masukkan Nama Dosen: ");
        String namaDosen = input.nextLine();
        System.out.print("Masukkan Alamat Dosen: ");
        String alamatDosen = input.nextLine();

        Teacher dosen = new Teacher(namaDosen, alamatDosen);
        
        // Menambah mata kuliah yang diampu
        dosen.addCourse("PBO");
        dosen.addCourse("Struktur Data");

        // 3. Menampilkan Output Sesuai toString()
        System.out.println("\n=== HASIL SIMULASI ===");
        System.out.println(mhs.toString());
        mhs.printGrades();
        System.out.println("Rata-rata Nilai: " + mhs.getAverageGrade());

        System.out.println("\n" + dosen.toString());
        
        // Coba hapus mata kuliah
        System.out.println("\n--- Tes Hapus Matkul Dosen ---");
        if (dosen.removeCourse("Struktur Data")) {
            System.out.println("Mata kuliah 'Struktur Data' berhasil dihapus.");
        } else {
            System.out.println("Mata kuliah tidak ditemukan.");
        }

        input.close();
    }
}
