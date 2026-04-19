public class main {

    public static void main(String[] args)
    {
        LDobleM A=new LDobleM();

        A.adiprincipio("tato", "tortuga", 3);
        A.adiprincipio("tito", "loro", 2);
        A.adiprincipio("Matias", "Toro", 5);
        A.adiprincipio("Pelusa", "Gato", 1);
        A.adiprincipio("Obam", "Perro", 2);
        A.adiprincipio("Mbappe", "Tortuga", 2);

        // A.mostrar();


        LDobleD B=new LDobleD();

        B.adifinal(new Dueno("Ana", 2));
        B.adifinal(new Dueno("Uzaki", 1));
        B.adifinal(new Dueno("Samuel", 1));
        B.adifinal(new Dueno("Daniela", 2));

        //B.mostrar();
        //System.out.println("ejercicio 2 +++++++++++++++++++++++++++++++");
        //solucion1(B, A);

        //3 mostrar la primera y ultima mascotas
        //System.out.println("ejercicio 3 +++++++++++++++++++++++++++++++");
        //ejer3(A);
        //4 mostrar la penultima mascota
        //System.out.println("ejercicio 4 +++++++++++++++++++++++++++++++");
        //ejer4(A);
        //5 mostrar al dueño con su nombre x y a sus mascotas
        //System.out.println("ejercicio 5 +++++++++++++++++++++++++++++++");
        ejer5(B, A, "Daniela");


    }

    public static void ejer3(LDobleM a)
    {
        NodoM z=a.getP();
        int c=a.nroNodos();
        
        z.mostrar();
        z=z.getSig();
        
        int m=1;

        while(z!=null)
        {
            z=z.getSig();
            m=m+1;
            if(m==c-1){
                z.mostrar();
            }
        }
    }

    public static void ejer4(LDobleM a)
    {
        NodoM z=a.getP();
        int c=a.nroNodos();

        for(int i=1;i<=c-2;i++)
        {
            z=z.getSig();
        }
        z.mostrar();
        

    }
    


    public static void solucion1(LDobleD a, LDobleM b)
    {   
        NodoD r=a.getP();
        NodoM w=b.getP();
        while (r!=null)
        {   
             System.out.println("Dueno: "+r.getD().getNombre());
             for( int i=1;i<=r.getD().getNromascotas();i++)
             {
                    System.out.println("\t"+w.getNombre()+" "+w.getTipo()+" "+w.getEdad());
                    w=w.getSig();
             }    
             r=r.getSig();
        }
    }




    public static void ejer5(LDobleD a, LDobleM b, String k)
    {
        NodoD x = a.getP();
        NodoM y = b.getP();
        for(int i=1;i<=a.nroNodos();i++)
        {
            if(x.getD().getNombre().equals(k))
            {
                System.out.println("El Dueño"+k+" tiene las siguientes mascotas");
                for(int j=1;j<=x.getD().getNromascotas();j++)
                {
                    y.mostrar();
                    y=y.sig;
                }
                x=x.getSig();
            }
            else
            {
                for(int j=1;j<=x.getD().getNromascotas();j++)
                {
                    
                    y=y.sig;
                }
                x=x.getSig();   
            }

        }

    }
}
