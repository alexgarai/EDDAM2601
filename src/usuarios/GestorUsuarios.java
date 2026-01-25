package usuarios;

public class GestorUsuarios {

    private static final int EDAD_MAXIMA = 100;

    public boolean registrar(String nombre, int edad) {
        if (nombre == null || nombre.length() < 3) {
            System.out.println("Nombre no válido");
            return false;
        }
        if (edad < 18 || edad > EDAD_MAXIMA) {
            System.out.println("Edad no válida");
            return false;
        }
        System.out.println("Usuario registrado correctamente");
        return true;
    }
}


