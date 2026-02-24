import model.Persona;
import model.Repositorio;
import model.RepositorioImpl;
import view.Vista;
import controller.Controlador;

public class Main {

    public static void main(String[] args) {

        Vista vista = new Vista();

        // Uso de programación genérica
        Repositorio<Persona> repositorio = new RepositorioImpl<>();

        Controlador controlador = new Controlador(vista, repositorio);

        controlador.iniciar();
    }
}