public class NodoM {
    private 
    Mascota mascota;
    NodoM sig;

    public

    NodoM()
    {
        sig=null;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public NodoM getSig() {
        return sig;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public void setSig(NodoM sig) {
        this.sig = sig;
    }

    
    
}
