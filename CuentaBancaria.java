
package SISTEMA_BANCO;

import java.util.Scanner;


public class CuentaBancaria {
    private String titular;
    private Integer numeroCuenta;
    private Integer saldo;
    private Scanner scanner;

    public CuentaBancaria(String titular, Integer numeroCuenta, Integer saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.scanner = new Scanner(System.in);
    }

    public void informacionUsuario() {
        System.out.println("Nombre del usuario: " + this.titular);
        System.out.println("Número de cuenta: " + this.numeroCuenta);
        System.out.println("Saldo total : " + this.saldo);
    }

    public void depositar(){
        System.out.println("Ingresa el total que deseas depositar");
        Integer totalDep = scanner.nextInt();
        if (totalDep > 0) {
            saldo += totalDep;
            System.out.println("Tu saldo actual es: " + saldo);
        } else {
            System.out.println("Monto inválido.");
        }
    }

public void transferir(){
    System.out.println("Ingresa el monto que deseas transferir");
    Integer totalTran = scanner.nextInt();
    if(totalTran > 0 && totalTran <= saldo){
        saldo -= totalTran;
        System.out.println("Se transfirió exitosamente: " + totalTran);
        System.out.println("Tu saldo actual es: " + saldo);
    }else{
        System.out.println("Monto inválido o insuficiente.");
    }
}

public void retirar(){
    System.out.println("¿Cuánto deseas retirar");
    Integer totalRet = scanner.nextInt();

    if(totalRet > 0 && totalRet <= saldo){
        saldo -= totalRet;
        System.out.println("Su retiro fue de: " + totalRet);
        System.out.println("Tu saldo actual es: " + saldo);
    }else{
        System.out.println("Monto inválido o insuficiente.");
    }
    }

    public static void main(String[] var0) {
        CuentaBancaria cuenta = new CuentaBancaria("Leidy", 123, 10000);
        cuenta.informacionUsuario();
        cuenta.depositar();
        cuenta.transferir();
        cuenta.retirar();

    }
    }


