package Views;

import Models.Vehiculo;
import Models.Automovil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaCLI {

    List<Vehiculo> vehiculos = new ArrayList<>();



    public Automovil crearAutomovil() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ID: ");
        int id = scanner.nextInt();

        System.out.print("Numero de pasajeros: ");
        int numPasajeros = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();

        System.out.print("Numero de ruedas: ");
        int numRuedas = scanner.nextInt();

        System.out.print("Numero de baterias: ");
        int numBaterias = scanner.nextInt();

        System.out.print("Cilindraje: ");
        double cilindraje = scanner.nextDouble();

        scanner.nextLine();
        System.out.print("Numero de motor: ");
        String numMotor = scanner.nextLine();

        System.out.print("Tipo de combustible: ");
        String tipoCombustible = scanner.nextLine();

        System.out.print("Tipo de transmision: ");
        String tipoTransmision = scanner.nextLine();

        Automovil automovil = new Automovil(
                id,
                numPasajeros,
                tipo,
                numRuedas,
                numBaterias,
                cilindraje,
                numMotor,
                tipoCombustible,
                tipoTransmision
        );

        vehiculos.add(automovil);
        return automovil;
    }

    public void imprimirVehiculos() {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehiculos registrados.");
            return;
        }

        for (Vehiculo vehiculo : vehiculos) {
            System.out.println(vehiculo);
        }
    }

    public void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Crear automovil");
            System.out.println("2. Imprimir vehiculos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    crearAutomovil();
                    break;
                case 2:
                    imprimirVehiculos();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

}
