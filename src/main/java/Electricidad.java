public class Electricidad extends Servicio{
    private int cantCircuitos;
    private boolean trabajoAlturas;

    public Electricidad (String id, String descripcion, String estado, double duracionHoras, int cantCircuitos, boolean trabajoAlturas){
        super (id, descripcion, estado, duracionHoras);
        this.cantCircuitos = cantCircuitos;
        this.trabajoAlturas = trabajoAlturas;
    }

    @Override
    public double calcularCosto(){
        double costo = 50000;

        if(trabajoAlturas){
            costo += 20000;
        }

        return costo;
    }

    public int getCantCircuitos(){
        return cantCircuitos;
    }

    public boolean getTrabajoAlturas(){
        return trabajoAlturas;
    }
}