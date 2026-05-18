import java.util.ArrayList;

public class Empresa {

    private String nit;
    private String nombre;

    private ArrayList<Servicio> listServicios;
    private ArrayList<OrdenServicio> listOrdenesServicio;
    private ArrayList<Vivienda> listViviendas;
    private ArrayList<Tecnico> listTecnicos;
    private ArrayList<Material> listMateriales;

    public Empresa (String nit, String nombre){
        this.nit = nit;
        this.nombre = nombre;

        this.listServicios = new ArrayList<>();
        this.listOrdenesServicio = new ArrayList<>();
        this.listViviendas = new ArrayList<>();
        this.listTecnicos = new ArrayList<>();
        this.listMateriales = new ArrayList<>();
    }

    //Punto 1
    public double calcularCostoServicio(Servicio servicio){
        return servicio.calcularCosto();
    }

    //Punto 2
    public boolean registrarTecnico(Tecnico tecnico){
        for (Tecnico t : listTecnicos){
            if (t.identificacion().equals(tecnico.identificacion())){


                return false;
            }
        }

        listTecnicos.add(tecnico);
        return true;
    }

    //Punto 3
    public ArrayList<Servicio> obtenerServiciosPorVivienda(String direccion){
        ArrayList<Servicio> servicios = new ArrayList<>();

        for (OrdenServicio orden : listOrdenesServicio){
            if (orden.getVivienda().direccion().equalsIgnoreCase(direccion)){
                servicios.add(orden.getServicio());
            }
        }
        return servicios;
    }

    //Punto 4
    public boolean actualizarEstadoServicio(String id, String nuevoEstado){
        for (Servicio servicio : listServicios){
            if (servicio.getId().equals(id)){
                servicio.setEstado(nuevoEstado);
                return true;
            }
        }

        return false;
    }

    //Punto 5
    public double calcularCostoTotalVivienda(String direccion){
        double total = 0;

        for (OrdenServicio orden : listOrdenesServicio){
            if (orden.getVivienda().direccion().equalsIgnoreCase(direccion)){
                total += orden.calcularCostoTotal();
            }
        }
        return total;
    }

    public void agregarOrdenServicio(OrdenServicio orden){
        listOrdenesServicio.add(orden);
    }

    public void agregarServicio(Servicio servicio){
        listServicios.add(servicio);
    }

}