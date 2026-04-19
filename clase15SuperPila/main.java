public class main {
    public static void main(String[] args)
    {
        MultiPilaM A = new MultiPilaM();
        Mascota m1=new Mascota("Luli", "Perro", 5);  //1
        Mascota m2=new Mascota("Rodolfo", "Gato", 1);
        Mascota m3=new Mascota("Quisto", "Perro", 4); //1
        Mascota m4=new Mascota("Raul", "Perro", 2);//2
        Mascota m5=new Mascota("Fido", "Gato", 6);//2
        Mascota m6=new Mascota("Quinto", "Perro", 7);//3
        Mascota m7=new Mascota("Uno", "Loro", 8);
        Mascota m8=new Mascota("Lol", "Gato", 2);//3
        Mascota m9=new Mascota("Alvn", "Perro", 1);//4
        Mascota m10=new Mascota("Burbuja", "Loro", 4);//4


        A.adicionar(1, m1);
        A.adicionar(1, m2);
        A.adicionar(1, m3);
        A.adicionar(2, m4);
        A.adicionar(2, m5);
        A.adicionar(3, m6);
        A.adicionar(3, m7);
        A.adicionar(3, m8);
        A.adicionar(4, m9);
        A.adicionar(4, m10);

        A.setNp(4);

        //1
        A.mostrar();

        //2 determinar el numerp de mascotas de cada pila 

        prob1(A);

        System.out.println("++++++++++++++++++++++++++++");

        //3 llevar las primeras mascotas

        prob2(A);

        System.out.println("++++++++++++++++++++++++++++++++");

        //eje4 contar cuantas mascotas del tipo x existen

        prob4(A, "Perro");

        System.out.println("+++++++++++++++++++++++++++++++");
        //ejer 5 crear una multipila de verdurasn


        MultiPilaV B=new MultiPilaV();
        Verdura v1= new Verdura("Lechuga", "Hoja", 5);
        Verdura v2= new Verdura("Coliflor", "Inflorescencia", 6);
        Verdura v3= new Verdura("Apio", "Hoja", 10);
        Verdura v4= new Verdura("Lechuga", "Hoja", 40);
        Verdura v5= new Verdura("Alcachofa", "Yema", 32);
        Verdura v6= new Verdura("Apio", "Tallo", 4);
        Verdura v7= new Verdura("Lechuga", "Hoja", 3);
        Verdura v8= new Verdura(null, null, 55);
        Verdura v9= new Verdura("Apio", "Hoja", 12);

        

        B.adicionarv(1, v1);
        B.adicionarv(1, v2);
        B.adicionarv(1, v3);
        
        B.adicionarv(2, v5);
        B.adicionarv(2, v6);

        B.setNpv(2);

        B.mostrar();
        

    }

    public static void prob1(MultiPilaM a)
    {
        for(int k=1; k<=a.getNp();k++)  
        {
            System.out.println("Pila >> "+k+ "----->"+a.nroelem(k));

        }
    }

    public static void prob2(MultiPilaM a)
    {
        PilaM aux = new PilaM();

        for(int i=1; i<=a.getNp(); i++)
        {
            while(!a.esvacia(i))
                aux.adicionar(a.eliminar(i));       //sacamos todos los elementos a un auxiliar
            a.adicionar(a.getNp()+1,aux.eliminar() );
            a.vaciar(i, aux);      
        }
        a.setNp(a.getNp()+1);

        a.mostrar();
    }

    public static void prob4(MultiPilaM a, String x)
    {
        PilaM aux = new PilaM();
        int c=0;


        for(int i=1; i<=a.getNp();i++)
        {
            while(!a.esvacia(i))
            {
                Mascota m=a.eliminar(i);
                if(m.getTipo().equals(x)){
                    c++;
                }
                aux.adicionar(m);
            }

            a.vaciar(i, aux);
        }
        System.out.println("El total de numero de mascotas es>>> "+c);
    }
    
}
