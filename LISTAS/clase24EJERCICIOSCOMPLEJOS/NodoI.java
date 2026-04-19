public class NodoI{
    private
    String asistio;
    int ci;
    NodoI sig;
    public 
    NodoI()
    {
        sig=null;
    }
    public String getAsistio() {
        return asistio;
    }public int getCi() {
        return ci;
    }
    public NodoI getSig() {
        return sig;
    }
    
    public void setAsistio(String asistio) {
        this.asistio = asistio;
    }
    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setSig(NodoI sig) {
        this.sig = sig;
    }
    void mostrar()
    {
        System.out.println(asistio+" "+ci);
    }

}