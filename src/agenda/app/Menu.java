package agenda.app;

//TODO: Crear la clase Menu completa, con la documentación 
//      (fijaros en la clase Consola, en el UML y en el código que ya tenéis y estamos refactorizando).
public class Menu{
	
	private Consola consola;
	
	public Menu(Consola consola) {
		this.consola=consola;
	}
	
	public void mostrar() {
		System.out.println("\n====== AGENDA (Consola) ======");
        System.out.println("1) Añadir contacto");
        System.out.println("2) Listar contactos");
        System.out.println("3) Buscar contacto");
        System.out.println("4) Borrar contacto por ID");
        System.out.println("5) Añadir teléfono a contacto");
        System.out.println("0) Salir");
        System.out.println("==============================");
	}
	
	public int leerOpcion() {
		return consola.leerEnteroRango("Opción: ", 0, 5);
	
	}
}
