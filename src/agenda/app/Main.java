package agenda.app;

import agenda.dominio.Agenda;
import agenda.dominio.GestorAgenda;

// DCS: Sobra...
//import agenda.dominio.Direccion;
//import agenda.dominio.Telefono;


public class Main {

    public static void main(String[] args) {

    	Consola consola = new Consola();
        Agenda agenda = new Agenda();
        GestorAgenda gestor = new GestorAgenda(consola,agenda);
        Menu menu = new Menu(consola);
        int opcion;

        do {
            menu.mostrar();
            opcion = menu.leerOpcion();
            
            if (opcion==1) {
            	gestor.agregarContacto();
            }else if (opcion==2) {
            	gestor.listarContactos();
            }else if (opcion==3) {
            	gestor.buscarContactos();
            }else if (opcion==4) {
            	gestor.borrarContacto();
            }else if (opcion==5) {
            	gestor.agregarTelefono();
            }else if (opcion==0) {
            	consola.escribirLinea("Saliendo...");
            }

        }while(opcion!=0);
        
        consola.cerrar();
    }

}
