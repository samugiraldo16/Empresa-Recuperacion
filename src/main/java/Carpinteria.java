public class Carpinteria extends Servicio{
    private boolean isTrabajoEstructural;
    private boolean herramientaPesada;

    public Carpinteria (String id, String descripcion, String estado, double duracionHoras, boolean isTrabajoEstructural, boolean herramientaPesada){
        super(id, descripcion, estado, duracionHoras);
        this.isTrabajoEstructural = isTrabajoEstructural;
        this.herramientaPesada = herramientaPesada;
    }

    @Override
    public double calcularCosto(){
        double costo = 60000;

        if (herramientaPesada){
            costo += 15000;
        }
        return costo;
    }
}