/**
 * @author Sara Segura
 */

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta extends PrincipalCuenta {

  private String codCuenta = "cta-";
  private double saldo;
  private String nombreCuentaHabiente;
  private String fechaCreacion;
  private int cantDepositosRealizados; 
  private int cantRetirosExitososRealizados;
  private static int cantCuentasCreadas = 0;
  
  /**
   * Constructor principal que crea una cuenta con nombre y saldo inicial.
   * @param nombreCuentaHabiente El nombre del titular de la cuenta
   * @param pSaldo El saldo inicial de la cuenta
     */
  public Cuenta(String nombreCuentaHabiente, double pSaldo) { 
    this.nombreCuentaHabiente = nombreCuentaHabiente;
    saldo = pSaldo;
    codCuenta += (++cantCuentasCreadas);
    fechaCreacion = establecerFechaCreacion(); 
    cantDepositosRealizados = 0;
    cantRetirosExitososRealizados = 0;
  }
  /**
   * Constructor que crea una cuenta con saldo inicial y nombre por defecto.
   * @param pSaldo El saldo inicial de la cuenta
   */
  public Cuenta(double pSaldo) {
    this("Sin nombre", pSaldo);
  }
  /**
   * Establece el nombre del titular de la cuenta.
   * @param pNombreCuentaHabiente El nuevo nombre del titular
   */
  public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
    this.nombreCuentaHabiente = pNombreCuentaHabiente;
  }
  /**
   * Obtiene el código único de la cuenta.
   * @return El código de la cuenta en formato "cta-"
   */
  public String getCodCuenta() {
    return codCuenta;
  }  
   /**
   * Obtiene el saldo actual de la cuenta.
   * @return El saldo actual como double
   */
  public double getSaldo() {
    return saldo;  
  }
   /**
   * Realiza un depósito en la cuenta si el monto es positivo.
   * @param monto La cantidad a depositar
   * @return El nuevo saldo después del depósito
   */
  public double depositar(double monto) {
      if (monto > 0) {
      saldo += monto;
      cantDepositosRealizados++;
    }
    return saldo;
  }
  /**
   * Realiza un retiro de la cuenta si hay fondos suficientes.
   * @param monto La cantidad a retirar
   * @return El nuevo saldo después del retiro
   */
  public double retirar(double monto) {
    if (validarRetiro(monto)) {
      saldo -= monto;
      cantRetirosExitososRealizados++;
    }
    return saldo;
  }
  /**
   * Valida si un retiro puede realizarse.
   * @param monto La cantidad a validar para retiro
   * @return true si el retiro es válido, false en caso contrario
   */
  private Boolean validarRetiro(double monto) {
    return monto > 0 && saldo >= monto;
  }
  /**
   * Obtiene la cantidad total de cuentas creadas.
   * @return El número total de cuentas creadas
   */
  public static int getCantCuentasCreadas() {
    return cantCuentasCreadas;
  }
  /**
   * Establece la fecha de creación actual formateada.
   * @return La fecha actual en formato "dd/MM/yy HH:mm:ss"
   */
  private String establecerFechaCreacion() {
    Date fecha = new Date(System.currentTimeMillis());
    DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
    return formatoFecha.format(fecha);
  }
  
  /**
   * Retorna una representación en string del estado de la cuenta.
   * @return String con toda la información de la cuenta formateada
   */
  public String toString() {
    String msg = "";
    msg += "========== Estado de Cuenta ==========\n";
    msg += "Código: " + codCuenta + "\n";
    msg += "Saldo: " + saldo + "\n";
    msg += "Nombre: " + nombreCuentaHabiente + "\n";
    msg += "Fecha Creacion: (" + fechaCreacion + ")\n";
    msg += "Cantidad de depositos realizados " + cantDepositosRealizados + "\n";
    msg += "cantidad de retiros exitosos realizados: " + cantRetirosExitososRealizados + "\n";
    msg += "=====================================\n\n";
    return msg;
  }
  public String getNombreCuentaHabiente() {
    return nombreCuentaHabiente;
    }
}