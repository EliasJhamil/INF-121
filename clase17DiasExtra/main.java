public class main {
    public static void main(String[] args)
    {
        PilaM A= new PilaM();
        PilaM B=new PilaM();

        Mascota m1=new Mascota("Luli", "Perro", 3);
        Mascota m2=new Mascota("Alvin", "Gato", 5);
        Mascota m3=new Mascota("Mastodonte", "Loro", 1);
        Mascota m5=new Mascota("Sonso", "Perro", 4);
        Mascota m6=new Mascota("Chimulti", "Gato", 2);
        Mascota m7=new Mascota("Gastpar", "Loro", 3);
        Mascota m8=new Mascota("Enemi", "Perro", 4);
        Mascota m9=new Mascota("Quin", "Gato", 5);
        Mascota m10=new Mascota("SO", "Loro", 10);


        A.adicionar(m1);
        A.adicionar(m2);
        A.adicionar(m3);
        A.adicionar(m5);
        A.adicionar(m6);

        B.adicionar(m7);
        B.adicionar(m8);
        B.adicionar(m9);
        B.adicionar(m10);
        
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
        //A.mostrar();
        //B.mostrar();

        /*solucion(A, B, "Perro");
        A.mostrar();
        B.mostrar();*/



        CSimpleV C=new CSimpleV();

        Vacunador v1=new Vacunador("1/02/23", "Juan");
        Vacunador v2=new Vacunador("2/03/23", "Niki");
        Vacunador v3=new Vacunador("3/03/23", "Pedro");
        Vacunador v4=new Vacunador("25/11/23", "Alvin");
        Vacunador v5=new Vacunador("30/11/23", "Carla");

        C.adicionar(v1);
        C.adicionar(v2);
        C.adicionar(v3);
        C.adicionar(v4);
        C.adicionar(v5);

        CCircularM cx1=new CCircularM();
        cx1.adicionar(m1);
        cx1.adicionar(m2);
        cx1.adicionar(m3);

        CCircularM cx2=new CCircularM();
        cx2.adicionar(m5);
        cx2.adicionar(m6);

        CCircularM cx3=new CCircularM();
        cx3.adicionar(m7);


        CCircularM cx4=new CCircularM();
        cx4.adicionar(m8);
        cx4.adicionar(m9);
        cx4.adicionar(m10);

        CCircularM cx5=new CCircularM();
        cx4.adicionar(m1);
        cx4.adicionar(m7);
        cx4.adicionar(m9);

        PilaPropietarios D = new PilaPropietarios();
        Propietario p1=new Propietario(9870322, "Jhamil", "Mamamni", "Colque", "Calle F", cx1);
        Propietario p2=new Propietario(9876311, "Akemy", "Mamani", "Chi", "Calle O", cx2);

        D.adicionar(p1);
        D.adicionar(p2);

        PilaPropietarios E = new PilaPropietarios();
        Propietario p3=new Propietario(9870322, "Rodrigo", "Maluma", "Quispe", "Calle 57", cx3);
        Propietario p4=new Propietario(9872222, "Akemy", "Mamani", "Chi", "Avenida Simepre Viva", cx4);
        Propietario p5=new Propietario(9876300, "Percy", "Kenta", "Camacho", "Calle 21", cx4);
        
        E.adicionar(p3);
        E.adicionar(p4);
        E.adicionar(p5);

        
        PilaPropietarios F = new PilaPropietarios();
        Propietario p6=new Propietario(9841322, "Betty", "Colque", "Magne", "Calle F", cx5);
        F.adicionar(p6);


        PilaPropietarios G = new PilaPropietarios();
        Propietario p7=new Propietario(8941322, "Martha", "Kenta", "Mamani", "Calle 5", cx1);
        Propietario p8=new Propietario(8941322, "Miranda", "Almida", "Quispe", "Calle 65", cx5);
        Propietario p9=new Propietario(8941322, "Mariana", "Quispe", "Kenta", "Calle I", cx2);
        Propietario p10=new Propietario(8941322, "Cj", "Paty", "Quispe", "Calle P", cx1);
        F.adicionar(p10);
        F.adicionar(p7);
        F.adicionar(p8);
        F.adicionar(p9);

        MultiPilaP Z= new MultiPilaP();
        Z.adicionarv(1, p1);
        Z.adicionarv(1, p2);
        Z.adicionarv(1, p3);
        Z.adicionarv(2, p4);
        Z.adicionarv(3, p5);
        Z.adicionarv(3, p6);
        Z.adicionarv(4, p7);
        Z.adicionarv(4, p8);

        Z.setNpv(4);
        //Z.mostrar();

        contar(C, Z, "Perro", "Juan");
        
    }

    public static void solucion(PilaM a, PilaM b, String x)
    {
        CSimpleM aux= new CSimpleM();
        b.vaciar(a);
        while(!b.esvacia())
        {
            Mascota mx=b.eliminar();
            if(mx.getEspecie().equals(x))
            {
                aux.adicionar(mx);
            }
            else
            {
                a.adicionar(mx);
            }
        }
        while(!aux.esvacia()){
            b.adicionar(aux.eliminar());
        }

    }


    public static void contar(CSimpleV a, MultiPilaP b, String x, String y)
    {
        int z=0;
        int c=0;
        CSimpleV aux= new CSimpleV();
        while(!a.esvacia())
        {
            Vacunador vx=a.eliminar();
            c=c+1;
            if(vx.getNombre().equals(y))
            {
                while(!b.esvacia(c))
                {
                    Propietario px = b.eliminar(c);
                    CCircularM cc=px.getM();
                    Mascota mx=cc.eliminar();
                    if(mx.getEspecie().equals(x)){
                        z=z+1;

                    }
                    
                }
            }
            aux.adicionar(vx);
        }
        a.vaciar(aux);
        System.out.println("El total de mascotas del tipo"+x+" es de >> "+z);
    }
    
}
