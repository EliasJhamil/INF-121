public class main {
    public static void main(String[] args) {
        LSimpleE E1=new LSimpleE();
        E1.adicionar("Jhamil", "Mamani", "Colque", 111);
        E1.adicionar("Robert", "Guzman", "Centellas", 222);
        E1.adicionar("German", "Lidia", "Castillo", 333);
        E1.adicionar("Oscar", "Laura", "Quispe", 444);

        LSimpleE E2=new LSimpleE();
        E2.adicionar("Luis", "Huanca", "Nina", 555);
        E2.adicionar("Ana", "Mamani", "Roca", 666);
        E2.adicionar("Balbio", "Quispe", "Mamani",777);

        LSimpleE E3=new LSimpleE();
        E3.adicionar("Roxxane", "Tapia", "Quispe", 888);
        E3.adicionar("Alex", "Rios", "Smith",999);
        E3.adicionar("Dilan", "Ferreira", "Mamani",000);




        LSimpleC c1= new LSimpleC();
        c1.adicionar("Quinto", "B", 123, E1);
        c1.adicionar("Segundo", "C", 456, E2);
        c1.adicionar("Sexto", "A", 789, E3);

        //c1.mostrar();


        LDobleT T1=new LDobleT();
        T1.adiprincipio("AVES", "Presento", 111);
        T1.adiprincipio("PLANTAS", "No presento", 222);
        T1.adiprincipio("ANIMALES", "Presento", 333);
        T1.adiprincipio("MEDICINA", "Presento", 444);

        LDobleT T2=new LDobleT();
        T2.adiprincipio("INFORMATICA", "Presento", 555);
        T2.adiprincipio("QUIMICA", "No presento", 666);
        T2.adiprincipio("FISICA", "No presento", 777);

        LDobleT T3=new LDobleT();
        T3.adiprincipio("MUSICA", "Presento", 888);
        T3.adiprincipio("FILOSOFIA", "No Presento", 999);
        T3.adiprincipio("ELECTRONICA", "No presento", 000);
     
        LDobleM B = new LDobleM();
        B.adiprincipio("Matematicas", "Pablo", T1);
        B.adiprincipio("Artes Plasticas", "Erick", T2);
        B.adiprincipio("Administracion", "Paola", T3);

        //B.mostrar();

        System.out.println("++++++++++++INCISO B++++++++++++++++++++++");
        incisob(c1, B, "Segundo");

        System.out.println("++++++++++++INCISO C++++++++++++++++++++++");
        incisoc(c1, B);
    }

    public static void incisob(LSimpleC a, LDobleM b, String x)
    {
        //del curso con nombre x mostrar a los estudiantes que presentarion algun trabajo
        NodoC w=a.getP();
        NodoM w2=b.getP();
        
        while (w!=null) {
            
            if(w.getNombre().equals(x)){
                NodoE m=w.getQ().getP();
                NodoT m2=w2.getR().getP();
                while (m!=null) {
                    System.out.println("El estudiante "+m.getNombre()+" presento>> "+ m2.getTitulo());
                    m=m.getSig();
                    m2=m2.getSig();
                }
            }
        w2=w2.getSig();
        w=w.getSig();    
        }
    }

    public static void incisoc(LSimpleC a, LDobleM b)
    {
        // de cada curso de 6 de secundario determinar si cada estudiante presento o no algun trabajo
        NodoC w=a.getP();
        NodoM w2=b.getP();
        
        while (w!=null) {
            
            if(w.getNombre().equals("Sexto")){
                NodoE m=w.getQ().getP();
                NodoT m2=w2.getR().getP();
                while (m!=null) {
                    if(m2.getTipo().equals("Presento")){
                        System.out.println("El estudiante "+ m.getNombre()+"  >> Presento su trabajo");
                    }
                    else{
                        System.out.println("El estudiante "+ m.getNombre()+"  >> No presento su trabajo");   
                    }
                    
                m=m.getSig();
                m2=m2.getSig();
                }
            }
        w2=w2.getSig();
        w=w.getSig();    
        }

    }
    
}
