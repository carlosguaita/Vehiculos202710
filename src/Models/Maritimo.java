package Models;

public abstract class Maritimo extends Vehiculo{

    protected String matCasco;
    protected int numMotores;

    public Maritimo(int ID, int numPasajeros, String tipo) {
        super(ID, numPasajeros, tipo);
    }

    public abstract double horasNavegacion();

    public String getMatCasco() {
        return matCasco;
    }

    public void setMatCasco(String matCasco) {
        this.matCasco = matCasco;
    }

    public int getNumMotores() {
        return numMotores;
    }

    public void setNumMotores(int numMotores) {
        this.numMotores = numMotores;
    }
}
