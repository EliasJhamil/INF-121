public class NodoT {
    private
    String titulo, tipo;
    int ciEst;
    NodoT sig;
    NodoT ant;
    public
    NodoT()
    {
        sig=ant=null;
    }    

    public NodoT getAnt() {
        return ant;
    }
    public int getCiEst() {
        return ciEst;
    }
    public NodoT getSig() {
        return sig;
    }
    public String getTipo() {
        return tipo;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setAnt(NodoT ant) {
        this.ant = ant;
    }
    public void setCiEst(int ciEst) {
        this.ciEst = ciEst;
    }
    public void setSig(NodoT sig) {
        this.sig = sig;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    void mostrar()
    {
        System.out.println("\t Trabajos>> "+titulo+" "+tipo+" "+ciEst);
    }

}
