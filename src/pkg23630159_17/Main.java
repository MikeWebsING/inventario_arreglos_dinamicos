/*
 * Proyecto: Sistema de Gestión de Inventario con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que implementa un sistema de gestión de inventario utilizando un arreglo estático para almacenar herramientas.
 */
package pkg23630159_17;

import java.util.*;
public class Main {

    static final int Tope = 50;
    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);
    static Herramienta[] Inventario = new Herramienta[Tope];
    static int herramientas = 0;
 
    public static void Recorrer() {
        if (herramientas == 0) {
            System.out.println("Inventario vacio");
        } else {
            System.out.println(" INVENTARIO ACTUAL ");
            System.out.println("codigo \tNombre \tExis. \tPrecio \tEspec ");
            for (int i = 0; i < herramientas; i++) {             
                System.out.print(Inventario[i].getCodigo() + "\t");
                System.out.print(Inventario[i].getNombre() + "\t");
                System.out.print(Inventario[i].getExistencia() + "\t");
                System.out.print(Inventario[i].getPrecio() + "\t");
                System.out.println(Inventario[i].getEspecificacion() + "\t");
            }
        }
    }

    public static void eliminar(String HE) {
        if (herramientas == 0) {
            System.out.println("No hay articulos que eliminar");
        } else {
            System.out.println("Ingrese el nombre del articulo");
            HE = cad.nextLine();
            int Lugar = -1;
            for (int i = 0; i < herramientas; i++) {
                if (Inventario[i].getNombre().equals(HE)) {
                    Lugar = i;
                    break;
                }
            }
            if (Lugar == -1) {
                System.out.println("No se encontro el articulo" + HE);
            } else {
                for (int i = Lugar; i < herramientas - 1; i++) {
                    Inventario[i] = Inventario[i + 1];
                }
                Inventario[herramientas - 1] = null;
                herramientas--;
                System.out.println("Articulo eliminado");
            }

        }

    }

    public static void Insertar(Herramienta x) {
        if (herramientas < Tope) {
            Inventario[herramientas] = x;
            herramientas++;
            System.out.println("inserccion completada");
        } else {
            System.out.println("Inventario Lleno.");
        }
    }

    public static void main(String[] args) {
         String HE =null;
        int op = 0;
        while (op != 4) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar");
            System.out.println("3. Recorrer");
            System.out.println("4. Terminar");
            op = num.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Insertar ");
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(num.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(cad.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(num.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(num.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(cad.nextLine());
                    Insertar(x);
                    break;
                case 2:
                    System.out.println("Eliminar");
                    eliminar(HE);
                    break;
                case 3:
                    System.out.println("Recorrer");
                    Recorrer();
                    break;
                case 4:
                    System.out.println("Terminar");
                    break;
            }
        }
    }
}
