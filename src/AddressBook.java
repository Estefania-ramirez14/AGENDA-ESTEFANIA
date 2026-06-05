import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBook {

    // Atributo HashMap que guarda los contactos
    // La llave será el número telefónico
    // El valor será el nombre del contacto
    private HashMap<String, String> contactos;

    // Nombre del archivo donde se guardarán los contactos
    private final String archivo;

    // Constructor
    public AddressBook(String archivo) {
        this.archivo = archivo;
        this.contactos = new HashMap<>();
    }

    // Método load: carga los contactos desde el archivo CSV
    public void load() {
        File file = new File(archivo);

        if (!file.exists()) {
            System.out.println("No existe el archivo de contactos. Se creará uno nuevo al guardar.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                // Se separa la línea usando la coma
                String[] datos = linea.split(",", 2);

                if (datos.length == 2) {
                    String numero = datos[0].trim();
                    String nombre = datos[1].trim();

                    contactos.put(numero, nombre);
                }
            }

            System.out.println("Contactos cargados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al cargar los contactos: " + e.getMessage());
        }
    }

    // Método save: guarda los contactos en el archivo CSV
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {

            for (Map.Entry<String, String> contacto : contactos.entrySet()) {
                bw.write(contacto.getKey() + "," + contacto.getValue());
                bw.newLine();
            }

            System.out.println("Contactos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar los contactos: " + e.getMessage());
        }
    }

    // Método list: muestra todos los contactos
    public void list() {
        System.out.println("\nContactos:");

        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {
            for (Map.Entry<String, String> contacto : contactos.entrySet()) {
                System.out.println(contacto.getKey() + " : " + contacto.getValue());
            }
        }
    }

    // Método create: crea un nuevo contacto
    public void create(Scanner scanner) {
        System.out.print("Ingresa el número telefónico: ");
        String numero = scanner.nextLine();

        System.out.print("Ingresa el nombre del contacto: ");
        String nombre = scanner.nextLine();

        if (contactos.containsKey(numero)) {
            System.out.println("Ese número ya existe. Se actualizará el contacto.");
        }

        contactos.put(numero, nombre);
        save();

        System.out.println("Contacto creado correctamente.");
    }

    // Método delete: elimina un contacto por número telefónico
    public void delete(Scanner scanner) {
        System.out.print("Ingresa el número telefónico que deseas eliminar: ");
        String numero = scanner.nextLine();

        if (contactos.containsKey(numero)) {
            contactos.remove(numero);
            save();

            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("No se encontró un contacto con ese número.");
        }
    }

    // Funcionalidad adicional: buscar contacto
    public void search(Scanner scanner) {
        System.out.print("Ingresa el número telefónico que deseas buscar: ");
        String numero = scanner.nextLine();

        if (contactos.containsKey(numero)) {
            System.out.println("Contacto encontrado:");
            System.out.println(numero + " : " + contactos.get(numero));
        } else {
            System.out.println("No se encontró un contacto con ese número.");
        }
    }
}
