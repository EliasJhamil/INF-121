public class maincolacadenas {
    public static void main(String[] args)
    {
        //1
        CSimpleN A=new CSimpleN();
        A.adicionar("Auan");
        A.adicionar("Luce");
        A.adicionar("Aaria");
        A.adicionar("Maria");
        A.adicionar("Juani");
        // ejer 2
        verifica(A, "Luce");
        //EJER 3
        ejer3(A);
        //ejer 4
        ejer4(A);
        //eje5
        ejer5(A);
        

        


        /*CSimpleN B = new CSimpleN();
        B.adicionar(Leer.dato());
        B.adicionar(Leer.dato());
        B.adicionar(Leer.dato());
        
        
        B.mostrar();

        
        System.out.println(" >> ");

        CSimpleN C = new CSimpleN();
        C.llenar(5);
        C.mostrar();*/
    }
    //2
    public static void verifica(CSimpleN a,String x)
    {
        System.out.println("eje2");
        int c=0;
        CSimpleN aux=new CSimpleN();
        while(!a.esvacia())
        {
            String nx=a.eliminar();
            if(nx.equals(x))
                c++;
            aux.adicionar(nx);
        }
        a.vaciar(aux);
        if(c>1)
        {
            System.out.println("SE REPITE MFK!!!");
        }
        else
        {
            System.out.println("No se repite puñetas!!!!");
        }
    }
    //3 
    /*public static void ejer3(CSimpleN w, String X)
    {
        CSimpleN a = new CSimpleN();
        CSimpleN z = new CSimpleN();

        while(!w.esvacia())
        {
            String elem=w.eliminar();
           
            
            if(elem.charAt(0)=='X')
            {
                a.adicionar(elem);
                a.mostrar();
            }
            else{
                z.adicionar(elem);
            }
            
        }
        w.vaciar(a);
        w.vaciar(z);
        


    }*/
    public static void ejer3(CSimpleN w)
    {
    System.out.println("eje3");
        CSimpleN a = new CSimpleN();
        CSimpleN z = new CSimpleN();

        while(!w.esvacia())
        {
            String elem=w.eliminar();
           
            
            if(elem.charAt(0)=='A')
            {
                a.adicionar(elem);
            
            }
            else{
                z.adicionar(elem);
            }
            
        }
        w.vaciar(a);
        w.vaciar(z);
        w.mostrar();
    }
    
    //ejr4
    public static void ejer4(CSimpleN a)
    {
    System.out.println("eje 4");
        CSimpleN aux1=new CSimpleN();
        CSimpleN aux2=new CSimpleN();

        while(!a.esvacia())
        {
            String npm=a.eliminar();
            char cadena=npm.charAt(npm.length()-1);
            if(cadena=='a' || cadena=='e' || cadena=='i' || cadena=='o' || cadena=='u')
            {
                aux1.adicionar(npm);
            }
            else
            {
                aux2.adicionar(npm);
            }
        }
        a.vaciar(aux1);
        a.vaciar(aux2);
        a.mostrar();
    }
    //ejer 5
    public static void ejer5(CSimpleN a)
    {
        System.out.println("ejer 5");
        CSimpleN aux1=new CSimpleN();
        CSimpleN aux2=new CSimpleN();

        while(!a.esvacia())
        {
            String npm=a.eliminar();
            if(npm.length()==5)
            {
                aux1.adicionar(npm);
            }
            else
            {
                aux2.adicionar(npm);
            }

            
        }
        a.vaciar(aux1);
        a.vaciar(aux2);
        a.mostrar();

    }    


    //ejer 6
    public static void ejer6(CSimpleN a)
    {
        System.out.println("ejer 6");
        CSimpleN aux1=new CSimpleN();
        CSimpleN aux2=new CSimpleN();
        

        int c=a.nroelem();
        while(a.esvacia())
        {
            String npm=a.eliminar();
            
            if(c==1 || c==a.nroelem())
            {
                aux1.adicionar(npm);
                aux1.mostrar();
                

            }
            else{
                
                aux2.adicionar(npm);
            }
            
        }
        a.vaciar(aux1);
        a.vaciar(aux2);
        a.mostrar();
    }
}