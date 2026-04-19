package MultiListas;

public class NodoB2{
    private String placa,marca;
    private NodoP a;//direccion del primer nodo pasajero
    private NodoB2 sig;
    NodoB2(){
        sig=null;
    }
    public NodoP getA() {
        return a;
    }
   public String getMarca() {
       return marca;
   }
   public String getPlaca() {
       return placa;
   }
   public NodoB2 getSig() {
       return sig;
   }
   public void setA(NodoP a) {
       this.a = a;
   }
   public void setMarca(String marca) {
       this.marca = marca;
   }
   public void setPlaca(String placa) {
       this.placa = placa;
   }
   public void setSig(NodoB2 sig) {
       this.sig = sig;
   }    
}
