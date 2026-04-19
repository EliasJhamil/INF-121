public class NodoB {
    private
    String marca;
    int placa;
    LSimpleP a;
    NodoB sig;
    public
    NodoB()
    {
        sig=null;
    }
    public LSimpleP getA() {
        return a;
    }
    public String getMarca() {
        return marca;
    }
    public int getPlaca() {
        return placa;
    }
    public NodoB getSig() {
        return sig;
    }
    public void setA(LSimpleP a) {
        this.a = a;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setPlaca(int placa) {
        this.placa = placa;
    }
    public void setSig(NodoB sig) {
        this.sig = sig;
    }
    
    void mostrar()
    {
        System.out.println(placa+" "+marca);
    }
}
