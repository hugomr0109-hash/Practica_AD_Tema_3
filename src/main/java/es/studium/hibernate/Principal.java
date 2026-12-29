package es.studium.hibernate;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("1. Crear videojuego");
            System.out.println("2. Listar videojuegos");
            System.out.println("3. Buscar videojuego por ID");
            System.out.println("4. Actualizar videojuego");
            System.out.println("5. Eliminar videojuego");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Introduce un numero valido.");
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = -1;
                    try {
                        precio = Double.parseDouble(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Precio no valido.");
                    }
                    Videojuegos nuevo = new Videojuegos(titulo, plataforma, precio);
                    VideojuegosManager.crear(nuevo);
                    break;
                case 2:
                    VideojuegosManager.leer();
                    break;
                case 3:
                    System.out.print("ID: ");
                    int idBuscar = Integer.parseInt(sc.nextLine());
                    Videojuegos encontrado = VideojuegosManager.get(idBuscar);
                    if (encontrado != null) {
                        System.out.println(encontrado.getIdVideojuego() + " - " + encontrado.getTitulo()
                                + " - " + encontrado.getPlataforma() + " - " + encontrado.getPrecio());
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;
                case 4:
                    System.out.print("ID a actualizar: ");
                    int idAct = Integer.parseInt(sc.nextLine());
                    System.out.print("Nuevo titulo: ");
                    String tituloAct = sc.nextLine();
                    System.out.print("Nueva plataforma: ");
                    String plataformaAct = sc.nextLine();
                    System.out.print("Nuevo precio: ");
                    double precioAct = -1;
                    try {
                        precioAct = Double.parseDouble(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Precio no valido.");
                    }
                    Videojuegos act = new Videojuegos(idAct, tituloAct, plataformaAct, precioAct);
                    VideojuegosManager.actualizar(act);
                    break;
                case 5:
                    System.out.print("ID a eliminar: ");
                    int idElim = Integer.parseInt(sc.nextLine());
                    VideojuegosManager.eliminar(new Videojuegos(idElim));
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }

        sc.close();
    }
}