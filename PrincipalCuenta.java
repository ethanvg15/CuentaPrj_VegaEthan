
/**
 * Write a description of class PrincipalCuenta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class PrincipalCuenta {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual =-1; // indice de la cuenta seleccionada
        System.out.println("======================================");
        System.out.println("   CLI de Prueba - Clase Cuenta");
        System.out.println("======================================");
        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear cuenta");
            System.out.println("2) Cantidad de cuentas");
            System.out.println("3) Listar cuentas");
            System.out.println("4) Seleccionar cuenta");
            System.out.println("5) Asignar nombre a la cuenta (en cuenta actual)");
            System.out.println("6) Depositar (en cuenta actual)");
            System.out.println("7) Retirar (en cuenta actual)");
            System.out.println("8) Consultar saldo (en cuenta actual)");
            System.out.println("9) Consultar estado de la cuenta (actual)");
            System.out.println("10) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": 
                    System.out.print("Ingrese el titular de la cuenta: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Saldo inicial (enter para iniciar en 0): ");
                    String saldoInicial = sc.nextLine().trim();
                    Cuenta c;
                    double p = 0.0;
                    if(!saldoInicial.isEmpty()){
                        try {
                            p = Double.parseDouble(saldoInicial);
                            if(p < 0){                                    // ✅ solo negativo es inválido
                                System.out.println("Cantidad no válida, se asignará un 0");
                                p = 0.0;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Cantidad no válida, se asignará un 0");
                        }
                    }
                    if(nombre.isEmpty()){
                        c = new Cuenta(p);
                    } else {
                        c = new Cuenta(nombre, p);
                    }
                    cuentas.add(c);
                    actual = cuentas.size()-1;
                    System.out.println("Cuenta creada y seleccionada (cuenta " + actual + ").");
                    break;
                case "2":
                    System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                case "3":
                    if(cuentas.isEmpty()){
                        System.out.println("Aún no hay cuentas creadas");
                    } else{
                        for(Cuenta cuenta : cuentas){
                            System.out.println(cuenta);
                        }
                    }
                    break;
                case "4":
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas aún.");
                    }else {
                        for (int i = 0;  i < cuentas.size(); i++){
                            System.out.println(i+")" + cuentas.get(i).getCodCuenta() +
                                               " - " + cuentas.get(i).getSaldo());
                        }
                        System.out.print("Ingrese el índice de la cuenta a seleccionar: ");
                        String input = sc.nextLine().trim();
                        try {
                            int indice = Integer.parseInt(input);
                            if (indice  >= 0 && indice < cuentas.size()){
                                actual=indice;
                                System.out.println("Cuenta seleccionada: " + cuentas.get(actual).getCodCuenta());
                            } else{
                                System.out.println("Indice fuera de rango");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Entrada no valida, ingrese un número entero");
                        }
                    }    
                    break;
                case "5":
                    if(actual ==-1){
                        System.out.println("Debe seleccionar primero una cuenta");
                    } else {
                        System.out.println("Ingrese el nombre de la cuenta: ");
                        String nombreCuenta = sc.nextLine();
                        cuentas.get(actual).setNombreCuentaHabiente(nombreCuenta);
                        System.out.println("Nombre actualizado correctamente.");
                    }
                    break;
                case "6":
                    if(actual ==-1){
                        System.out.println("Debe seleccionar primero una cuenta");
                    } else {
                        System.out.print("Ingrese el monto a depositar: ");
                        String montoDeposito = sc.nextLine().trim();
                        try{
                            double monto = Double.parseDouble(montoDeposito);
                            if (monto <= 0) {
                                System.out.println("El monto debe ser mayor a 0.");
                            } else {
                                double nuevoSaldo = cuentas.get(actual).depositar(monto);
                                System.out.println("Depósito exitoso. Nuevo saldo: " + nuevoSaldo);
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Debe de ingresar un monto válido");
                        }
                    
                    }
                    break;
                case "7":
                    if(actual ==-1){
                        System.out.println("Debe seleccionar primero una cuenta");
                    } else{
                        System.out.print("Ingrese el monto a retirar: ");
                        String montoRetiro = sc.nextLine().trim();
                        try{
                            double monto = Double.parseDouble(montoRetiro);
                            if (monto <= 0) {
                                System.out.println("El monto debe ser mayor a 0.");
                            } else {
                                if(monto > cuentas.get(actual).getSaldo()){
                                    System.out.println("El monto a retirar excede su saldo actual");
                                } else{
                                    double saldoRetiro= cuentas.get(actual).retirar(monto);
                                    System.out.println("Retiro exitoso. Nuevo saldo: " + saldoRetiro);
                                }
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Monto invalido");
                        }
                    }       
                    break;
                case "8":
                    if(actual ==-1){
                        System.out.println("Debe seleccionar primero una cuenta");
                    } else{
                        System.out.printf("Cuenta %s: %.2f%n", cuentas.get(actual).getCodCuenta(),
                                                                cuentas.get(actual).getSaldo());

                    }
                case "9":
                    if(actual ==-1){
                        System.out.println("Debe seleccionar primero una cuenta");
                    } else{
                        System.out.println(cuentas.get(actual));
                    }
                    break;
                case "10":
                    salir = true;
                    System.out.println("Gracias por usar el programa");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
    }
}
}
