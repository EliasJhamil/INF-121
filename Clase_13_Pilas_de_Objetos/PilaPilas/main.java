import java.util.Stack;

public class main {
    public static void main(String[] args)
    {
        PilaP p1=new PilaP();
        p1.adicionar("uno");
        p1.adicionar("dos");
        p1.adicionar("tres");
        p1.adicionar("cuatro");
        p1.adicionar("cinco");

       // p1.mostrar();

        PilaP p2=new PilaP();
        p2.adicionar("hola");
        p2.adicionar("que");
        p2.adicionar("uno");
     

//        p2.mostrar();

        PilaP p3=new PilaP();
        p3.adicionar("cinco");
        p3.adicionar("que");
        p3.adicionar("macaco");
        p3.adicionar("hola");
        p3.adicionar("cola");
        p3.adicionar("ester egg");

        PilaPP A= new PilaPP();
        A.adicionar(p1);
        A.adicionar(p2);
        A.adicionar(p3);

        A.print();

        System.out.println("+++++++++++++++++++++++++++++++++++++");

        ColaP B=new ColaP();
        B.adicionar(p1);
        B.adicionar(p2);
        B.adicionar(p3);

        B.mostrar();  

        System.out.println("++++++++++++++++++++++++++++++++++++++++++");

        //palabraX(A, "hola");
        //mostrar las pilas que tienen la palabra X
        //4 
        ejer4(A);
    }

    public static void palabraX(PilaPP a, String x )
    {
        PilaPP aux=new PilaPP();
        while(!a.esvacia())
        {
            PilaP px=a.eliminar();
            if(verifica(px, x)){
                px.mostrar();
            }
            aux.adicionar(px);
        }
        a.vaciar(aux);
    }
    public static boolean verifica(PilaP b, String x)
    {
        boolean sw=false;
        PilaP bb=new PilaP();
        while(!b.esvacia())
        {
            String palabra=b.eliminar();
            if(palabra.equals(x))
                sw=true;
            bb.adicionar(palabra);
        }
        b.vaciar(bb);
        return sw;
    }

   public static void ejer4(PilaPP a)
   {
    PilaPP aux=new PilaPP();
    PilaPP aux2=new PilaPP();
    while(!a.esvacia()){
        PilaP auxpi=new PilaP();
        PilaP auxp2=new PilaP();
        PilaP PICA=new PilaP();

        PilaP px1=a.eliminar();  //EXTRAE LA PILA
        auxpi.vaciar(px1);
        
        String cadena=auxpi.eliminar();
        PICA.adicionar(cadena);
        
        auxp2.vaciar(auxpi);   //volver a poner los elementos en su lugar
        aux.adicionar(auxp2);
    }
    
    a.vaciar(aux);
    a.vaciar(aux2);
    a.print();

    
}
    
    
    
}
