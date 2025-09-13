
package proyecto.modulo_mantenimiento_clientes;

public class clientes {
    
    // Atributos del cliente
    private String dni;
    private String nombres;
    private String apellidos;
    private String direccion;
    private String distrito;
    private String correo;
    private String celular;

    // Constructor de la clase Cliente
    public clientes(String dni, String nombres, String apellidos, String direccion,
                   String distrito, String correo, String celular) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.distrito = distrito;
        this.correo = correo;
        this.celular = celular;
    }


    // Métodos getter y setter que permiten acceder y modificar los atributos
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    // Método para mostrar los datos del cliente
    public void mostrar() {
        System.out.println("DNI: " + dni);
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Direccion: " + direccion);
        System.out.println("Distrito: " + distrito);
        System.out.println("Correo: " + correo);
        System.out.println("Celular: " + celular);
        System.out.println("---------------------------");
    }
    
}
