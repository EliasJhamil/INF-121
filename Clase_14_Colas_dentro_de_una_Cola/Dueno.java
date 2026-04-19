public class Dueno {
    private
    int ci;
    String nombre;
    CSimpleM m;  //hay que definir el objeto que en este caso es la m

    public
    Dueno(int a, String b, CSimpleM c)  //c va a ser la cola de mascotas del dueno
    {
        ci=a;
        nombre=b;
        m=c;  
    } 
    public int getCi() {
        return ci;
    }
    public CSimpleM getM() {
        return m;
    }
    public String getNombre() {
        return nombre;
    }


    public void setCi(int ci) {
        this.ci = ci;
    }
    public void setM(CSimpleM m) {
        this.m = m;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    void mostrar()
    {
        System.out.println("\n"+"[ "+ci+" "+nombre+"]");
        m.mostrar();  //los dueños tienen su propia funcion para imprimir
    }
}
