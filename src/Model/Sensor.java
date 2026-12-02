package Model;

import java.util.Arrays;
import java.util.List;

public class Sensor {

    public static final List<String> TIPOS = Arrays.asList(
            "Temperatura exterior",
            "Temperatura interior",
            "Humedad",
            "Amoníaco (NH3)",
            "Dióxido de carbono (CO2)");

    private String tipo;
    private int idSensor;
    private double coordX;
    private double coordY;
    private boolean activo;

    public Sensor(String tipo, int idSensor, double coordX, double coordY, boolean activo) {
        this.tipo = tipo;
        this.idSensor = idSensor;
        this.coordX = coordX;
        this.coordY = coordY;
        this.activo = activo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getIdSensor() {
        return idSensor;
    }

    public void setIdSensor(int idSensor) {
        this.idSensor = idSensor;
    }

    public double getCoordX() {
        return coordX;
    }

    public void setCoordX(double coordX) {
        this.coordX = coordX;
    }

    public double getCoordY() {
        return coordY;
    }

    public void setCoordY(double coordY) {
        this.coordY = coordY;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}