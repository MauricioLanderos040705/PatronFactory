package controller;

import model.Persona;
import model.Repositorio;
import view.Vista;
import factory.PersonaFactory;

public class Controlador {

    private Vista vista;
    private Repositorio<Persona> repositorio;

    public Controlador(Vista vista, Repositorio<Persona> repositorio) {
        this.vista = vista;
        this.repositorio = repositorio;
    }

    public void iniciar() {

        int opcion;

        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1:
                    String nombre = vista.pedirNombre();

                    // Uso del Factory
                    Persona persona = PersonaFactory.crearPersona(nombre);

                    repositorio.agregar(persona);

                    vista.mostrarMensaje("Persona agregada.");
                    break;

                case 2:
                    for (Persona p : repositorio.obtenerTodos()) {
                        vista.mostrarMensaje(p.toString());
                    }
                    break;

                case 3:
                    vista.mostrarMensaje("Saliendo...");
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida.");
            }

        } while (opcion != 3);
    }
}