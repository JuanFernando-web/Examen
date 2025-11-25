import java.util.ArrayList;

public class InventarioProductos {
    private ArrayList<Producto> lista;
    public InventarioProductos(){
        lista = new ArrayList<>();
        lista.add(new Producto("Laptop", 101, 1200.50f));
        lista.add(new Producto("Mouse Inalámbrico", 105, 25.00f));
        lista.add(new Producto("Teclado Mecánico", 102, 75.99f));
        lista.add(new Producto("Monitor 27", 104, 350.00f));
        lista.add(new Producto("Camara", 103, 55.75f));
    }
    public boolean existeId(int id){
        for (Producto p:lista){
            if (p.getId()==id)
                return  true;
        }
        return false;
    }
    public String agregarProducto(Producto nuevo){
        if (existeId(nuevo.getId())){
            return "Error: ya existe un producto con ese ID (" + nuevo.getId() + ")";
        }
        lista.add(nuevo);
        return "Producto agregado correctamente: " + nuevo.getNombre();
    }
    public ArrayList<Producto>getLista(){
        return lista;
    }
    public Producto buscarPorNombre(String nombre){
        for (Producto p:lista){
            if (p.getNombre().equalsIgnoreCase(nombre)){
                return p;
            }
        }
        return null;
    }
    public void ordernarPorPrecioDescendente(){
        for (int i=0; i< lista.size()-1; i++){
            for (int j=0; j< lista.size()-1-i;j++){
                // Cambiado a > para descendente (mayor precio primero)
                if (lista.get(j).getPrecio() < lista.get(j+1).getPrecio()){
                    Producto temp=lista.get(j);
                    lista.set(j, lista.get(j+1));
                    lista.set(j+1, temp);
                }
            }
        }
    }
    public void ordernarPorId(){
        for (int i=0; i< lista.size()-1; i++){
            for (int j=0; j< lista.size()-1-i;j++){
                if (lista.get(j).getId() > lista.get(j+1).getId()){
                    Producto temp=lista.get(j);
                    lista.set(j, lista.get(j+1));
                    lista.set(j+1, temp);
                }
            }
        }
    }
    public Producto buscarBinaroPorId(int id){
        ordernarPorId();
        int inicio=0;
        int fin= lista.size()-1;
        while (inicio<=fin){
            int medio=(inicio+fin)/2;
            Producto p=lista.get(medio);
            if (p.getId() == id){
                return p;
            }
            if (id < p.getId()){
                fin = medio - 1;
            }else {
                inicio = medio + 1;
            }
        }
        return null;
    }
}