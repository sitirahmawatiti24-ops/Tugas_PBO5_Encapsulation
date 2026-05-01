public class Person {
    // Variabel dibuat private (Encapsulation)
    private String name;
    private String address;

    // Constructor untuk isi data di awal
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getter untuk mengambil nama
    public String getName() {
        return name;
    }

    // Getter untuk mengambil alamat
    public String getAddress() {
        return address;
    }

    // Setter untuk mengubah alamat
    public void setAddress(String address) {
        this.address = address;
    }

    // Menampilkan informasi format name(address)
    @Override
    public String toString() {
        return name + "(" + address + ")";
    }
}
