package MultiListas;

public class NodoB{
    private String placa,marca;
    private LSimpleP a;
    private NodoB sig;
    NodoB(){
        sig=null;
    }
   public LSimpleP getA() {
       return a;
   }
   public String getMarca() {
       return marca;
   }
   public String getPlaca() {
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
   public void setPlaca(String placa) {
       this.placa = placa;
   }
   public void setSig(NodoB sig) {
       this.sig = sig;
   }    
}
