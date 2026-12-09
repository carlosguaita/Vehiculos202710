package Models;

public abstract class  Terrestre extends Vehiculo{

    protected int numRuedas;
    protected int numBaterias;
    protected double cilindraje;

    public Terrestre(int ID, int numPasajeros, String tipo, int numRuedas, int numBaterias, double cilindraje) {
        super(ID, numPasajeros, tipo);
        this.numRuedas = numRuedas;
        this.numBaterias = numBaterias;
        this.cilindraje = cilindraje;
    }

    public abstract double torque();

    public abstract double rendimientoCombustible();

    public int getNumRuedas() {
        return numRuedas;
    }

    public void setNumRuedas(int numRuedas) {
        this.numRuedas = numRuedas;
    }

    public int getNumBaterias() {
        return numBaterias;
    }

    public void setNumBaterias(int numBaterias) {
        this.numBaterias = numBaterias;
    }

    public double getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(double cilindraje) {
        this.cilindraje = cilindraje;
    }
}
