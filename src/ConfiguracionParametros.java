public class ConfiguracionParametros {
    // Dimensiones de M1 (NF1 x NC1) y M2 (NF2 x NC2), tamaño de página y archivo de salida.
    private final int nf1;
    private final int nc1;
    private final int nf2;
    private final int nc2;
    private final int pageSize;
    private final String outputFile;

    public ConfiguracionParametros(int nf1, int nc1, int nf2, int nc2, int pageSize, String outputFile) {
        this.nf1 = nf1;
        this.nc1 = nc1;
        this.nf2 = nf2;
        this.nc2 = nc2;
        this.pageSize = pageSize;
        this.outputFile = outputFile;
    }

    public static ConfiguracionParametros fromArgs(String[] args) {
        // Se esperan que hayan exactamente 6 argumentos.
        if (args.length != 6) {
            throw new IllegalArgumentException("Error: se esperaban 6 argumentos.");
        }

        int nf1;
        int nc1;
        int nf2;
        int nc2;
        int pageSize;
        String outputFile;

        try {
            // Conversión de texto a enteros.
            nf1 = Integer.parseInt(args[0]);
            nc1 = Integer.parseInt(args[1]);
            nf2 = Integer.parseInt(args[2]);
            nc2 = Integer.parseInt(args[3]);
            pageSize = Integer.parseInt(args[4]);
            outputFile = args[5];
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Error: NF1, NC1, NF2, NC2 y TP deben ser enteros.");
        }

        // No se permiten tamaños nulos o negativos.
        if (nf1 <= 0 || nc1 <= 0 || nf2 <= 0 || nc2 <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Error: todos los valores numéricos deben ser mayores que 0.");
        }

        // Regla de multiplicación de matrices: columnas de M1 = filas de M2.
        if (nc1 != nf2) {
            throw new IllegalArgumentException("Error: NC1 debe ser igual a NF2 para multiplicar matrices.");
        }

        return new ConfiguracionParametros(nf1, nc1, nf2, nc2, pageSize, outputFile);
    }

    public int getNf1() {
        return nf1;
    }

    public int getNc1() {
        return nc1;
    }

    public int getNf2() {
        return nf2;
    }

    public int getNc2() {
        return nc2;
    }

    public int getPageSize() {
        return pageSize;
    }

    public String getOutputFile() {
        return outputFile;
    }
}
