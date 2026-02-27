/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_examen;

/**
 *
 * @author bisonte
 */
public class EVA1_EXAMEN {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        TestCovid test = new TestCovid();
        test.setEdad(45);
        test.setEnfCro(true);
        test.setEstatura(1.75);
        test.setPeso(70);
        test.calcularPersonaRiesgo();
        // TODO code application logic here
    }
    
}
