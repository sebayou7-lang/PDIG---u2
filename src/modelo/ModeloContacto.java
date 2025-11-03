package modelo;

public class ModeloContacto {

    private String nombre;
    private String telefono;
    private String email;
    private boolean favorito;
    private String categoria;

    // Constructor con parámetros
    public ModeloContacto(String nombre, String telefono, String email, boolean favorito, String categoria) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.favorito = favorito;
        setCategoria(categoria);  // Validación de la categoría
    }

    // Constructor por defecto
    public ModeloContacto() {
        this.nombre = "";
        this.telefono = "";
        this.email = "";
        this.favorito = false;
        this.categoria = "Elija una Categoria";  // Valor por defecto
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        // Validar formato de teléfono si es necesario
        if (telefono != null && telefono.matches("[0-9]{10}")) {
            this.telefono = telefono;
        } else {
            System.out.println("Número de teléfono inválido");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        // Validar formato de correo electrónico si es necesario
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Correo electrónico inválido");
        }
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        // Validar la categoría, asegurándose de que esté en las opciones válidas
        if (categoria != null && (categoria.equals("Familia") || categoria.equals("Amigos") || categoria.equals("Trabajo"))) {
            this.categoria = categoria;
        } else {
            this.categoria = "Elija una Categoria";  // Valor por defecto si no es válida
        }
    }

    // Método toString para representar el objeto como una cadena
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Teléfono: " + telefono + ", Email: " + email + ", Favorito: " + favorito + ", Categoría: " + categoria;
    }
}
