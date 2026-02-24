package factory;

import model.Persona;

public class PersonaFactory {

    public static Persona crearPersona(String nombre) {
        return new Persona(nombre);
    }
}