public class Material {
    private String nombre;
    private int cantidad;
    private boolean isReciclable;

    public Material (String nombre, int cantidad, boolean isReciclable){
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.isReciclable = isReciclable;
    }

    public String getNombre(){
        return nombre;
    }

    public int getCantidad(){
        return cantidad;
    }

    public boolean getIsReciclable(){
        return isReciclable;
    }
}