package Relacion_11.EJ07;

public class Coche extends Vehiculo {

    public Coche() {
        super();
    }

    public void quemarRueda() {
        System.out.println("Quemando rueda...");
    }

    @Override
    public void andar(int km) {
        kilometrosRecorridos += km;
        kilometrosTotales += km;
        System.out.println("El coche ha andado " + km + " km.");
    };

    @Override
    public void verKilometraje() {
        System.out.println("Kilometros recorridos: " + getKilometrosRecorridos());
    }

}
