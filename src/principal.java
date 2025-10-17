import java.io.*;
import java.util.Scanner;

public class principal {
    static Scanner sc = new Scanner(System.in);
    static Artista artistaPredefinido = new Artista(1, "Leonardo Da Vinci", "Italiana");

    public static void main(String[] args) {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ MUSEO ---");
            System.out.println("1. Crear pintura");
            System.out.println("2. Crear escultura");
            System.out.println("3. Listar todas las obras");
            System.out.println("4. Buscar obra por código");
            System.out.println("5. Modificar obra");
            System.out.println("6. Eliminar obra");
            System.out.println("7. Guardar en archivo");
            System.out.println("8. Leer archivo");
            System.out.println("9. Salir");
            System.out.print("Seleccione opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
            case 1:
                crearPintura();
                break;
            case 2:
                crearEscultura();
                break;
            case 3:
                Museo.listarObras();
                break;
            case 4:
                buscarObra();
                break;
            case 5:
                modificarEscultura();
                break;
            case 6:
                eliminarObra();
                break;
            case 7:
                guardarArchivo();
                break;
            case 8:
                leerArchivo();
                break;
            case 9:
                salir = true;
                break;
            default:
                System.out.println("Opción inválida.");
        }
        }
    }

    static void crearPintura() {
        System.out.print("Código: "); int codigo = sc.nextInt(); sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Fecha de creación: "); String fecha = sc.nextLine();
        System.out.print("Dimensiones: "); String dimensiones = sc.nextLine();
        System.out.print("Técnica: "); String tecnica = sc.nextLine();

        Pintura pintura = new Pintura(codigo, titulo, fecha, dimensiones, artistaPredefinido, tecnica);
        Museo.agregarObra(pintura);
    }

    static void crearEscultura() {
        System.out.print("Código: "); int codigo = sc.nextInt(); sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Fecha de creación: "); String fecha = sc.nextLine();
        System.out.print("Dimensiones: "); String dimensiones = sc.nextLine();
        System.out.print("Material: "); String material = sc.nextLine();

        Escultura escultura = new Escultura(codigo, titulo, fecha, dimensiones, artistaPredefinido, material);
        Museo.agregarObra(escultura);
    }

    static void buscarObra() {
        System.out.print("Código de la obra: ");
        int codigo = sc.nextInt();
        ObraArte obra = Museo.buscarPorCodigo(codigo);
        if (obra != null) {
            System.out.println(obra);
        } else {
            System.out.println("No se encontró una obra con ese código.");
        }
    }

    static void modificarEscultura() {
        System.out.print("Código de la escultura: ");
        int codigo = sc.nextInt(); sc.nextLine();
        ObraArte obra = Museo.buscarPorCodigo(codigo);
        if (obra instanceof Escultura escultura) {
            System.out.print("Nuevo material: ");
            String nuevoMaterial = sc.nextLine();
            escultura.setMaterial(nuevoMaterial);
        } else {
            System.out.println("No se encontró una escultura con ese código.");
        }
    }

    static void eliminarObra() {
        System.out.print("Código de la obra: ");
        int codigo = sc.nextInt();
        ObraArte obra = Museo.buscarPorCodigo(codigo);
        if (obra != null) {
            Museo.eliminarPorCodigo(codigo);
            System.out.println("Obra eliminada.");
        } else {
            System.out.println("No se encontró una obra con ese código.");
        }
    }

    static void guardarArchivo() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("obras.dat"))) {
            out.writeObject(Museo.getObras());
            out.writeInt(Museo.getContador());
            System.out.println("Archivo guardado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void leerArchivo() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("obras.dat"))) {
            ObraArte[] obrasLeidas = (ObraArte[]) in.readObject();
            int contador = in.readInt();

            // Reiniciar el arreglo y contador
            ObraArte[] obras = Museo.getObras();
            for (int i = 0; i < obras.length; i++) {
                obras[i] = null;
            }

            // Insertar las obras leídas
            for (int i = 0; i < contador; i++) {
                Museo.agregarObra(obrasLeidas[i]);
            }

            System.out.println("Archivo leído.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
