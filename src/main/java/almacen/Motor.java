package almacen;

public class Motor extends Componente{
    public final int cantCilindros;
    public final int cilindrada;

    public Motor(float precio, int cantCilindros, int cilindrada){
        super(precio);
        this.cantCilindros=cantCilindros;
        this.cilindrada=cilindrada;
    }
}