import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ReferenceFileGenerator {
    public static void generate(SimulationConfig config, VirtualMemoryLayout layout) throws IOException {
        // Abrimos el archivo una sola vez y escribimos todo de forma secuencial.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(config.getOutputFile()))) {
            writeHeader(writer, config, layout);
            writeAllReferences(writer, config, layout);
        }
    }

    private static void writeHeader(BufferedWriter writer, SimulationConfig config, VirtualMemoryLayout layout)
            throws IOException {
        // Encabezado solicitado por el formato de la actividad.
        writer.write("TP=" + config.getPageSize());
        writer.newLine();
        writer.write("NF1=" + config.getNf1());
        writer.newLine();
        writer.write("NC1=" + config.getNc1());
        writer.newLine();
        writer.write("NF2=" + config.getNf2());
        writer.newLine();
        writer.write("NC2=" + config.getNc2());
        writer.newLine();
        writer.write("NR=" + layout.getTotalReferences());
        writer.newLine();
        writer.write("NP=" + layout.getTotalPages());
        writer.newLine();
    }

    private static void writeAllReferences(BufferedWriter writer, SimulationConfig config, VirtualMemoryLayout layout)
            throws IOException {
        // Mismo orden de acceso del pseudocódigo de multiplicación del enunciado.
        for (int i = 0; i < config.getNf1(); i++) {
            for (int j = 0; j < config.getNc2(); j++) {
                for (int k = 0; k < config.getNc1(); k++) {
                    writeReference(writer, "M1", i, k, layout.getM1Base(), config.getNc1(), config.getPageSize());
                    writeReference(writer, "M2", k, j, layout.getM2Base(), config.getNc2(), config.getPageSize());
                }
                writeReference(writer, "M3", i, j, layout.getM3Base(), config.getNc2(), config.getPageSize());
            }
        }
    }

    private static void writeReference(
            BufferedWriter writer,
            String matrixName,
            int row,
            int col,
            long baseAddress,
            int totalColumns,
            int pageSize) throws IOException {
        // Row-major: ((fila * columnas) + columna) * 4 bytes + base de la matriz.
        long address = baseAddress + (((long) row * totalColumns + col) * VirtualMemoryLayout.getIntBytes());
        // Traducción de dirección virtual a (página, desplazamiento).
        long page = address / pageSize;
        long offset = address % pageSize;
        writer.write("[" + matrixName + "-" + row + "-" + col + "]," + page + "," + offset);
        writer.newLine();
    }
}
