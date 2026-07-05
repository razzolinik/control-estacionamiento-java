package RazzoliniKhiara;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;
import utilidades.EntradaSalida;

class Vehiculo implements Comparable<Vehiculo> {

    private String patente;
    private int numeroLugar;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaSalida;

    public Vehiculo(String patente, int numeroLugar, LocalDateTime fechaIngreso) {
        this.patente = patente;
        this.numeroLugar = numeroLugar;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = null;
    }

    public Vehiculo() {
        this.patente = patente;
        this.numeroLugar = numeroLugar;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = null;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) throws ValidationException {
        boolean esValido;
        do {
            if (fechaSalida.isBefore(fechaIngreso)) {
                throw new ValidationException("ERROR! La salida no puede ser menor que la entrada.");
            }
            this.fechaSalida = fechaSalida;
            esValido = true;
        } while (!esValido);

    }

    @Override
    public String toString() {
        return numeroLugar + "\t" + patente + "\t\t" + fechaIngreso + "\t" + (fechaSalida != null ? fechaSalida : " Aun en estacionamiento");
    }

    @Override
    public int compareTo(Vehiculo otroVehiculo) {
        return Integer.compare(this.numeroLugar, otroVehiculo.numeroLugar);
    }

    public void cargarDatos() {
        // Pedir y leer los datos del vehículo
        cargarPatente();
        cargarNroLugar();
        cargarFechaHoraIngreso();
    }

    public void cargarFechaHoraIngreso() {
        boolean esValido = false;
        do {
            try {
                System.out.println("Ingrese fecha y hora de ingreso (AAAA-MM-DDTHH:MM):");
                String input = EntradaSalida.leerString();
                LocalDateTime fechaIngresoTemp = LocalDateTime.parse(input);
                // Validar si la fecha de ingreso es válida
                if (fechaIngresoTemp.isAfter(LocalDateTime.now())) {
                    throw new ValidationException("ERROR! La fecha de ingreso no puede ser en el futuro.");
                }
                // Asignar la fecha de ingreso si es válida
                this.fechaIngreso = fechaIngresoTemp;
                esValido = true;
            } catch (DateTimeParseException e) {
                System.out.println("ERROR! El formato de fecha debe ser: (AAAA-MM-DDTHH:MM)");
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (!esValido);
    }

    public void cargarFechaHoraSalida() {
        boolean esValido = false;
        do {
            try {
                System.out.println("Ingrese fecha y hora de salida (AAAA-MM-DDTHH:MM):");
                String ingreso = EntradaSalida.leerString();
                LocalDateTime fechaSalidaTemp = LocalDateTime.parse(ingreso);

                if (fechaSalidaTemp.isBefore(fechaIngreso)) {
                    throw new ValidationException("ERROR! La fecha de salida no puede ser antes de la fecha de entrada");
                }

                // Asignar la fecha de salida
                this.fechaSalida = fechaSalidaTemp;
                esValido = true;
            } catch (DateTimeParseException e) {
                System.out.println("ERROR! El formato de fecha debe ser: (AAAA-MM-DDTHH:MM)");
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (!esValido);
    }

    public void cargarPatente() {
        boolean esValido=false;
        String patron = "^[A-Z]{2}\\d{3}[A-Z]{2}$";
        Pattern pattern = Pattern.compile(patron);
              do {
            System.out.print("Ingrese la patente (formato: AB123CD): ");
            patente = EntradaSalida.leerString();
            patente = patente.toUpperCase();
            try {
                if (pattern.matcher(patente).matches()) {
                    System.out.println("La patente \"" + patente + "\" es valida.");
                    esValido = true; // Salir del bucle
                } else {
                    throw new ValidationException("ERROR! La patente no cumple con el formato correcto.");
                }
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (!esValido);
    }

    public void cargarNroLugar() {
        boolean esValido = false;
        do {
            try {
                System.out.println("Ingrese numero de lugar:");
                this.numeroLugar = EntradaSalida.leerEntero();
                if (numeroLugar < 0 || numeroLugar > 50) {
                    throw new ValidationException("Error! los lugares van del 1 al 50");
                }
                esValido = true;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        } while (!esValido);
    }

    public String getPatente() {
        return patente;
    }

    public int getNumeroLugar() {
        return numeroLugar;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

}
