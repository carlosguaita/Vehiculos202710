package Models;

public abstract class Vehiculo {

    protected int ID;
    protected int numPasajeros;
    protected String tipo;

    public Vehiculo(int ID, int numPasajeros, String tipo) {
        this.ID = ID;
        this.numPasajeros = numPasajeros;
        this.tipo = tipo;
    }

    public abstract String tipoMotor();

    public abstract double velMaxima();

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getNumPasajeros() {
        return numPasajeros;
    }

    public void setNumPasajeros(int numPasajeros) {
        this.numPasajeros = numPasajeros;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
