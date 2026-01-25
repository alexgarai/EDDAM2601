package usuarios;

public class GestorUsuarios {

	public boolean registrar(String nombre, int edad) {
	    if (nombre == null || nombre.length() < 3) {
	        System.out.println("Nombre no válido");
	        return false;
	    }
	    if (edad < 18 || edad > 120) {
	        System.out.println("Edad no válida");
	        return false;
	    }
	    System.out.println("Usuario registrado correctamente");
	    return true;
	}
}

