public class Teacher extends Person {
    private int numCourses;
    private String[] courses;
    private static final int MAX_COURSES = 10; // Maksimal mengampu 10 matkul

    // Constructor: Menyiapkan data dosen
    public Teacher(String name, String address) {
        super(name, address);
        numCourses = 0;
        courses = new String[MAX_COURSES];
    }

    // Fungsi menambah mata kuliah
    public boolean addCourse(String course) {
        // Cek dulu, kalau matkul sudah ada, tidak bisa ditambah lagi
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) return false; 
        }
        courses[numCourses] = course;
        numCourses++;
        return true;
    }

    // Fungsi menghapus mata kuliah
    public boolean removeCourse(String course) {
        int index = -1;
        // Cari matkulnya ada di urutan ke berapa
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                index = i;
                break;
            }
        }
        
        // Jika tidak ketemu, gagal hapus
        if (index == -1) return false;

        // Jika ketemu, geser data supaya rapi
        for (int i = index; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }
        numCourses--;
        return true;
    }

    // Format tampilan: Teacher: Nama(Alamat)
    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}
