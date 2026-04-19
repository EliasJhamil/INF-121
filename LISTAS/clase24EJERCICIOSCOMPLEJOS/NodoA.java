public class NodoA {
    private
    int Ida;
    String tipo;
    String descrip;
    String fecha,horario, lugar;
    LSimpleI a;
    NodoA ant;
    NodoA sig;

    public

    NodoA()
    {
        ant=sig=null;
    }
    public LSimpleI getA() {
        return a;
    }
    public NodoA getAnt() {
        return ant;
    }
    public String getDescrip() {
        return descrip;
    }
    public String getFecha() {
        return fecha;
    }
    public String getHorario() {
        return horario;
    }
    public int getIda() {
        return Ida;
    }
    public String getLugar() {
        return lugar;
    }
    public NodoA getSig() {
        return sig;
    }
    public String getTipo() {
        return tipo;
    }

    public void setA(LSimpleI a) {
        this.a = a;
    }
    public void setAnt(NodoA ant) {
        this.ant = ant;
    }
    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setHorario(String horario) {
        this.horario = horario;
    }
    public void setIda(int ida) {
        Ida = ida;
    }
    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    public void setSig(NodoA sig) {
        this.sig = sig;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    void mostrar()
    {
        System.out.println(Ida+" "+tipo+" "+descrip+" "+fecha+" "+horario+" "+lugar);
        getA().show();
    }

    
}
