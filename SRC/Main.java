import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Gestor semanal de gastos\n");


        ArrayList<String> conceptos = new ArrayList<>();
        ArrayList<String> categorias = new ArrayList<>();
        ArrayList<Double> montos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String respuesta = "s";


        while (respuesta.equalsIgnoreCase("s")) {
            registrarGasto(conceptos, categorias, montos, scanner);

            System.out.print("¿Deseas registrar otro gasto? (s/n): ");
            respuesta = scanner.nextLine();
            System.out.println(); // Salto de línea para que se vea limpio
        }


        mostrarGastos(conceptos, categorias, montos);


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


        for (int i = 0; i < conceptos.size(); i++) {

            System.out.printf("%d.- %-12s | %-12s | $%.2f\n",
                    (i + 1),
                    conceptos.get(i),
                    categorias.get(i),
                    montos.get(i));
        }
    }
}
