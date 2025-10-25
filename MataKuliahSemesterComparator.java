import java.util.Comparator;

public class MataKuliahSemesterComparator implements Comparator<MataKuliah> {
    @Override
    public int compare(MataKuliah m1, MataKuliah m2) {
        if (m1.getSemester() != m2.getSemester()) {
            return Integer.compare(m1.getSemester(), m2.getSemester());
        }
        return m1.getNama().compareToIgnoreCase(m2.getNama());
    }
}
