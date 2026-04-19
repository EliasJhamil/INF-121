public class NodoP {
    private
    int dni1, dni2, puntualcion;
    String titulo;
    NodoP ant, sig;
    public
    NodoP(){
        ant = sig = null;
    }

    public int getDni1() {
        return dni1;
    }

    public void setDni1(int dni1) {
        this.dni1 = dni1;
    }

    public int getDni2() {
        return dni2;
    }

    public void setDni2(int dni2) {
        this.dni2 = dni2;
    }

    public int getpuntualcion() {
        return puntualcion;
    }

    public void setpuntualcion(int puntualcion) {
        this.puntualcion = puntualcion;
    }

    public String gettitulo() {
        return titulo;
    }

    public void settitulo(String titulo) {
        this.titulo = titulo;
    }

    public NodoP getAnt() {
        return ant;
    }

    public void setAnt(NodoP ant) {
        this.ant = ant;
    }

    public NodoP getSig() {
        return sig;
    }

    public void setSig(NodoP sig) {
        this.sig = sig;
    }
}