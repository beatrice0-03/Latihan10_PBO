import java.util.*;

public class ContohComparable {
    public static void main(String[] args) {
        List<Mahasiswa> daftarMhs = new ArrayList<>();
        daftarMhs.add(new Mahasiswa("Andi", 3.9));
        daftarMhs.add(new Mahasiswa("Budi", 3.7));
        daftarMhs.add(new Mahasiswa("Cici", 3.9));

        System.out.println("=== Sebelum diurutkan (Mahasiswa) ===");
        for (Mahasiswa m : daftarMhs) {
            System.out.println(m);
        }

        Collections.sort(daftarMhs);

        System.out.println("\n=== Setelah diurutkan (Mahasiswa, pakai Comparable) ===");
        for (Mahasiswa m : daftarMhs) {
            System.out.println(m);
        }

        List<MataKuliah> daftarMk = new ArrayList<>();
        daftarMk.add(new MataKuliah("A", 3, 3));
        daftarMk.add(new MataKuliah("B", 3, 2));
        daftarMk.add(new MataKuliah("C", 3, 1));
        daftarMk.add(new MataKuliah("D", 3, 3));

        System.out.println("\n=== Sebelum diurutkan (MataKuliah) ===");
        for (MataKuliah mk : daftarMk) {
            System.out.println(mk);
        }

        Collections.sort(daftarMk, new MataKuliahSemesterComparator());

        System.out.println("\n=== Setelah diurutkan (MataKuliah, pakai Comparator) ===");
        for (MataKuliah mk : daftarMk) {
            System.out.println(mk);
        }
    }
}
