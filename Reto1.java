import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double saldo, monto, comision, total;

        System.out.print("Ingresa tu saldo: ");
        saldo = leer.nextDouble();

        System.out.print("Ingresa el monto a transferir: ");
        monto = leer.nextDouble();

        comision = Math.ceil(monto * 0.08);
        total = monto + comision;

        System.out.println("Comision: " + comision);
        System.out.println("Total a descontar: " + total);

        if (saldo >= total) {
            System.out.println("Te alcanza. Te quedan " + (saldo - total));
        } else {
            System.out.println("No te alcanza. Te faltan " + (total - saldo));
        }

        leer.close();
    }
}