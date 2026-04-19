public class Pronostico{
    private
    String fecha;
    int tempmax,tempmin,prec;
    //precipitacion 0 = no lluvia
    public
    Pronostico()
    {
        
    }

    
    public String getFecha() {
        return fecha;
    }
    public int getPrec() {
        return prec;
    }
    public int getTempmax() {
        return tempmax;
    }
    public int getTempmin() {
        return tempmin;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setPrec(int prec) {
        this.prec = prec;
    }
    public void setTempmax(int tempmax) {
        this.tempmax = tempmax;
    }
    public void setTempmin(int tempmin) {
        this.tempmin = tempmin;
    }

    void leer()
    {
        System.out.println("FECHA>> ");fecha=Leer.dato();
        System.out.println("TEMPMAX>> ");tempmax=Leer.datoInt();
        System.out.println("TEMPMIN>> ");tempmin=Leer.datoInt();
        System.out.println("PREC>> ");prec=Leer.datoInt();
    }
    void mostrar()
    {
        System.out.println(">> \t"+fecha+" "+tempmax+" "+tempmin+" "+prec);
    }

    
   
    

}