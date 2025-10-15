public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("""
                    1 - Programador junior
                    2 - Prog. senior
                    3 - Jefe de proyecto
                    """);
            int cargo = Integer.parseInt(System.console().readLine("Introduzca el cargo del empleado (1 - 3): "));
            double sueldoBase;
            switch (cargo) {
                case 1 -> {
                    sueldoBase = 950.0;
                }
                case 2 -> {
                    sueldoBase = 1200.0;
                }
                case 3 -> {
                    sueldoBase = 1600.0;
                }
                default -> {
                    System.out.println("Valor incorrecto, elije del 1 al 3");
                    return;
                }
            }
            int diasViaje = Integer
                    .parseInt(System.console().readLine("¿Cuántos días ha estado de viaje visitando clientes? "));
            int estadoCivil = Integer
                    .parseInt(System.console().readLine("Introduzca su estado civil (1 - Soltero, 2 - Casado): "));
            double irpf;
            switch (estadoCivil) {
                case 1 -> {
                    irpf = 0.25;
                }
                case 2 -> {
                    irpf = 0.2;
                }
                default -> {
                    System.out.println("Valor incorrecto, elije 1 o 2");
                    return;
                }
            }
            double sueldobruto = sueldoBase + diasViaje * 30.0;
            System.out.printf("""
                    ----------------------------------
                    | %-30s |
                    | %-30s |
                    |--------------------------------|
                    | %-30s |
                    | %-30s |
                    |--------------------------------|
                    | %-30s |
                    ----------------------------------
                    """,
                    String.format("Sueldo base %.2f", sueldoBase),
                    String.format("Dietas (%d viajes) %.2f", diasViaje, diasViaje * 30.0),
                    String.format("Sueldo bruto %.2f", sueldobruto),
                    String.format("Retención IRPF (%.0f%%) %.2f", irpf * 100, irpf * sueldobruto),
                    String.format("Sueldo neto %.2f", sueldobruto - (irpf * sueldobruto)));
        } catch (NumberFormatException e) {
            System.out.println("El valor introducido es inválido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        } finally {

        }
    }
}