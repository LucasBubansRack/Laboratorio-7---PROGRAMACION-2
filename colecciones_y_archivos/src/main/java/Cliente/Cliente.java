package Cliente;

public class Cliente implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String apellido;
    private String mail;
    private String telefono;
    private String direccion;

    public Cliente() {
    }

    public Cliente(String nombre, String apellido, String mail, String telefono, String direccion) {
        setNombre(nombre);
        setApellido(apellido);
        setMail(mail);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (nombre.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El nombre no puede contener números.");
        }
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
        if (apellido.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El apellido no puede contener números.");
        }
        this.apellido = apellido;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
