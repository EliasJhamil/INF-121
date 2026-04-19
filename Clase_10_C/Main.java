public class Main {
    public static void main(String[] args){
        CSimpleM A = new CSimpleM();
        Mascota m1 = new Mascota("Luli","Mestizo", 9);
        Mascota m2 = new Mascota("Chico","Pastor Aleman", 10);
        Mascota m3 = new Mascota("Copito","Chiwawa", 11);
        Mascota m4 = new Mascota("Dingo","Mestizo", 12);
        Mascota m5 = new Mascota("Eliot","Gato", 13);

        A.adicionar(m1);
        A.adicionar(m2);
        A.adicionar(m3);
        A.adicionar(m4);
        A.adicionar(m5);
        //eje1
        /*A.mostrar();
        //eje2
        System.out.println(mayoredad(A));
        //ejer3
        ejer3(A, "Mestizo");*/
        //+++++++++++++++++++++++++++++++++++++++++

        ColaDM B = new ColaDM();
        Dueno d1= new Dueno("Mari Lucinda", 9870322);
        Dueno d2= new Dueno("Alex Castillo", 9870322);
        Dueno d3= new Dueno("Scarlet Rodrigez", 9870322);
        Dueno d4= new Dueno("Ana Maria", 9870322);
        Dueno d5= new Dueno("Oscar Quinto", 9870322);
        D_M dm1= new D_M(d1, m1);
        D_M dm2= new D_M(d2, m2);
        D_M dm3= new D_M(d3, m3);
        D_M dm4= new D_M(d4, m4);
        D_M dm5= new D_M(d5, m5);

        B.adicionar(dm1);
        B.adicionar(dm2);
        B.adicionar(dm3);
        B.adicionar(dm4);
        B.adicionar(dm5);
        System.out.println("DUEÑOS Y MASCOTAS");
        // ejer 4
        B.mostrar();

        //ejer 5 mostrar a los dueños de las mascota tipo x
        tipoX(B, "Gato");

        // ejer 6 
        eje6(B, "Mestizo");

    }

    public static int mayoredad(CSimpleM Q)   // se pone int porque estas retornando un entero 
    {
        int may=0;
        CSimpleM aux=new CSimpleM();
        while(!Q.esvacia())
        {
            Mascota mx = Q.eliminar();
            if(mx.getEdad()>may)
                may=mx.getEdad();
            aux.adicionar(mx);
        }
        Q.vaciar(aux);
        return may;
    }
    public static void ejer3(CSimpleM A, String X)
    {
        CSimpleM aux=new CSimpleM();
        while(!A.esvacia())
        {
            Mascota mx=A.eliminar();
            if(mx.getTipo().equals(X))
            {
                System.out.println(mx.getNombre());
                aux.adicionar(mx);
            }
            else{
                System.out.println("No existe tal");
                aux.adicionar(mx);
            }
        }
        A.vaciar(aux);
    }

    public static void tipoX(ColaDM a, String x)
    {
        ColaDM b= new ColaDM();
        while(!a.esvacia())
        {
            D_M dm=a.eliminar();
            if(dm.getM().getTipo().equals(x))
                dm.getD().mostrar();
            b.adicionar(dm);
        }
        a.vaciar(b);

    }
    public static void eje6(ColaDM e,String x)
    {
        ColaDM m = new ColaDM();
        while(!e.esvacia())
        {
            D_M dm=e.eliminar();
            if(dm.getM().getTipo().equals(x))
            {
                System.out.println(dm.getD().getNombre());
                System.out.println(dm.getM().getNombre()); 
            }
        }
    }
    
}
