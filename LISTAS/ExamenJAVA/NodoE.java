public class NodoE{
    private
    String nombre,paterno,materno;
    int ciest;
    NodoE sig;
    public
    NodoE()
    {
        sig=null;
    }

    public int getCiest() {
        return ciest;
    }

    public String getMaterno() {
        return materno;
    }
    public String getNombre() {
        return nombre;
    }
    public NodoE getSig() {
        return sig;
    }

    public String getPaterno() {
        return paterno;
    }
    public void setPaterno(String paterno) {
        this.paterno = paterno;
    }
    public void setCiest(int ciest) {
        this.ciest = ciest;
    }
    public void setMaterno(String materno) {
        this.materno = materno;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSig(NodoE sig) {
        this.sig = sig;
    }
    
    void mostrar()
    {
        System.out.println("\t Estudiante>> "+nombre+" "+ paterno + " "+ materno+ " "+ ciest);
    }

}