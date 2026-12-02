package Model;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class SensorModel {
	private String fileName = "sensoresGranja";
    private final HashMap<Integer, Sensor> sensoresGranja = new HashMap<>();
    private int siguienteId = 1;

    public void addSensor(Sensor sensor) {
        sensoresGranja.put(sensor.getIdSensor(), sensor);
        siguienteId = Math.max(siguienteId, sensor.getIdSensor() + 1);
    }

    public Sensor getSensor(int idSensor) {
        return sensoresGranja.get(idSensor);
    }

    public int reservarId() {
        return siguienteId++;
    }

    public void desactivarSensor(int idSensor) {
        Sensor s = sensoresGranja.get(idSensor);
        if (s != null) {
            s.setActivo(false);
        }
    }

    public List<Sensor> getSensoresActivos() {
        List<Sensor> activos = new ArrayList<>();
        for (Sensor s : sensoresGranja.values()) {
            if (s.isActivo()) {
                activos.add(s);
            }
        }
        activos.sort(Comparator.comparingInt(Sensor::getIdSensor));
        return activos;
    }

    public void recoverBD() {
        try (FileReader fr = new FileReader(fileName);
             Scanner scanner = new Scanner(fr)) {
            while (scanner.hasNextLine()) {
                String data = scanner.nextLine().trim();
                if (!data.isEmpty()) {
                    String[] pieces = data.split("\t");
                    if (pieces.length >= 5) {
                        int idSensor = Integer.parseInt(pieces[0]);
                        String tipo = pieces[1];
                        double coordX = Double.parseDouble(pieces[2]);
                        double coordY = Double.parseDouble(pieces[3]);
                        boolean activo = Boolean.parseBoolean(pieces[4]);
                        addSensor(new Sensor(tipo, idSensor, coordX, coordY, activo));
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichero " + fileName + " no encontrado. Se creará al guardar.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void dump() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Sensor s : sensoresGranja.values()) {
                if (s.isActivo()) {
                    pw.println(s.getIdSensor() + "\t" + s.getTipo() + "\t"
                            + s.getCoordX() + "\t" + s.getCoordY() + "\t" + s.isActivo());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /*
    public void cargarContador(String fileName) {
        int guardado = 1;
        try (Scanner sc = new Scanner(new FileReader(fileName))) {
            if (sc.hasNextInt()) {
                guardado = sc.nextInt();
            }
        } catch (FileNotFoundException e) {
            // Fichero no existe en la primera ejecución
        }
        siguienteId = Math.max(siguienteId, guardado);
    }
    

    public void guardarContador(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println(siguienteId);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    */
}