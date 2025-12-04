import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("¿Cuántos popochos tiene en su casa?");
        int popochos = scan.nextInt();

        if (popochos<0) {
            System.out.println("Imposible tener un número negativo de popochos");
        }else if (popochos==0) {
            System.out.println("Debería conseguir un popocho de inmediato");
        }else if (popochos==1) {
            System.out.println("Ese popocho está muy mimado");
        }else if (popochos==2 || popochos==3) {
            System.out.println("Ese popocho está muy mimado");
        }else {
            System.out.println("¡Demasiados popochos! No quedará espacio en la cama...");
        }

        for (int i=0;i<popochos;i++) {
            System.out.println("El popochito... " + (i+1) + " Zzz...  está durmiendo");
        }

        System.out.println("Todos los popochitos están durmiendo y tranquilos");
        System.out.println("Esta es una nueva línea de código.");
        System.out.println("Esto lo ha hecho otra persona!!!!!!!.");




    }
}
