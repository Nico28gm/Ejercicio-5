import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controlador controlador = new Controlador();
        Vista vista = new Vista();

        int opcion = 0;
        while (opcion != 3) {
            System.out.print(vista.mostrarMenu());
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException ime) {
                System.out.println("Entrada inválida. Ingrese un número entre 1 y 3.");
                sc.nextLine();
                opcion = 0;
            }

            if (opcion == 1) { // listar
                List<Proceso> lista = controlador.listarOrdenadosPorPid();
                System.out.println(vista.construirListado(lista));

            } else if (opcion == 2) { // ejecutar
                System.out.print(vista.solicitarPrioridadOpcional());
                int ans = safeReadInt(sc, 1, 2, "Opción inválida. Se ejecutará sin prioridad.");
                List<String> resultados;
                if (ans == 1) {
                    System.out.print(vista.solicitarPrioridad());
                    Integer pr = safeReadIntNullable(sc);
                    resultados = (pr == null) ? controlador.ejecutarTodos() : controlador.ejecutarTodos(pr);
                } else {
                    resultados = controlador.ejecutarTodos();
                }
                System.out.println(vista.construirResultadosEjecucion(resultados));

            } else if (opcion == 3) { // salir
                System.out.println("Saliendo. ¡Hasta luego!");
            }
        }
        sc.close();
    }

    private static int safeReadInt(Scanner sc, int min, int max, String msgError) {
        try {
            int v = sc.nextInt();
            sc.nextLine();
            if (v < min || v > max) {
                System.out.println(msgError);
                return -1;
            }
            return v;
        } catch (InputMismatchException ime) {
            sc.nextLine();
            System.out.println(msgError);
            return -1;
        }
    }

    private static Integer safeReadIntNullable(Scanner sc) {
        try {
            int v = sc.nextInt();
            sc.nextLine();
            return v;
        } catch (InputMismatchException ime) {
            sc.nextLine();
            return null;
        }
    }
}
