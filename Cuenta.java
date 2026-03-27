
/**
 * Write a description of class Cuenta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion ;
    private int cantDespositosRealizado;
    private int cantRetirosRealizados;
    private static int cantCuentasCreadas;
    
    
    public Cuenta(String nombreCuentaHabiente, double pSaldo){
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        codCuenta +=cantCuentasCreadas;
        cantCuentasCreadas++;
        fechaCreacion = establecerFechaCreacion();
    }
    public Cuenta(double pSaldo){
        this.nombreCuentaHabiente = "No asignado";
        this.saldo = pSaldo;
        this.codCuenta += cantCuentasCreadas;
        cantCuentasCreadas++;
        fechaCreacion = establecerFechaCreacion();
    }
    private String establecerFechaCreacion(){
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente){
        this.nombreCuentaHabiente=pNombreCuentaHabiente;
    }
    public String getCodCuenta(){
        return this.codCuenta;
    }
    public String getNombreCuentaHabiente(){
        return this.nombreCuentaHabiente;
    }
    public double getSaldo(){
        return this.saldo;
    }
    public double depositar(double monto){
        this.saldo += monto;
        return saldo;
    }
    public double retirar(double monto){
        this.saldo-= monto;
        return saldo;
    }
    private boolean validarRetiro(double monto){
            return this.saldo >= monto;
    }
    public static int getCantCuentasCreadas(){
        return cantCuentasCreadas;
    }
    public String toString(){
        String msg = "";
    
        msg += "========== Estado de Cuenta ==========\n";
        msg += "Código: " + this.codCuenta + "\n";
        msg += "Nombre: " + this.nombreCuentaHabiente + "\n";
        msg += "Fecha de creación: " + this.fechaCreacion +"\n";
        msg += "Saldo Disponible: " + this.saldo + "\n";
        msg += "=====================================\n\n";
        return msg;
    }
}