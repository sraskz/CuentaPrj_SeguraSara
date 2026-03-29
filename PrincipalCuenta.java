/**
 * @author Sara Segura
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
  /**
   * Ejecuta el programa principal y gestiona el flujo del menú de usuario.
   * @param args los argumentos de la línea de comandos
   */
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<Cuenta> cuentas = new ArrayList<>();
    int actual = -1;
    
    Cuenta cuentaActual = null; 

    System.out.println("======================================");
    System.out.println("           Manejo de Cuentas          ");
    System.out.println("======================================");
    boolean salir = false;
    
    while (!salir) {
      System.out.println("\nMenú principal");
      System.out.println("1) Crear Cuenta");
      System.out.println("2) Conocer la cantidad de Cuentas Creadas");
      System.out.println("3) Listar Cuentas");
      System.out.println("4) Seleccionar Cuenta actual");
      System.out.println("5) Asignar el nombre del cuenta habiente");
      System.out.println("6) Depositar");
      System.out.println("7) Retirar");
      System.out.println("8) Consultar Saldo");
      System.out.println("9) Consultar Estado (toString)");
      System.out.println("10) Salir");
      System.out.print("Opción: ");
      String op = sc.nextLine().trim();
      
      switch (op) {
        case "1": 
          System.out.println("\n--- Crear Nueva Cuenta ---");
          System.out.print("¿Desea ingresar nombre? (s/n): ");
          String respuesta = sc.nextLine().trim().toLowerCase();
          double saldoInicial;
          if (respuesta.equals("s")) {
            System.out.print("Ingrese el nombre: ");
            String nombre = sc.nextLine().trim();
            System.out.print("Ingrese el saldo inicial: ");
            saldoInicial = Double.parseDouble(sc.nextLine().trim());
            cuentas.add(new Cuenta(nombre, saldoInicial));
          } else {
            System.out.print("Ingrese el saldo inicial: ");
            saldoInicial = Double.parseDouble(sc.nextLine().trim());
            cuentas.add(new Cuenta(saldoInicial));
          }
          System.out.println("Cuenta creada exitosamente.");
          break;
        
        case "2": 
          System.out.println("\n--- Cantidad de Cuentas Creadas ---");
          System.out.println("Total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
          break;
        
        case "3": 
          System.out.println("\n--- Listado de Cuentas ---");
          if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas creadas.");
          } else {
            for (int i = 0; i < cuentas.size(); i++) {
              Cuenta c = cuentas.get(i);
              // Uso de getters para respetar el private
              System.out.println((i + 1) + ") " + c.getCodCuenta() + 
                               " - " + c.getNombreCuentaHabiente() +
                               " - Saldo: $" + c.getSaldo() +
                               (i == actual ? " [ACTUAL]" : ""));
            }
          }
          break;
        
        case "4": 
          System.out.println("\n--- Seleccionar Cuenta Actual ---");
          if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas disponibles.");
            break;
          }
          for (int i = 0; i < cuentas.size(); i++) {
            System.out.println((i + 1) + ") " + cuentas.get(i).getCodCuenta() + 
                               " - " + cuentas.get(i).getNombreCuentaHabiente());
          }
          System.out.print("Seleccione el número: ");
          try {
            int seleccion = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (seleccion >= 0 && seleccion < cuentas.size()) {
              actual = seleccion;
              cuentaActual = cuentas.get(actual); 
              System.out.println("Cuenta seleccionada: " + cuentaActual.getCodCuenta());
            } else {
              System.out.println("Número inválido.");
            }
          } catch (NumberFormatException e) {
            System.out.println("Ingrese un número válido.");
          }
          break;

        case "5":
          if (cuentaActual == null) {
            System.out.println("Primero debe seleccionar una cuenta (opción 4).");
            break;
          }
          System.out.print("Ingrese el nuevo nombre: ");
          String nuevoNombre = sc.nextLine().trim();
          if (!nuevoNombre.isEmpty()) {
            cuentaActual.setNombreCuentaHabiente(nuevoNombre);
            System.out.println("Nombre actualizado.");
          }
          break;
        
        case "6": 
          if (cuentaActual == null) {
            System.out.println("Seleccione una cuenta primero.");
            break;
          }
          System.out.print("Monto a depositar: ");
          try {
            double monto = Double.parseDouble(sc.nextLine().trim());
            System.out.println("Nuevo saldo: $" + cuentaActual.depositar(monto));
          } catch (NumberFormatException e) {
            System.out.println("Monto inválido.");
          }
          break;
        
        case "7": 
          if (cuentaActual == null) {
            System.out.println("Seleccione una cuenta primero.");
            break;
          }
          System.out.print("Monto a retirar: ");
          try {
            double montoR = Double.parseDouble(sc.nextLine().trim());
            double saldoPrevio = cuentaActual.getSaldo();
            double saldoNuevo = cuentaActual.retirar(montoR);
            if (saldoPrevio == saldoNuevo) {
                System.out.println("Retiro fallido (fondos insuficientes o monto inválido).");
            } else {
                System.out.println("Retiro exitoso. Nuevo saldo: $" + saldoNuevo);
            }
          } catch (NumberFormatException e) {
            System.out.println("Monto inválido.");
          }
          break;
        
        case "8": 
          if (cuentaActual == null) {
            System.out.println("Seleccione una cuenta primero.");
            break;
          }
          System.out.println("Titular: " + cuentaActual.getNombreCuentaHabiente());
          System.out.println("Saldo: $" + cuentaActual.getSaldo());
          break;
        
        case "9": 
          if (cuentaActual == null) {
            System.out.println("Seleccione una cuenta primero.");
            break;
          }
          System.out.println(cuentaActual.toString());
          break;
        
        case "10": 
          salir = true;
          System.out.println("Saliendo...");
          break;
        
        default:
          System.out.println("Opción inválida.");
      }
    }
    sc.close();
  }
}
