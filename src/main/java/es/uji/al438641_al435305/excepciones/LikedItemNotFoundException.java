package es.uji.al438641_al435305.excepciones;

public class LikedItemNotFoundException extends Exception {
    private String invalidElement;

    public LikedItemNotFoundException(String element) {
        super("No se ha encontrado el elemento " + element + " en la base de datos");
        this.invalidElement = element;
    }

    public String getInvalidElement() {
        return this.invalidElement;
    }
}
