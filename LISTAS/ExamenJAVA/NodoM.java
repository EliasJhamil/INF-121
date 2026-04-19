public class NodoM {
    private
    String nombre, profesor;
    
    NodoM sig;
    NodoM ant;

    LDobleT r;
    public
    NodoM()
    {
        sig=ant=null;
    }
    
    public NodoM getAnt() {
        return ant;
    }
    public String getNombre() {
        return nombre;
    }
    public String getProfesor() {
        return profesor;
    }
    public NodoM getSig() {
        return sig;
    }
    public void setAnt(NodoM ant) {
        this.ant = ant;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
    public void setSig(NodoM sig) {
        this.sig = sig;
    }

    public LDobleT getR() {
        return r;
    }
    public void setR(LDobleT r) {
        this.r = r;
    }

    void mostrar()
    {
        System.out.println("Materia>> "+ nombre+ " "+ profesor);
        r.mostrar();
    }

}
