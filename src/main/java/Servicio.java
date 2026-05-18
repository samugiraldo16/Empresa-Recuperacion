public abstract class Servicio {
    protected String id;
    protected String descripcion;
    protected String estado;
    protected double duracionHoras;

    public Servicio (String id, String descripcion, String estado, double duracionHoras){
        this.id = id;
        this.descripcion = descripcion;
        this.estado =estado;
        this.duracionHoras = duracionHoras;
    }

    public abstract double calcularCosto();

    public String getId(){
        return id;
    }

    public String getEstado(){
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    public String getDescripcion(){
        return descripcion;
    }
}