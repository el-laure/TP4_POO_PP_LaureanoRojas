package almacen;

public abstract class Componente {
    public static Integer contador=0;
    public Integer numero;
    private float precio;

    public Componente(float precio){
        ++contador;
        this.numero=contador;
        this.precio=precio;
    }

    public float getPrecio() {
        return precio;
    }
}