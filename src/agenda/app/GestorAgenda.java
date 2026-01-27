package agenda.app;
//TODO: Crea todos los atributos y métodos de la clase en base al UML, la documentación y el código que ya tenéis.

import java.util.List;

import agenda.app.Consola;
import agenda.dominio.Agenda;
import agenda.dominio.Contacto;
import agenda.dominio.TipoTelefono;
import agenda.dominio.TipoVia;

/**
 * Clase de la capa de aplicación que gestiona las acciones de la Agenda desde consola.
 */
public class GestorAgenda {
	
	private Consola consola;
	private Agenda agenda;
	
	
    /**
     * Crea un gestor de agenda que utilizará una consola para interactuar con el usuario
     * y una agenda para realizar las operaciones del dominio.
     *
     * @param consola Consola utilizada para leer y escribir información.
     * @param agenda  Agenda sobre la que se realizan las operaciones.
     */
	public GestorAgenda(Consola consola, Agenda agenda) {
		this.consola=consola;
		this.agenda=agenda;
	}

  
    /**
     * Solicita al usuario los datos de un nuevo contacto, lo crea en la agenda y
     * permite definir su dirección y sus teléfonos.
     */
	public void agregarContacto() {
		String nombre = consola.leerTextoNoVacio("Nombre: ");
		String apellidos = consola.leerTextoNoVacio("Apellidos: ");
		String email = consola.leerTexto("Email (opcional)");
		
		Contacto contacto = agenda.crearContacto(nombre, apellidos, email);
		
		crearDireccion(contacto);
		crearTelefono(contacto);
		
		consola.escribirLinea("Contacto añadido con ID "+contacto.getId());
         	

	}
  
    /**
     * Pide al usuario los datos de una dirección y la asigna al contacto indicado.
     *
     * @param contacto Contacto al que se le asignará la dirección.
     */
	public void crearDireccion(Contacto contacto) {
		 // Direccion (la crea el contacto)
        consola.escribirLinea("\n--- Dirección ---");
        TipoVia tipovia = elegirTipoVia();
        int numero = consola.leerEntero("Numero: ");
        String bloque = consola.leerTexto("Bloque (opcional): ");
        String escalera = consola.leerTexto("Escalera (opcional): ");
        String portal = consola.leerTexto("Portal (opcional): ");
        String letra = consola.leerTexto("Letra (opcional): ");
        
        contacto.definirDireccion(tipovia, numero, bloque, escalera, portal, letra);
	}
  
    /**
     * Pregunta cuántos teléfonos se desean añadir y solicita sus datos uno a uno,
     * agregándolos al contacto indicado.
     *
     * @param contacto Contacto al que se le añadirán los teléfonos.
     */
	public void crearTelefono(Contacto contacto) {
		 int cuantos = consola.leerEntero("¿Cuántos teléfonos quieres añadir ahora? (0..n): ");
	        
		 for (int i=0;i<cuantos;i++) {
			 consola.escribirLinea("\n--- Teléfono ---");
			 String num = consola.leerTextoNoVacio("Número: ");
			 TipoTelefono tipo = elegirTipoTelefono();
			 contacto.agregarTelefono(num,tipo);
		 }
	}
  
    /**
     * Muestra por consola todos los contactos de la agenda.
     * Si la agenda está vacía, muestra un mensaje informativo.
     */
	public void listarContactos() {
		List<Contacto> contactos = agenda.listarContactos();
		
	    if (contactos.isEmpty()) {
	        consola.escribirLinea("La agenda está vacía.");
	    }else {
		    for (Contacto c : contactos) {
		            consola.escribirLinea(c.toString());
		            consola.escribirLinea("---------------------------------");
		        }
	    }
	}
  
    /**
     * Solicita un texto de búsqueda y muestra los contactos cuyo nombre o apellidos
     * coincidan con el texto indicado.
     */
	public void buscarContactos() {
		String texto = consola.leerTextoNoVacio("Buscar por nombre/apellidos: ");
        List<Contacto> resultados = agenda.buscarPorNombre(texto);

        if (resultados.isEmpty()) {
            consola.escribirLinea("No se encontraron contactos.");
        } else {
            for (Contacto c : resultados) {
            	consola.escribirLinea(c.toString());
            	consola.escribirLinea("---------------------------------");
            }
        }
	}
  
    /**
     * Solicita el ID de un contacto y, si existe, lo elimina de la agenda.
     * Muestra por consola si la operación ha tenido éxito o no.
     */
	public void borrarContacto() {
		int id = consola.leerEntero("ID del contacto a borrar: ");
        boolean borrado = agenda.eliminarContactoPorId(id);
        if (borrado) {
        	consola.escribirLinea("Contacto borrado.");
        } else {
        	consola.escribirLinea("No existe un contacto con ese ID.");
        }
	}
  
    /**
     * Solicita el ID de un contacto y añade un nuevo teléfono si el contacto existe.
     * Si no existe, muestra un mensaje informativo.
     */
	public void agregarTelefono() {
		int id = consola.leerEntero("ID del contacto al que añadir teléfono: ");
        Contacto c = agenda.obtenerPorId(id);

        if (c == null) {
        	consola.escribirLinea("No existe un contacto con ese ID.");
        } else {
        	// DCS: Antes...
            //Telefono t = crearTelefono(sc);
            //c.agregarTelefono(t);
        	
            String numTel = consola.leerTextoNoVacio("Número de teléfono: ");
            TipoTelefono tipoTel = elegirTipoTelefono();
            c.agregarTelefono(numTel, tipoTel);                	
        	
            consola.escribirLinea("Teléfono añadido.");
        }
	}
  
    /**
     * Muestra por consola las opciones disponibles de {@link TipoVia} y devuelve el tipo elegido.
     *
     * @return Tipo de vía seleccionado por el usuario.
     */
	public TipoVia elegirTipoVia() {
		TipoVia[] tipo = TipoVia.values();
		int opcion;
		
		for (int i=0;i<tipo.length;i++) {
			consola.escribirLinea((i+1)+") "+tipo[i]);
		}
		
		opcion = consola.leerEnteroRango("Elige tipo: ", 1, tipo.length);
		return tipo[opcion-1];
	}

  
    /**
     * Muestra por consola las opciones disponibles de {@link TipoTelefono} y devuelve el tipo elegido.
     *
     * @return Tipo de teléfono seleccionado por el usuario.
     */
	public TipoTelefono elegirTipoTelefono() {
		TipoTelefono[] tipo = TipoTelefono.values();
		int opcion;
		
		for (int i=0;i<tipo.length;i++) {
			consola.escribirLinea((i+1)+") "+tipo[i]);
		}
		
		opcion = consola.leerEnteroRango("Elige tipo: ", 1, tipo.length);
		return tipo[opcion-1];
		
	}
}
