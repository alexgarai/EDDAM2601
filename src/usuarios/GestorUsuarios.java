package usuarios;

public class GestorUsuarios {

	public boolean registrar(String nombre, int edad) {
	    boolean valido = nombre != null && edad >= 18;

	    if (valido) {
	        System.out.println("Usuario registrado correctamente");
	    } else {
	        System.out.println("Datos incorrectos");
	    }
	    return valido;
	}
}

