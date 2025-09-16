import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Cuenta {
    // ===== Atributo de CLASE (subrayado en UML) =====
    private static int cuentasCreadas = 0;

    // ===== Atributos de INSTANCIA =====
    private String codCuenta = "cta-";            // Valor fijo según el diagrama
    private String fechaCreacion;
    private double saldo;
    private String cuentaHabiente;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    // ===== Constructores =====
    public Cuenta(double saldo) {
        this.saldo = saldo;
        this.fechaCreacion = generarFecha();
        cuentasCreadas++;
    }

    public Cuenta(double saldo, String cuentaHabiente) {
        this.saldo = saldo;
        this.cuentaHabiente = cuentaHabiente;
        this.fechaCreacion = generarFecha();
        cuentasCreadas++;
    }

    // ===== Métodos auxiliares =====
    private String generarFecha() {
        Date ahora = new Date(System.currentTimeMillis());
        DateFormat fmt = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return fmt.format(ahora);
    }

    // ===== Operaciones =====
    public double depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            this.cantDepositosRealizados++;
        }
        return this.saldo;
    }

    public double retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }

    // ===== Getters =====
    public static int getCuentasCreadas() {
        return cuentasCreadas;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getCantDepositosRealizados() {
        return cantDepositosRealizados;
    }

    public int getCantRetirosExitososRealizados() {
        return cantRetirosExitososRealizados;
    }

    public void setCuentaHabiente(String cuentaHabiente) {
        this.cuentaHabiente = cuentaHabiente;
    }

    @Override
    public String toString() {
        return "codCuenta: " + codCuenta +
               " | cuentaHabiente: " + (cuentaHabiente != null ? cuentaHabiente : "No asignado") +
               " | saldo: " + saldo +
               " | fechaCreacion: " + fechaCreacion +
               " | cantDepositosRealizados: " + cantDepositosRealizados +
               " | cantRetirosExitososRealizados: " + cantRetirosExitososRealizados;
    }
}
