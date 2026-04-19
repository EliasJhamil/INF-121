public class Estudiante {
    private
    int ci;
    String nom, pat, mat;
    Estudiante(int a, String b, String c, String d){
        ci=a;
        nom=b;
        pat=c;
        mat=d;
    }

    public int getCi() {
        return ci;
    }

    public void setCi(int ci) {
        this.ci = ci;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPat() {
        return pat;
    }

    public void setPat(String pat) {
        this.pat = pat;
    }

    public String getMat() {
        return mat;
    }

    public void setMat(String mat) {
        this.mat = mat;
    }
    void mostrar(){
        System.out.println("["+ci+" "+nom+" "+pat+" "+mat+"]");
    }
}