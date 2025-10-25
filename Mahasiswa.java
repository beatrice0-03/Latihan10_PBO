public class Mahasiswa implements Comparable<Mahasiswa> {
    private String nama;
    private double ipk;

    public Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        this.ipk = ipk;
    }

    public String getNama() {
        return nama;
    }

    public double getIpk() {
        return ipk;
    }

    @Override
    public int compareTo(Mahasiswa mhsLain) {
        if (this.ipk < mhsLain.ipk) return 1;
        if (this.ipk > mhsLain.ipk) return -1;
        return this.nama.compareToIgnoreCase(mhsLain.nama);
    }

    @Override
    public String toString() {
        return nama + " (IPK: " + ipk + ")";
    }
}
