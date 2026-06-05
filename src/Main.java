import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Se crea el objeto AddressBook
        AddressBook agenda = new AddressBook("contactos.csv");

        // Se cargan los contactos desde el archivo
        agenda.load();

        int opcion = 0;

        do {
            System.out.println("\n===== AGENDA TELEFÓNICA =====");
            System.out.println("1. Listar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Buscar contacto");
            System.out.println("5. Guardar cambios");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            // Validar que el usuario escriba un número
            while (!scanner.hasNextInt()) {
                System.out.println("Opción inválida. Debes ingresar un número.");
                scanner.nextLine();
                System.out.print("Selecciona una opción: ");
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    agenda.list();
                    break;

                case 2:
                    agenda.create(scanner);
                    break;

                case 3:
                    agenda.delete(scanner);
                    break;

                case 4:
                    agenda.search(scanner);
                    break;

                case 5:
                    agenda.save();
                    break;

                case 6:
                    agenda.save();
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta nuevamente.");
                    break;
            }

        } while (opcion != 6);

        scanner.close();
    }
}