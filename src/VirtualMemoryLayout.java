public class VirtualMemoryLayout {
    // En esta actividad cada entero ocupa 4 bytes.
    private static final int INT_BYTES = 4;

    // Dirección base (virtual) de cada matriz en memoria lineal.
    private final long m1Base;
    private final long m2Base;
    private final long m3Base;
    // Total de referencias y total de páginas virtuales necesarias.
    private final long totalReferences;
    private final long totalPages;

    public VirtualMemoryLayout(SimulationConfig config) {
        // Tamaño en bytes de cada matriz.
        long m1Bytes = (long) config.getNf1() * config.getNc1() * INT_BYTES;
        long m2Bytes = (long) config.getNf2() * config.getNc2() * INT_BYTES;
        long m3Bytes = (long) config.getNf1() * config.getNc2() * INT_BYTES;
        long totalBytes = m1Bytes + m2Bytes + m3Bytes;

        // Orden en memoria: M1, luego M2, luego M3.
        this.m1Base = 0L;
        this.m2Base = m1Base + m1Bytes;
        this.m3Base = m2Base + m2Bytes;
        // Por cada (i,j): se leen 2*NC1 elementos (M1 y M2) y se escribe 1 en M3.
        this.totalReferences = (long) config.getNf1() * config.getNc2() * ((2L * config.getNc1()) + 1L);
        // Techo de totalBytes / pageSize sin usar flotantes.
        this.totalPages = (totalBytes + config.getPageSize() - 1L) / config.getPageSize();
    }

    public long getM1Base() {
        return m1Base;
    }

    public long getM2Base() {
        return m2Base;
    }

    public long getM3Base() {
        return m3Base;
    }

    public long getTotalReferences() {
        return totalReferences;
    }

    public long getTotalPages() {
        return totalPages;
    }

    public static int getIntBytes() {
        return INT_BYTES;
    }
}
