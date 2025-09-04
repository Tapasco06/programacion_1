package co.edu.uniquindio.biblioteca;

import co.edu.uniquindio.biblioteca.model.Biblioteca;
import co.edu.uniquindio.biblioteca.model.Cliente;
import co.edu.uniquindio.biblioteca.model.Libro;
import co.edu.uniquindio.biblioteca.model.Empleado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = inicializarDatos();

        int opcion = 0;
        do {
            mostrarMenu();
            opcion = leerEntero("Ingrese la opción del menú");
            switch (opcion) {
                case 1:
                    String resultado = crearCliente(biblioteca);
                    System.out.println("Información del cliente: "+resultado);
                    break;
                case 2:
                    Cliente cliente = obtenerCliente(biblioteca);
                    int edad = leerEntero("Ingrese la edad del cliente a validar");
                    String resultadoValidacion = validarEdadCliente(cliente, edad);
                    System.out.println("Resultado de la operación: "+resultadoValidacion);
                    break;
                case 3:
                    String resultado2 = crearLibro(biblioteca);
                    System.out.println("Información del cliente: "+resultado2);
                    break;
                case 4:
                    Libro libro = obtenerLibro(biblioteca);
                    String nombre = leerStringConsola("Ingrese el nombre del libro a validar");
                    String resultado3 = validarNombreLibro(libro, nombre);
                    System.out.println("Resultado de la operación: " + resultado3);
                    break;
                case 5:
                    String resultado4 = crearEmpleado(biblioteca);
                    System.out.println("Información del empleado: "+resultado4);
                    break;

                default:
                    break;
            }
        } while (opcion != 6);
    }

    private static String validarEdadCliente(Cliente cliente, int edad) {
        if(cliente != null){
            if(cliente.getEdad() == edad) {
                return "La edad del cliente es valida";
            }else{
                return "La edad del cliente no es valida";
            }
        }else{
            return "No se puede validar, el cliente no existe";
        }
    }

    private static Cliente obtenerCliente(Biblioteca biblioteca) {
        String idCliente = leerStringConsola("Ingrese el id del cliente a buscar");
        Cliente clienteEncontrado = null;
        for(int i=0; i<biblioteca.getListaClientes().size();i++){
            if(biblioteca.getListaClientes().get(i).getId().equals(idCliente)){
                clienteEncontrado = biblioteca.getListaClientes().get(i);
                break;
            }
        }

        return clienteEncontrado;
    }
    private static String validarNombreLibro(Libro libro, String nombre) {
        if (libro != null) {
            if (libro.getNombre().equalsIgnoreCase(nombre)) {
                return "El nombre del libro es válido";
            } else {
                return "El nombre del libro no es válido";
            }
        } else {
            return "No se puede validar, el libro no existe";
        }
    }
    private static Libro obtenerLibro(Biblioteca biblioteca) {
        String idLibro = leerStringConsola("Ingrese el id del libro");
        Libro libroEncontrado = null;
        for(int i=0; i<biblioteca.getListaLibros().size();i++){
            if(biblioteca.getListaLibros().get(i).getId().equals(idLibro)){
                libroEncontrado = biblioteca.getListaLibros().get(i);
                break;
            }
        }

        return libroEncontrado;
    }
    private static Empleado obtenerEmpleado(Biblioteca biblioteca) {
        String idEmpleado = leerStringConsola("Ingrese el id del empleado a buscar");
        Empleado empleadoEncontrado = null;
        for (int i = 0; i < biblioteca.getListaEmpleados().size(); i++) {
            if (biblioteca.getListaEmpleados().get(i).getId().equals(idEmpleado)) {
                empleadoEncontrado = biblioteca.getListaEmpleados().get(i);
                break;
            }
        }
        return empleadoEncontrado;
    }

    private static Biblioteca inicializarDatos() {
        Biblioteca biblioteca = new Biblioteca("UQ");


        Libro libro = new Libro();
        libro.setNombre("Don quijote");
        libro.setId("1");
        biblioteca.getListaLibros().add(libro);


        Empleado empleado = new Empleado();
        empleado.setNombre("Ramiro");
        empleado.setId("1");
        biblioteca.getListaEmpleados().add(empleado);


        Cliente cliente = new Cliente();
        cliente.setNombre("Juan");
        cliente.setId("1094");
        cliente.setTelefono("87676768");
        cliente.setEdad(30);
        biblioteca.getListaClientes().add(cliente);

        return biblioteca;
    }



    public static <id> String crearCliente(Biblioteca biblioteca) {

        String nombre = leerStringConsola("Ingrese el nombre del cliente");
        String id = leerStringConsola("Ingrese el Id de cliente");
        String telefono = leerStringConsola("Ingrese el telefono de cliente");
        int edad=leerEntero("ingrese la edad");

        Cliente cliente = new Cliente();

        cliente.setNombre(nombre);
        cliente.setId(id);
        cliente.setTelefono(telefono);
        cliente.setEdad(edad);
        biblioteca.getListaClientes().add(cliente);

        return cliente.toString();
    }
    public static <id> String crearLibro(Biblioteca biblioteca) {
        String nombre = leerStringConsola("Ingrese el nombre del libro");
        String id = leerStringConsola("Ingrese el Id del libro");

        Libro libro = new Libro();
        libro.setNombre(nombre);
        libro.setId(id);

        biblioteca.getListaLibros().add(libro);

        return libro.toString();
    }
    public static <id> String crearEmpleado(Biblioteca biblioteca) {
        String nombre = leerStringConsola("Ingrese el nombre del empleado");
        String id = leerStringConsola("Ingrese el Id del empleado");
        String telefono = leerStringConsola("Ingrese el telefono del empleado");

        Empleado empleado = new Empleado();
        empleado.setNombre(nombre);
        empleado.setId(id);
        empleado.setTelefono(telefono);

        biblioteca.getListaEmpleados().add(empleado);

        return empleado.toString();
    }

    private static int leerEntero(String mensaje) {
        int dato = 0;
        String captura = "";
        System.out.println(mensaje);
        Scanner teclado = new Scanner(System.in);
        captura = teclado.nextLine();
        dato = Integer.parseInt(captura);
        return dato;
    }

    public static String leerStringConsola(String mensaje)
    {
        String captura="";
        System.out.println(mensaje);
        Scanner teclado = new Scanner(System.in);
        captura = teclado.nextLine();
        return captura;
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles:");
        System.out.println("1 - Crear Cliente");
        System.out.println("2 - Validar edad del cliente");
        System.out.println("3 - Crear libro");
        System.out.println("4 - Validar nombre del libro");
        System.out.println("5 - Crear empleado");
        System.out.println("6 - Salir");
    }
}