/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 kov = new KonversiSuhu2();
        
        System.out.println("C to F: " + kov.CelciustoFahrenheit(10));
        System.out.println("C to R: " + kov.CelciustoReamur(20));
        System.out.println("F to R: " + kov.FahrenheittoReamur(30));
    }
}

