public class Carrito {
    private
    int nroCarrito;
    PilaP c;
    public
    Carrito(int a, PilaP b){
        nroCarrito=a;
        c=b;
    }
    public PilaP getC() {
        return c;
    }
    public int getNroCarrito() {
        return nroCarrito;
    }
    public void setC(PilaP c) {
        this.c = c;
    }
    public void setNroCarrito(int nroCarrito) {
        this.nroCarrito = nroCarrito;
    }
    void mostrar()
    {
        System.out.println(nroCarrito);

        c.mostrar();
    }
}
