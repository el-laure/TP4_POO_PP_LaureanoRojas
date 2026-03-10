package almacen;

public class Vehiculo {
    public int peso;
    public Carroceria fabricadoCon;
    public Motor parte;

    public Vehiculo(int peso, Carroceria carroceria, Motor motor){
        this.peso=peso;
        this.fabricadoCon=carroceria;
        this.parte=motor;
    }

    public float calcularPrecio(){
        float precioTotal=(fabricadoCon.getPrecio()+parte.getPrecio())*peso;
        return precioTotal;
    }
}