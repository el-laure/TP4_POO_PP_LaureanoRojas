package almacen;

import java.util.ArrayList;
import dispositivos.Impresora;

public class Inventario {
    public String marca;
    public ArrayList<Vehiculo> item;

    public Inventario(String marca){
        this.marca=marca;
        this.item = new ArrayList<>();
    }

    public void agregar(Vehiculo v){
        item.add(v);
    }

    public void listar(){
        Impresora i = new Impresora();
        for(Vehiculo v : item){
            i.imprimir(v);
        }
    }
}