import java.util.*;

public class TestComparator {
    public static void main(String[] args) {
        List<MataKuliah> list = new ArrayList<>();
        list.add(new MataKuliah("Pemrograman Lanjut", 3, 3));
        list.add(new MataKuliah("Basis Data", 3, 2));
        list.add(new MataKuliah("Algoritma dan Struktur Data", 3, 1));
        list.add(new MataKuliah("Pemrograman Berorientasi Objek", 3, 3));

        System.out.println("=== Sebelum diurutkan ===");
        for (MataKuliah mk : list) {
            System.out.println(mk);
        }

        Collections.sort(list, new MataKuliahSemesterComparator());

        System.out.println("\n=== Setelah diurutkan ===");
        for (MataKuliah mk : list) {
            System.out.println(mk);
        }
    }
}
