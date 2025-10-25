public class MataKuliah {
    private String nama;
    private int sks;
    private int semester;

    public MataKuliah(String nama, int sks, int semester) {
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    @Override
    public String toString() {
        return nama + ", " + sks + " SKS, semester " + semester;
    }
}
