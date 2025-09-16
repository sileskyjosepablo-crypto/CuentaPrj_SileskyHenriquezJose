import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {
    private static ArrayList<Cuenta> cuentas = new ArrayList<>();
    private static Cuenta cuentaActual;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    crearCuenta(sc);
                    break;
                case 2:
                    System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCuentasCreadas());
                    break;
                case 3:
                    listarCuentas();
                    break;
                case 4:
                    seleccionarCuenta(sc);
                    break;
                case 5:
                    depositar(sc);
                    break;
                case 6:
                    retirar(sc);
                    break;
                case 7:
                    consultarSaldo();
                    break;
                case 8:
                    consultarEstado();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\nMenú principal");
        System.out.println("1) Crear Cuenta");
        System.out.println("2) Conocer la cantidad de Cuentas Creadas");
        System.out.println("3) Listar Cuentas");
        System.out.println("4) Seleccionar Cuenta actual");
        System.out.println("5) Depositar");
        System.out.println("6) Retirar");
        System.out.println("7) Consultar Saldo");
        System.out.println("8) Consultar Estado (toString)");
        System.out.println("0) Salir");
        System.out.print("Elija una opción: ");
    }

    private static void crearCuenta(Scanner sc) {
        System.out.print("Ingrese saldo inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine(); // limpiar buffer

        System.out.print("¿Desea ingresar nombre del cuentaHabiente? (s/n): ");
        String respuesta = sc.nextLine();

        Cuenta nuevaCuenta;
        if (respuesta.equalsIgnoreCase("s")) {
            System.out.print("Nombre del cuentaHabiente: ");
            String nombre = sc.nextLine();
            nuevaCuenta = new Cuenta(saldo, nombre);
        } else {
            nuevaCuenta = new Cuenta(saldo);
            System.out.print("Ingrese posteriormente el nombre del cuentaHabiente: ");
            String nombre = sc.nextLine();
            nuevaCuenta.setCuentaHabiente(nombre);
        }

        cuentas.add(nuevaCuenta);
        System.out.println("Cuenta creada exitosamente.");
    }

    private static void listarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
            return;
        }
        for (int i = 0; i < cuentas.size(); i++) {
            System.out.println((i + 1) + ") " + cuentas.get(i).toString());
        }
    }

    private static void seleccionarCuenta(Scanner sc) {
        listarCuentas();
        if (cuentas.isEmpty()) return;

        System.out.print("Ingrese el número de lista de la cuenta a seleccionar: ");
        int indice = sc.nextInt();
        if (indice >= 1 && indice <= cuentas.size()) {
            cuentaActual = cuentas.get(indice - 1);
            System.out.println("Cuenta seleccionada: " + cuentaActual.toString());
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private static void depositar(Scanner sc) {
        if (cuentaActual != null) {
            System.out.print("Monto a depositar: ");
            double monto = sc.nextDouble();
            System.out.println("Saldo actual: " + cuentaActual.depositar(monto));
        } else {
            System.out.println("Debe seleccionar una cuenta primero.");
        }
    }

    private static void retirar(Scanner sc) {
        if (cuentaActual != null) {
            System.out.print("Monto a retirar: ");
            double monto = sc.nextDouble();
            System.out.println("Saldo actual: " + cuentaActual.retirar(monto));
        } else {
            System.out.println("Debe seleccionar una cuenta primero.");
        }
    }

    private static void consultarSaldo() {
        if (cuentaActual != null) {
            System.out.println("Saldo: " + cuentaActual.getSaldo());
        } else {
            System.out.println("Debe seleccionar una cuenta primero.");
        }
    }

    private static void consultarEstado() {
        if (cuentaActual != null) {
            System.out.println(cuentaActual.toString());
        } else {
            System.out.println("Debe seleccionar una cuenta primero.");
        }
    }
}
