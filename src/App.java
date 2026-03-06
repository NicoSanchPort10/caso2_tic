import java.io.IOException;

public class App {
    public static void main(String[] args) {
        try {
            // 1) Leer y validar parámetros de entrada.
            SimulationConfig config = SimulationConfig.fromArgs(args);
            // 2) Calcular cómo quedan ubicadas M1, M2 y M3 en memoria virtual.
            VirtualMemoryLayout layout = new VirtualMemoryLayout(config);
            // 3) Generar el archivo con encabezado + secuencia completa de referencias.
            ReferenceFileGenerator.generate(config, layout);
            System.out.println("Archivo generado en: " + config.getOutputFile());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.out.println("Uso: java -cp bin App <NF1> <NC1> <NF2> <NC2> <TP> <archivo_salida>");
            System.out.println("Ejemplo: java -cp bin App 4 6 6 8 64 salida.txt");
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo: " + e.getMessage());
        }
    }
}
