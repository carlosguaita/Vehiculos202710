package Models;

public class Automovil extends Terrestre{

    private String numMotor;
    private String tipoCombustible;
    private String tipoTransmision;

    public Automovil(int ID, int numPasajeros, String tipo, int numRuedas, int numBaterias, double cilindraje, String numMotor, String tipoCombustible, String tipoTransmision) {
        super(ID, numPasajeros, tipo, numRuedas, numBaterias, cilindraje);
        this.numMotor = numMotor;
        this.tipoCombustible = tipoCombustible;
        this.tipoTransmision = tipoTransmision;
    }

    public String getNumMotor() {
        return numMotor;
    }

    public void setNumMotor(String numMotor) {
        this.numMotor = numMotor;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }

    @Override
    public double torque() {
        double valTorque = 0;
        if (tipoCombustible.equals("Diesel")){
            valTorque = cilindraje * 5;
        } else if (tipoCombustible.equals("Gasolina")) {
            valTorque = cilindraje * 3;
        }else if (tipoCombustible.equals("Electrico")) {
            valTorque = numBaterias * 100;
        }
        return valTorque;
    }

    @Override
    public double rendimientoCombustible() {
        double rendCombustible = 0;
        if (tipoCombustible.equals("Diesel")){
            rendCombustible = cilindraje * 50;
        } else if (tipoCombustible.equals("Gasolina")) {
            rendCombustible = cilindraje * 70;
        }else if (tipoCombustible.equals("Electrico")) {
            rendCombustible = numBaterias * 100;
        }
        return rendCombustible;
    }

    @Override
    public String tipoMotor() {
        String tipoMotor = "";
        if (tipoCombustible.equals("Diesel")){
            tipoMotor = "Combustion";
        } else if (tipoCombustible.equals("Gasolina")) {
            tipoMotor = "Combustion";
        }else if (tipoCombustible.equals("Electrico")) {
            tipoMotor = "Electrico";
        }
        return tipoMotor;
    }

    @Override
    public double velMaxima() {
        double velMax = 0;
        if (tipoCombustible.equals("Diesel")){
            velMax = cilindraje * 5;
        } else if (tipoCombustible.equals("Gasolina")) {
            velMax = cilindraje * 10;
        }else if (tipoCombustible.equals("Electrico")) {
            velMax = cilindraje * 5;
        }
        return velMax;
    }

    @Override
    public String toString() {
        return "Automovil{" +
                "numMotor='" + numMotor + '\'' +
                ", tipoCombustible='" + tipoCombustible + '\'' +
                ", tipoTransmision='" + tipoTransmision + '\'' +
                ", numRuedas=" + numRuedas +
                ", numBaterias=" + numBaterias +
                ", cilindraje=" + cilindraje +
                ", ID=" + ID +
                ", numPasajeros=" + numPasajeros +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
