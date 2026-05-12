package Relacion_11.EJ01;

public class Persona {
    // Atributos
    protected String NIF = "11111111A";
    protected int altura = 175;
    protected int edad = 25;

    // Constructores de persona
    public Persona() {
        this.NIF = "11111111A";
        this.altura = 175;
        this.edad = 25;
    }

    public Persona(String nIF, int altura, int edad) {
        NIF = nIF;
        this.altura = altura;
        this.edad = edad;
    }

    // getters y setters
    public String getNIF() {
        return NIF;
    }
    
    public void setNIF(String nIF) {
        NIF = nIF;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Metodos
    public void comer() {
        System.out.println("La persona está comiendo.");
    }

    public void hablar() {
        System.out.println("La persona está hablando.");
    }


    @Override
    public String toString() {
        return "Persona [NIF=" + NIF + ", altura=" + altura + ", edad=" + edad + "]";
    }

    

}
