package almacen;

public class Carroceria extends Componente{
    public final String descripcion;
    public final String color;

    public Carroceria(float precio, String descripcion, String color){
        super(precio);
        this.descripcion=descripcion;
        this.color=color;
    }
}