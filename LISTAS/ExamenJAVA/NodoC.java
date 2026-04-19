public class NodoC {
    private
    String nombre, paralelo;
    int idcurso;
    LSimpleE q;
    NodoC sig;

    public
    NodoC()
    {
        sig=null;
    }

    public int getIdcurso() {
        return idcurso;
    }
    public String getNombre() {
        return nombre;
    }
    public String getParalelo() {
        return paralelo;
    }
    public LSimpleE getQ() {
        return q;
    }
    public NodoC getSig() {
        return sig;
    }

    public void setIdcurso(int idcurso) {
        this.idcurso = idcurso;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setParalelo(String paralelo) {
        this.paralelo = paralelo;
    }
    public void setA(LSimpleE q) {
        this.q = q;
    }
    public void setSig(NodoC sig) {
        this.sig = sig;
    }
    
    void mostrar()
    {
        System.out.println("Curso>> "+nombre+" "+ paralelo+" "+idcurso);
        q.mostrar();
    }
    
}
