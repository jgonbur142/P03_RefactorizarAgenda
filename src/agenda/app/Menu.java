package agenda.app;

//TODO: Crear la clase Menu completa, con la documentación 
//      (fijaros en la clase Consola, en el UML y en el código que ya tenéis y estamos refactorizando).
public class Menu{
	
	private Consola consola;
	
	public Menu(Consola consola) {
		this.consola=consola;
	}
	
	public void mostrar() {
		consola.escribirLinea("\n====== AGENDA (Consola) ======");
		consola.escribirLinea("1) Añadir contacto");
		consola.escribirLinea("2) Listar contactos");
		consola.escribirLinea("3) Buscar contacto");
		consola.escribirLinea("4) Borrar contacto por ID");
		consola.escribirLinea("5) Añadir teléfono a contacto");
		consola.escribirLinea("0) Salir");
		consola.escribirLinea("==============================");
	}
	
	public int leerOpcion() {
		return consola.leerEnteroRango("Opción: ", 0, 5);
	
	}
}
