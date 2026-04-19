public class NodoB2 {
    String marca;
    int placa;
    NodoP dp; //DIRECCION DEL PRIMER NODO DEL PASAJERO
    LSimpleP a;
    NodoB2 sig;

    public 
    NodoB2(){
        sig=null;
    }

   public NodoP getDp() {
       return dp;
   }
   public String getMarca() {
       return marca;
   }
   public int getPlaca() {
       return placa;
   }
   public NodoB2 getSig() {
       return sig;
   }
   public void setDp(NodoP dp) {
       this.dp = dp;
   }
   public void setMarca(String marca) {
       this.marca = marca;
   }
   public void setPlaca(int placa) {
       this.placa = placa;
   }
   public void setSig(NodoB2 sig) {
       this.sig = sig;
   }

   public LSimpleP getA() {
       return a;
   }
   public void setA(LSimpleP a) {
       this.a = a;
   }
   void mostrar()
   {
        System.out.println(placa+" "+marca);
   }


    
}
