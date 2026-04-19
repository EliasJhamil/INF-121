public class Persona{
    private
    String nombre,paterno,materno;
    int telefono,ci;
    public
    Persona(String a, String b, String c, int d, int e)
    {
        nombre=a;
        paterno=b;
        materno=c;
        telefono=d;
        ci=e;
    }

    String getnombre()
    {
        return nombre;
    }
    String getpaterno()
    {
        return paterno;
    }
    String getmaterno()
    {
        return materno;
    }
    int getci()
    {
        return ci;
    }
    
    int gettelefono()
    {
        return telefono;
    }

    void setnombre(String a)
    {
        nombre=a;
    }
    void setpaterno(String a)
    {
        paterno=a;
    }
    void settelefono(int b)
    {
        telefono=b;
    }
    void setci(int z)
    {
        ci=z;
    }


    void print()
    {
        System.out.println(nombre+paterno+materno+telefono+ci);
    }
}