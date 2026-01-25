package usuarios;

public class GestorUsuarios {

    public boolean registrar(String nombre, int edad) {
        if (nombre != null && edad >= 18) {
            return true;
        }
        return false;
    }
}

