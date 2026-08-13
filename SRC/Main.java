import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Gestor semanal de gastos\n");

        // 1. Inicializamos los ArrayList y el Scanner
        ArrayList<String> conceptos = new ArrayList<>();
        ArrayList<String> categorias = new ArrayList<>();
        ArrayList<Double> montos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String respuesta = "s";

        // 2. Usamos un ciclo while para registrar gastos hasta que el usuario decida parar
        while (respuesta.equalsIgnoreCase("s")) {
            registrarGasto(conceptos, categorias, montos, scanner);

            System.out.print("¿Deseas registrar otro gasto? (s/n): ");
            respuesta = scanner.nextLine();
            System.out.println(); // Salto de línea para que se vea limpio
        }

        // 3. Mostramos todos los gastos al final
        mostrarGastos(conceptos, categorias, montos);

        // Cerramos el scanner por buenas prácticas
        scanner.close();
    }

    public static void registrarGasto(
            ArrayList<String> conceptos,
            ArrayList<String> categorias,
            ArrayList<Double> montos,
            Scanner scanner)
    {
        System.out.print("En que se gastó: ");
        String concepto = scanner.nextLine();
        conceptos.add(concepto);

        System.out.print("Grupo al que pertenece: ");
        String categoria = scanner.nextLine();
        categorias.add(categoria);

        System.out.print("Monto del gasto (Ej. 20.00): ");

        double monto = Double.parseDouble(scanner.nextLine());
        montos.add(monto);

        System.out.println("¡Gasto guardado!");
    }

    public static void mostrarGastos(
            ArrayList<String> conceptos,
            ArrayList<String> categorias,
            ArrayList<Double> montos)
    {
        System.out.println("GASTOS REGISTRADOS\n");

        // Recorremos las listas usando el tamaño de cualquiera de ellas (todas tienen el mismo tamaño)
        for (int i = 0; i < conceptos.size(); i++) {
            // El formato %d es para números enteros, %-12s alinea el texto, y %.2f asegura 2 decimales.
            System.out.printf("%d.- %-12s | %-12s | $%.2f\n",
                    (i + 1),
                    conceptos.get(i),
                    categorias.get(i),
                    montos.get(i));
        }
    }
}
