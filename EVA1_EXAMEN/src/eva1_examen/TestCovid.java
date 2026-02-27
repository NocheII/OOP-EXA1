/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eva1_examen;

/**
 *
 * @author bisonte
 */
public class TestCovid {
    private int Edad;
    private boolean EnfCro;
    private double PesoKG;
    private double EstaturaM;
    private double IMC;
    
    public TestCovid(){
        Edad = -1;
        EnfCro = false;
        PesoKG = -1;
        EstaturaM = -1;
        IMC = -1;
    }
    
    
    public int getEdad(){
        return Edad;
    }
    
    public void setEdad(int valor){
        Edad = valor;
    }
    
    public boolean getEnfCro(){
        return EnfCro;
    }
    
    public void setEnfCro(boolean valor){
         EnfCro = valor;
    }
    
    public double getPeso(double valor){
        return PesoKG;
    }
    
    public void setPeso(double valor){
        PesoKG = valor;
    }
    
    public double getEstatura(double valor){
        return EstaturaM;
    }
    
    public void setEstatura(double valor){
        EstaturaM = valor;
    }
    
    private double calcularIMC(){
        IMC = PesoKG/(EstaturaM*EstaturaM);
        return IMC;
    }
    
    public void imprimirDatos(){
        System.out.println("------------Datos de la persona------------");
        System.out.println("Edad: " + Edad);
        System.out.println("Tiene enfermedades cronicas?: " + EnfCro);
        System.out.println("Peso: " + PesoKG);
        System.out.println("Estatura: " + EstaturaM);
    }
    
    
    public void calcularPersonaRiesgo(){
        if(Edad >= 65){
            imprimirDatos();
            System.out.println("PERSONA DE RIESGO");
        }else if(EnfCro == true){
            imprimirDatos();
            System.out.println("PERSONA DE RIESGO");
        }else if(calcularIMC() > 30){
            imprimirDatos();
            System.out.println("PERSONA DE RIESGO");
        }else{
            imprimirDatos();
            System.out.println("PERSONA SIN RIESGO");
        }
    }
}
