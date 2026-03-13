/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplicationpractica;

/**
 *
 * @author PERSONAL
 */
public class JavaApplicationpractica {
    // Método que calcula el salario y retorna el total
    public static double calcularSalario(double horasTrabajadas, double pagoPorHora) {
        double total = horasTrabajadas * pagoPorHora; // cantidad * precio
        return total; // retornar total
    } // fin de método
    public static void main(String[] args) {
        double horas = 40;  // cantidad
        double pago = 3.50;
        double total = calcularSalario(horas, pago); // llamar al método
        System.out.println("El salario semanal es: " + total);
    }
    
}
