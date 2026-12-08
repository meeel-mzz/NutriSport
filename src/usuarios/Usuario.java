package usuarios;

public class Usuario {

    private int id;
    private String nombre;
    private String correo;
    private PerfilFisico perfilFisico;
    private HistorialPeso historialPeso; public Usuario(int id, String nombre, String correo,
                   PerfilFisico perfilFisico) {

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.perfilFisico = perfilFisico;
        this.historialPeso = new HistorialPeso();
    }
public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public PerfilFisico getPerfilFisico() {
        return perfilFisico;
    }
  public HistorialPeso getHistorialPeso() {
        return historialPeso;
    }

    public void agregarPeso(RegistroPeso registro) {
        historialPeso.agregarRegistro(registro);
    }

    public void mostrarInformacion() { 
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Edad: " + perfilFisico.getEdad());
        System.out.println("Estatura: " + perfilFisico.getEstatura() + " cm");
    }
}
