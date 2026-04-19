public class NodoE{
    private
    String nombre;
    int nota;

    NodoE izq,der;
    public

    NodoE()
    {

    }

    public NodoE getDer() {
        return der;
    }
    public NodoE getIzq() {
        return izq;
    }
    public String getNombre() {
        return nombre;
    }
    public int getNota() {
        return nota;
    }
    public void setDer(NodoE der) {
        this.der = der;
    }
    public void setIzq(NodoE izq) {
        this.izq = izq;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    void mostrar()
    {
        System.out.println("NOMRBRE>> "+ nombre +" NOTA>> "+nota);
    }
}