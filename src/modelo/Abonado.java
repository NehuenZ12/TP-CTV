package modelo;

/**
 *
 * @author Nehuen
 */

public class Abonado {

    private String nombre;
    private int password;

    public Abonado() {
    }

    public Abonado(String nombre, int password) {
        this.nombre = nombre;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

}
