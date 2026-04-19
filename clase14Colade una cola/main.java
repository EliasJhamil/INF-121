public class main {
    public static void main(String[] args)
    {
        CSimpleM a=new CSimpleM();
        CSimpleM b=new CSimpleM();
        CSimpleM c=new CSimpleM();
        CSimpleM d=new CSimpleM();
        

        Mascota m1=new Mascota("Luli", "Perro", 5);
        Mascota m2=new Mascota("Tooto", "Gato", 8);
        Mascota m3=new Mascota("Pantera", "Perro", 3);
        Mascota m4=new Mascota("PanteraRazo", "Perro", 6);
        Mascota m5=new Mascota("Chivo", "Perro", 1);
        Mascota m6=new Mascota("Alvin", "Gato", 12);
        Mascota m7=new Mascota("LaQUESO", "Perro", 16);
        Mascota m8=new Mascota("Pil", "Gato", 3);
        
        a.adicionar(m1);
        a.adicionar(m2);
        a.adicionar(m3);
        b.adicionar(m4);
        b.adicionar(m5);
        c.adicionar(m6);
        c.adicionar(m7);
        d.adicionar(m8);
        
        //a.mostrar();

        CCircularD B=new CCircularD();

        Dueno d1=new Dueno(9870322, "Jhamil", a);
        Dueno d2=new Dueno(7089746, "Akemy", b);
        Dueno d3=new Dueno(9870322, "Jhamil", c);
        Dueno d4=new Dueno(9870322, "Jhamil", d);

        B.adicionar(d1);
        B.adicionar(d2);
        B.adicionar(d3);
        B.adicionar(d4);

        //B.mostrar();
        //eje2
        //tipoX(B, "Perro");

        //ejer 3  mostrar las mascotas tipo x edad mayor a y

        contar(B,"Perro");
        //ejer3(B, "Perro", 6);
        contar(B, "Gato");

    }

    public static void tipoX(CCircularD a, String x)
    {
        CCircularD b=new CCircularD();
        while(!a.esvacia())
        {
            CSimpleM aux=new CSimpleM();

            Dueno d=a.eliminar();
            CSimpleM cm=d.getM();

            while(!cm.esvacia())
            {
                Mascota m=cm.eliminar();
                if(m.getTipo().equals(x)){
                    System.out.println(m.getNombre());}
                aux.adicionar(m);
            }
            //d.setM(aux);
            cm.vaciar(aux);
            b.adicionar(d);
        }
        a.vaciar(b);
    }  

    /*public static void ejer3(CCircularD a, String x, int y)
    {
        CCircularD CCD=new CCircularD();
        while(!a.esvacia())
        {
            CSimpleM aux=new CSimpleM();

            Dueno m=a.eliminar();
            CSimpleM csm=m.getM();
            while(!csm.esvacia())
            {
                Mascota m1=csm.eliminar();
                if(m1.getTipo().equals(x) && m1.getEdad()>y)
                    System.out.println(m1.getNombre());
                    aux.adicionar(m1);
            }

            csm.vaciar(aux);

            CCD.adicionar(m);
        }
        a.vaciar(CCD);
    }

    */
    public static void contar(CCircularD a, String x)
    {
        int c=0;
        CCircularD b=new CCircularD();
        while(!a.esvacia())
        {
            CSimpleM aux=new CSimpleM();

            Dueno d=a.eliminar();
            CSimpleM cm=d.getM();

            while(!cm.esvacia())
            {
                Mascota m=cm.eliminar();
                if(m.getTipo().equals(x))
                    c++;
                aux.adicionar(m);
            }
            //d.setM(aux);
            cm.vaciar(aux);
            b.adicionar(d);
        
        }
        a.vaciar(b);
        System.out.println("Total de mascotas vacunadas>> "+c+" tipo >> "+x);

    }
}


