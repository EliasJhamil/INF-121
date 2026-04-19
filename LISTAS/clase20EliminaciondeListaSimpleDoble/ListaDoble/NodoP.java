public class NodoP{
    private
    int nroproyecyo;
    String titulo;
    NodoP sig;

    public
    NodoP()
    {
        sig=null;
    }

    public int getNroproyecyo() {
        return nroproyecyo;
    }
    public NodoP getSig() {
        return sig;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setNroproyecyo(int nroproyecyo) {
        this.nroproyecyo = nroproyecyo;
    }
    public void setSig(NodoP sig) {
        this.sig = sig;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}