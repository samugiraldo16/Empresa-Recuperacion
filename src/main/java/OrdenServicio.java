import java.util.ArrayList;

public class OrdenServicio {
    private String numero;

    private Servicio servicio;
    private Tecnico tecnico;
    private Vivienda vivienda;

    private ArrayList<Material> listMateriales;

    public OrdenServicio (String numero, Servicio servicio, Tecnico tecnico, Vivienda vivienda){
        this.numero = numero;
        this.servicio = servicio;
        this.tecnico = tecnico;
        this.vivienda = vivienda;

        this.listMateriales = new ArrayList<>();
    }

    public double calcularCostoTotal(){
        return servicio.calcularCosto();
    }

    public Servicio getServicio(){
        return servicio;
    }

    public Vivienda getVivienda(){
        return vivienda;
    }

    public String getNumero(){
        return numero;
    }

    public void agregarMaterial(Material material){
        listMateriales.add(material);
    }

}