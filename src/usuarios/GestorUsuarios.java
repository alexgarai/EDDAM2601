package usuarios;

public class GestorUsuarios {

	public boolean registrar(String nombre, int edad) {
	    if (nombre == null || nombre.length() < 3) {
	        return false;
	    }
	    if (edad < 18 || edad > 120) {
	        return false;
	    }
	    return true;
	}
}

