package Model;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class UsuarioModel {

    private static UsuarioModel INSTANCES = null;

    private final HashMap<String, Usuario> usuariosGranja = new HashMap<>();
    private Usuario usuarioActual = null;

    

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
    }

    public void addUsuario(Usuario usuario) {
        usuariosGranja.put(usuario.getLoginName(), usuario);
    }

    public Usuario getUsuario(String login) {
        return usuariosGranja.get(login);
    }

    public boolean existeUsuario(String login) {
        return usuariosGranja.containsKey(login);
    }

    public boolean existeGestor() {
        for (Usuario u : usuariosGranja.values()) {
            if (u.getType() == Usuario.GESTOR) {
                return true;
            }
        }
        return false;
    }

    public void removeUsuario(String login) {
        usuariosGranja.remove(login);
    }

    public void fillDB(String fileName) {
        try (FileReader fr = new FileReader(fileName);
             Scanner scanner = new Scanner(fr)) {
            while (scanner.hasNextLine()) {
                String data = scanner.nextLine().trim();
                if (!data.isEmpty()) {
                    String[] pieces = data.split("\\t");
                    if (pieces.length >= 3) {
                        addUsuario(new Usuario(pieces[0], pieces[1], pieces[2].charAt(0)));
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichero " + fileName + " no encontrado. Se creará al guardar.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveDB(String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Usuario u : usuariosGranja.values()) {
                pw.println(u.getLoginName() + "\t" + u.getPassword() + "\t" + u.getType());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}