public class Practica{
    private
    String fecha,tema, nom;
    int nroejer;
    public
    Practica()
    {

    }
    public String getFecha() {
        return fecha;
    }
    public String getNom() {
        return nom;
    }
    public int getNroejer() {
        return nroejer;
    }
    public String getTema() {
        return tema;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setNroejer(int nroejer) {
        this.nroejer = nroejer;
    }
    public void setTema(String tema) {
        this.tema = tema;
    }
    void leer()
    {
        System.out.println("FECHA>> ");fecha=Leer.dato();
        System.out.println("NOMBRE>> ");nom=Leer.dato();
        System.out.println("TEMA>> ");tema=Leer.dato();
        System.out.println("NROEJER>> ");nroejer=Leer.datoInt();
    }
    void mostra()
    {
        System.out.println(">> "+fecha+" "+nom+" "+tema+" "+nroejer+" <<");
    }
}