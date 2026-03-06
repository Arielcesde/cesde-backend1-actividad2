package com.example;

public class Main {

    public static void main(String[] args) {

        // ── Ejercicio 1: Libro ──────────────────────────────────────
        System.out.println("=== Ejercicio 1: Libro ===");
        Libro l1 = new Libro();
        l1.mostrarDetalles(); // Valores por defecto

        Libro l2 = new Libro("Ahora te toca ser feliz", "Curro Cañate");
        l2.mostrarDetalles();

        Libro l3 = new Libro("De Mi Para Mi", "Chriss Braund", 500);
        l3.mostrarDetalles();

        // ── Ejercicio 2: CuentaBancaria ─────────────────────────────
        System.out.println("\n=== Ejercicio 2: CuentaBancaria ===");
        CuentaBancaria cuenta = new CuentaBancaria("Juan", 1500);
        cuenta.depositar(300);
        System.out.println(cuenta.getSaldo()); 
        cuenta.retirar(1900);                  // Debería mostrar error de fondos insuficientes

        // ── Ejercicio 3: Estudiante ─────────────────────────────────
        System.out.println("\n=== Ejercicio 3: Estudiante ===");
        Estudiante e = new Estudiante("Camila", 24, 2.6);
        e.mostrarInfo(); // Debería indicar REPROBADO
    }
}
