package Models;

public class Buque extends Maritimo{

    double capacidadCarga;
    String nombreNaviera;
    String tipoMotor;

    public Buque(int ID, int numPasajeros, String tipo, double capacidadCarga, String nombreNaviera, String tipoMotor) {
        super(ID, numPasajeros, tipo);
        this.capacidadCarga = capacidadCarga;
        this.nombreNaviera = nombreNaviera;
        this.tipoMotor = tipoMotor;
    }

    @Override
    public double horasNavegacion() {
        double horNav=0;
        if (matCasco.equals("Madera")){
            horNav = 10;
        } else if (matCasco.equals("Hierro")) {
            horNav = 30;
        }
        return horNav;
    }

    @Override
    public String tipoMotor() {
        return tipoMotor;
    }

    @Override
    public double velMaxima() {
        double velMax = 0;
        if (tipoMotor.equals("Diesel")){
            velMax = 5;
        } else if (tipoMotor.equals("Gasolina")) {
            velMax =  10;
        }
        return velMax;
    }

    @Override
    public String toString() {
        return "Buque{" +
                "capacidadCarga=" + capacidadCarga +
                ", nombreNaviera='" + nombreNaviera + '\'' +
                ", tipoMotor='" + tipoMotor + '\'' +
                ", matCasco='" + matCasco + '\'' +
                ", numMotores=" + numMotores +
                ", ID=" + ID +
                ", numPasajeros=" + numPasajeros +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
