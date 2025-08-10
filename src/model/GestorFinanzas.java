package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorFinanzas {

    private List<Transaccion> transacciones;

    /*public enum categoria{
        COMIDA, TRANSPORTE, OCIO, SALARIO, PASIVO, VIVIENDA;
    }*/
 
    public GestorFinanzas(){
        this.transacciones = new ArrayList<>();
    }


    public static void main(String args[]){

        int opcion = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione una opción:");
        System.out.println("1. Ingresar transacción"); 
        System.out.println("2. Consultar balance");
        System.out.println("3. Salir");
        opcion = scanner.nextInt();
        scanner.close();
        

        switch (opcion){
            case 1:
                

                String tipo = "Ingreso"; // Asignación temporal para el ejemplo, debería ser dinámico
                double monto = 100; // Asignación temporal para el ejemplo, debería ser dinámico
                String categoria = "COMIDA"; // Asignación temporal para el ejemplo, debería ser dinámico
                String id_usuario = "1"; // Asignación temporal para el ejemplo, debería ser dinámico

                // Lógica para ingresar transacción
                Transaccion ingreso = new Transaccion(tipo, monto, categoria, id_usuario);
                transaccionIngreso(ingreso);
                break;
            case 2:
                // Lógica para consultar balance
                System.out.println("Consultando balance...");
                break;
            default:
                System.out.println("Opción no válida"); 
        }

    }

    //Metodos para control de transacciones
    //Ingreso o egreso de dinero
    public static void transaccionIngreso(Transaccion tr1){
        if(tr1.getTipo().equals("Ingreso")){
            // Lógica para procesar ingreso
            System.out.println("Procesando ingreso: " + tr1.getMonto());
        } else if(tr1.getTipo().equals("Egreso")){ 
            System.out.println("Procesando egreso: " + tr1.getMonto());
        } else {
            System.out.println("Tipo de transacción no válido");
        }
    }


    //Consulta balance
    public static void consultaBalance(){

    }

    
}
