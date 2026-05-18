public class Fontaneria extends Servicio{
    private boolean corteAgua;
    private TipoMaterial tipoMaterial;

    public Fontaneria (String id, String descripcion, String estado, double duracionHoras, boolean corteAgua, TipoMaterial tipoMaterial){
        super (id, descripcion, estado, duracionHoras);
        this.corteAgua = corteAgua;
        this.tipoMaterial = tipoMaterial;
    }

    @Override
    public double calcularCosto(){
        double costo = 40000;

        if (corteAgua){
            costo += 10000;
        }
        return costo;
    }

    public boolean getCorteAgua(){
        return corteAgua;
    }
}