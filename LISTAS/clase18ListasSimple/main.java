public class main {

    public static void main(String[] args){


        LSimpleD A=new LSimpleD();
        A.adifinal("Ana", 2);
        A.adifinal("Luis", 1);
        A.adifinal("Juan", 1);
        A.adifinal("Maria", 2);
        //A.mostrar();
        LSimpleM B=new LSimpleM();
        B.adifinal(new Mascota("bruno","perro",2));
        B.adifinal(new Mascota("mila","perro",7));
        B.adifinal(new Mascota("pelusa","gato",5));
        B.adifinal(new Mascota("toto","loro",10));
        B.adifinal(new Mascota("blue","loro",5));
        B.adifinal(new Mascota("tato","tortuga",7));

        LSimpleMu C=new LSimpleMu();

        C.adifinal(new Museo("Louvre", "Espana", "Calle 21", 5346456));
        C.adifinal(new Museo("Brithish", "Gran Bretaña", "Esquina de la Paz", 8348453));
        C.adifinal(new Museo("Hermitage", "Franica", "Arco de la victoria", 783645));
        C.adifinal(new Museo("Prado", "Italia", "Venturas Venfica", 3724693));
        C.adifinal(new Museo("Museo de Arte", "Espana", "Avenida Siempre viva", 98453));
        System.out.println("LISTA DE MUSEOS");
        C.mostrar();
        //B.mostrar();

        //ejer2(A, B);

        //ejer3(A,B,"Maria");
    }

    // ejer 2 desplegar los dueños y mascotas
    // ejer 3 mostrar al dueño con nombre x y sus mascotas

    

    public static void ejer2(LSimpleD a, LSimpleM b)
    {
        NodoD r=a.getP();
        NodoM w=b.getP();

        while(r!=null)
        {
            System.out.println("Dueño>> "+r.getNombre());

            for(int i=1; i<=r.getNromascotas();i++)
            {
                w.getMascota().mostrar();
                w=w.sig;
            }
            r=r.sig;
        }
    }

    public static void ejer3(LSimpleD a, LSimpleM b, String x)
    {
        NodoD r= a.getP();
        NodoM w= b.getP();

        while(r!=null)
        {
            if(r.getNombre().equals(x))
            {
                System.out.println("Dueño>> "+r.getNombre());
                for(int i=1;i<=r.nromascotas;i++)
                {
                    
                    w.getMascota().mostrar();
                    w=w.sig;
                }
            }
            else{
                for(int j=1;j<=r.getNromascotas();j++)
                {
                    w=w.sig;
                }
            }

            r=r.sig;

        }

        
    }
    
}
