public class NodoE {
    private
    String nom, pater, mater;
    int nota;
    NodoE sig;
    public 
    NodoE()
    {
        sig=null;
    }


    public String getMater() {
        return mater;
    }
    public String getNom() {
        return nom;
    }
    public int getNota() {
        return nota;
    }
    public String getPater() {
        return pater;
    }
    public NodoE getSig() {
        return sig;
    }
    public void setMater(String mater) {
        this.mater = mater;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    public void setPater(String pater) {
        this.pater = pater;
    }
    public void setSig(NodoE sig) {
        this.sig = sig;
    }
    
     void mostrar()
     {
        System.out.println(nom+" "+pater+" "+mater+" "+ nota);
     }
    
}
