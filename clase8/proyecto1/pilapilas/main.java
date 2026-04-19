
public class main {
    public static void main(String[] args)
    {
        PilaT A=new PilaT();
        Termino t1=new Termino(3, 4);
        Termino t2=new Termino(1, 2);
        Termino t3=new Termino(-6, 0);
        A.adicionar(t1);
        A.adicionar(t2);
        A.adicionar(t3);
        PilaT B= new PilaT();
        Termino t4=new Termino(-2, 6);
        Termino t5=new Termino(4, 3);
        Termino t6=new Termino(1, 2);
        Termino t7=new Termino(1, 1);
        B.adicionar(t4);
        B.adicionar(t5);
        B.adicionar(t6);
        B.adicionar(t7);

        //ejer1
        ejercicio(A, B);
        //ejer 3
        ejercicio3(A, B);
        //ejer 4
        cuantTerminos(A, B);
        //ejer 6
        //ejer6(A, B);
    }

   //eje1
    public static void ejercicio(PilaT a, PilaT b)
    {
        if(a.nroelem()>b.nroelem())
        {
            a.mostrar();
        }
        else
        {
            if(b.nroelem()>a.nroelem())
            {
                b.mostrar();
            }
        }
    }
    public static void solucion(PilaT a, PilaT b)
    {
        PilaT a1=new PilaT();
        while(!a.esvacia())
        {
            Termino tx=a.eliminar();
            if(verifica(b,tx))
                tx.mostrar();
            a1.adicionar(tx);
        }
        a.vaciar(a1);
    }
    public static boolean verifica(PilaT T, Termino tx)
    {
        boolean sw=false;
        PilaT z= new PilaT();
        while(!T.esvacia());
        {
            Termino w=T.eliminar();
            if(tx.getCoeficiente()==w.getCoeficiente() && tx.getExponente()==tx.getExponente())
                sw=true;
            z.adicionar(w);
        }
        T.vaciar(z);
        return sw;

    }
    //eje 3
    public static void ejercicio3(PilaT A, PilaT B)
    {
        int c=0;
        int c2=0;
        PilaT r= new PilaT();
        while(!A.esvacia())
        {
            Termino w=A.eliminar();
            if(w.getCoeficiente()==1)
            {
                c++;
                r.adicionar(w);
            }
        A.vaciar(r);
        }
        
        System.out.println("El numero total de coeficientes que se repite en la primera pila es de >> "+ c);
        PilaT n= new PilaT();
        while(!B.esvacia())
        {
            Termino l=B.eliminar();
            if(l.getCoeficiente()==1)
            {
                c2++;
                n.adicionar(l);  
            }
        B.vaciar(n);
        }
        
        System.out.println("El numero total de coeficientes que se repite en la primera pila es de >> "+ c2);

        A.mostrar();
        B.mostrar();
    }
    //ejer4
    public static void cuantTerminos(PilaT A,PilaT B){
        PilaT aux = new PilaT();
        PilaT aux2 = new PilaT();
        int cont2 = 0,cont =0;
        while (!A.esvacia()) {
            Termino tx = A.eliminar();
            if(tx.getCoef() == 1){cont++;}
            aux.adicionar(tx);
        }
        while (!B.esvacia()) {
            Termino tx = B.eliminar();
            if(tx.getCoef() == 1){cont2++;}
            aux2.adicionar(tx);
        }
        System.out.println("Pila A tiene "+cont+" coeficientes");
        System.out.println("Pila B tiene "+cont2+" coeficientes");
        A.vaciar(aux);
        B.vaciar(aux2);
    }
    // ejer 6

    public static void ejer6(PilaT A, PilaT B)
    {
        
        PilaT aux2= new PilaT();
        Termino tx=A.eliminar();
        Termino pen=A.eliminar();
        while(!B.esvacia())
        {
            Termino pt=B.eliminar();
            aux2.adicionar(pt);
        }
        B.adicionar(aux2.eliminar());
        B.adicionar(pen);
        while(!aux2.esvacia())
        {
            B.adicionar(aux2.eliminar());
        }
        System.out.println("ejer 6 resu");
        B.mostrar();
        
    }

    
}
