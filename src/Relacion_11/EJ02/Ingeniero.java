package Relacion_11.EJ02;

import Relacion_11.EJ01.Persona;

public class Ingeniero extends Persona {

    // Los atributos se heredan

    // Constructores que hereda de persona
    public Ingeniero() {
        super();
    }

    public Ingeniero(String nIF, int altura, int edad) {
        super(nIF, altura, edad);
    }

    // Métodos de la clase Ingeniero
    public void razonar() {
        System.out.println("El ingeniero está razonando....");
    }

    public void trabajarEnGrupo() {
        System.out.println("El ingeniero está trabajando en grupo.");
    }
}
