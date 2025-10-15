public class App {
    public static void main(String[] args) throws Exception {
        try{
            System.out.print("""
                1 - Programador junior
                2 - Programador senior
                3 - Jefe de proyecto
                Introduzca el cargo del empleado (1 - 3): """+ " ");
            int cargo = Integer.parseInt(System.console().readLine());
            System.out.print("¿Cuántos días ha estado de viaje visitando clientes? ");
            int dias = Integer.parseInt(System.console().readLine());
            System.out.print("Introduzca su estado civil (1 - Soltero, 2 - Casado): ");
            int estadoCivil = Integer.parseInt(System.console().readLine());
            
            double sueldoBase = (cargo == 1) ? 950.00 : (cargo == 2) ? 1200.00 : (cargo == 3) ? 1600.00 : 0.00;
            double sueldoBruto = sueldoBase + dias * 30.00;
            double IRPF = ((estadoCivil == 1) ? 0.25 * sueldoBruto : (estadoCivil == 2) ? 0.20 * sueldoBruto : 0.00);
            
            if (cargo>=1 && cargo<=3 && estadoCivil>=1 && estadoCivil<=2){
                System.out.printf("""
                --------------------------------
                | %s %17.2f|
                | %s %10.2f|
                |------------------------------|
                | %s %16.2f|
                | %s %8.2f|
                |------------------------------|
                | %s %17.2f|
                --------------------------------
                """, "Sueldo base", sueldoBase, "Dietas ( " + dias + " viajes)", dias * 30.00, "Sueldo bruto",
                sueldoBruto,
                "Retención IRPF (" + ((estadoCivil == 1) ? 25 : (estadoCivil == 2) ? 20 : 0) + "%)",
                IRPF,
                "Sueldo neto", sueldoBruto-IRPF);
            }
            else if (cargo<1 || cargo>3)
                System.out.println("Cargo no válido");
            else 
                System.out.println("Estado civil no válido");
            
        }catch(NumberFormatException e){
            System.out.println("Error, entrada no válida");
        }catch(Exception e){
            System.out.println("Error inesperado");
        }
    }
}
