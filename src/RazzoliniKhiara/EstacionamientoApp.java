package RazzoliniKhiara;

import java.util.ArrayList;
import java.util.Collection;
import utilidades.EntradaSalida;
import java.util.Collections;
import java.util.Iterator;

public class EstacionamientoApp {

    private ArrayList<Vehiculo> almacenamiento; // Lista para almacenar vehículos en el estacionamiento
    private ArrayList<Vehiculo> pagados; // Lista para almacenar vehículos que han salido y pagado

    // Constructor que inicializa las listas de vehículos
    public EstacionamientoApp() {

        almacenamiento = new ArrayList<>();
        pagados = new ArrayList<>();
    }

    // Método para mostrar el menú y manejar las opciones del usuario
    public void menu() {
        int op;
        do {
            System.out.println("*************************");
            System.out.println("ESTACIONAMIENTO:");
            System.out.println("1. Ingresar vehiculo");
            System.out.println("2. Salida de vehiculo");
            System.out.println("3. Imprimir listado de vehiculos que salieron");
            System.out.println("4. Imprimir listado de almacenamiento total (historial)");
            System.out.println("5. Eliminar vehiculo segun patente");
            System.out.println("0. Salir");
            op = EntradaSalida.leerEntero();
            switch (op) {
                case 1:
                    ingresarVehiculo();
                    break;
                case 2:
                    salidaVehiculo();
                    break;
                case 3:
                    imprimirPagados();
                    break;
                case 4:
                    imprimirAlmacenamiento();
                    break;
                case 5:
                    eliminarVehiculo();
                    break;
                default:
                    break;
            }
        } while (op != 0);
    }

    public void ingresarVehiculo() {
        boolean ingresoExitoso;
        do {
            ingresoExitoso = false;
            try {
                Vehiculo nuevoVehiculo = new Vehiculo();
                nuevoVehiculo.cargarDatos();
                // Verificar si el lugar ya está ocupado
                for (Vehiculo v : almacenamiento) {
                    if (v.getNumeroLugar() == nuevoVehiculo.getNumeroLugar() && v.getFechaSalida() == null) {
                        throw new ValidationException("Error! Intenta ingresar un vehiculo en un lugar ya ocupado.");
                    }
                }
                // Crear un nuevo objeto Vehiculo y agregarlo a la lista
                almacenamiento.add(nuevoVehiculo);
                System.out.println("Vehiculo ingresado correctamente.");
                ingresoExitoso = true;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (!ingresoExitoso || EntradaSalida.confirmar());
    }

// Método para registrar la salida de un vehículo del estacionamiento
    public void salidaVehiculo() {
        boolean salidaExitosa;
        do {
            salidaExitosa = false;
            try {
                // Pedir y leer los datos del vehículo
                System.out.println("Ingrese patente:");
                String patente = EntradaSalida.leerString();
                // Buscar el vehículo en la lista de almacenamiento y registrar la salida
                for (Vehiculo v : almacenamiento) {
                    if (v.getPatente().equalsIgnoreCase(patente) && v.getFechaSalida() == null) {
                        // Solicitar la fecha y hora de salida
                        v.cargarFechaHoraSalida();
                        pagados.add(v);
                        System.out.println("El vehiculo salio del estacionamiento correctamente.");
                        salidaExitosa = true;
                        break;
                    }
                }
                if (!salidaExitosa) {
                    throw new ValidationException("ERROR! Vehiculo no encontrado o ya salio del estacionamiento.");
                }

            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (salidaExitosa && EntradaSalida.confirmar());
    }

    // Método para imprimir el listado de vehículos en el estacionamiento
    public void imprimirAlmacenamiento() {
        Collections.sort(almacenamiento);
        System.out.println("........................................................................................");
        System.out.println("ALMACENAMIENTO DE VEHICULOS");
        System.out.println("LUGAR\tPATENTE\t\tENTRADA\t\t\tSALIDA");
        System.out.println("........................................................................................");

        // Imprimir cada vehículo en la lista de almacenamiento
        for (Vehiculo v : almacenamiento) {
            System.out.println(v);
        }
        System.out.println("........................................................................................");
        System.out.println("Cantidad de vehiculos: " + almacenamiento.size());
        System.out.println("........................................................................................");
    }

    public void imprimirPagados() {
        Collections.sort(pagados);
        if (!pagados.isEmpty()) {
            System.out.println("........................................................................................");
            System.out.println("VEHICULOS PAGADOS/SALIERON");
            System.out.println("LUGAR\tPATENTE\t\tENTRADA\t\t\tSALIDA");
            System.out.println("........................................................................................");

            for (Vehiculo v : pagados) {
                System.out.println(v);
            }
            System.out.println("........................................................................................");
            System.out.println("Cantidad de vehiculos: " + pagados.size());
            System.out.println("........................................................................................");
        } else {
            System.out.println("Aun no hay vehiculos que salieran del estacionamiento");
        }
    }

    public void eliminarVehiculo() {
    boolean continuarEliminando;
    do {
        boolean eliminadoExitoso = false;
        try {
            Vehiculo v1 = new Vehiculo();
            v1.cargarPatente();
            Iterator<Vehiculo> iter = pagados.iterator();
            while (iter.hasNext()) {
                Vehiculo v = iter.next();
                if (v.getPatente().equalsIgnoreCase(v1.getPatente())) {
                    System.out.println("Vehiculo a eliminar: ");
                    System.out.println("" + v.toString());
                    iter.remove();
                    eliminadoExitoso = true;
                }
            }
            if (!eliminadoExitoso) {
                throw new ValidationException("ERROR! Vehiculo " + v1.getPatente() + " no usa este estacionamiento.");
            }
        } catch (ValidationException e) {
            System.out.println(e.getMessage());
        }

    } while (EntradaSalida.confirmar());
}
}
