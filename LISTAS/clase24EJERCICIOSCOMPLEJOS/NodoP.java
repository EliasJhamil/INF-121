public class NodoP {
    private
    String nom,tipo,uni;
    int ci;
    NodoP sig;
    public
    NodoP()
    {
        sig=null;
    }

    public int getCi() {
        return ci;
    }
    public String getNom() {
        return nom;
    }
    public NodoP getSig() {
        return sig;
    }
    public String getTipo() {
        return tipo;
    }
    public String getUni() {
        return uni;
    }
    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setSig(NodoP sig) {
        this.sig = sig;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }public void setUni(String uni) {
        this.uni = uni;
    }
    

    void mostrar()
    {
        System.out.println(ci+" "+nom+" "+tipo+" "+uni);
    }
    
}
