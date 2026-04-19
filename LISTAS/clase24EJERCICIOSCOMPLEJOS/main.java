public class main {
    public static void main(String[] args) {
        System.out.println("++++++++++++++++++++++++++LISTA SIMPLE PARTICIPANTES++++++++++++++++++++++++++++");
        LSimpleP A = new LSimpleP();
        A.add(9870322, "Juan", "Estudiante", "UMSA");
        A.add(45673644, "Pepe", "Estudiante", "UPEA");
        A.add(9823759, "Maria", "Estudiante", "CATOLICA");
        A.add(982375, "Scarlett", "Estudiante", "");
        A.add(8932758, "Alex", "Estudiante", "UMSA");
        //A.show();

        LSimpleI B= new LSimpleI();
        B.add(9870322, "SI");
        B.add(45673644, "NO");
        B.add(9823759, "NO");
        B.add(982375, "SI");
        B.add(8932758, "SI");
        B.add(9870322, "SI");

        LSimpleI B2= new LSimpleI();
        B2.add(837456, "SI");
        B2.add(79437, "NO");
        B2.add(754353, "NO");
        B2.add(39725, "SI");
        B2.add(983275, "SI");
        B2.add(9870322, "SI");

        System.out.println("++++++++++++++++++++++++++LISTA SIMPLE INTEGRANTES++++++++++++++++++++++++++++");
        //B.show();
        
        System.out.println("++++++++++++++++++++++++++LISTA DOBLE ACTIVIDADES ++++++++++++++++++++++++++++");
        LDobleA C= new LDobleA();
        C.adiprincipio(11, "Conferencia", "REDES NEURONALES", "20/06", "Tarde", "Paraninfo", B);
        C.adiprincipio(11, "Tutorial", "INTELIGENCIA ARTICIAL", "21/06", "Noche", "Piso 6", B);
        //C.mostrar();

        //ejer1(A, "UMSA");

        solucion2(C);
        solucion3(C, A, "Tutorial");
        ejer6(C, B, A);


        
    }

    public static void ejer1(LSimpleP a, String x)
    {
        System.out.println("++++++++++++++++++++++++++EJERCICIO 3++++++++++++++++++++++++++++");
        NodoP r=a.getP();
        while (r!=null) {
            if(r.getUni().equals(x) && r.getTipo().equals("Estudiante"))
                System.out.println("CI>> " +r.getCi()+" NOMBRE>> "+r.getNom());
            r=r.getSig();
        }

    }
    

    public static void ejer6(LDobleA a, LSimpleI b , LSimpleP c )
    {
        //registrar a un PARTICIPANTE e inscribirlo a todos los tuturiales
        System.out.println("++++++++++++++++++++++++++EJERCICIO 6++++++++++++++++++++++++++++");   
        NodoP r= c.getP();
        c.show();
        while(r.getSig()==null)
        {
            r=r.getSig();
        }
        NodoP aux=new NodoP();
        aux.setCi(9870322);
        aux.setNom("Jhamil");
        aux.setTipo("Estudiante");
        aux.setUni("UMSA");
        r.setSig(aux);

        
        
        

        
        c.show();
        a.mostrar();
        
        


    }

    public static void solucion2(LDobleA a) {
        System.out.println("++++++++++++++++++++++++++EJERCICIO 4++++++++++++++++++++++++++++");
        NodoA r = a.getC();
        while (r != null) {
            System.out.println(r.getDescrip() + " / " + r.getFecha());
            System.out.println(contar(r.getA()));
            r = r.getSig();
        }
    }

    public static int contar(LSimpleI a) {
        int c = 0;
        NodoI w = a.getP();
        while (w != null) {
            if (w.getAsistio().equalsIgnoreCase("si")) {
                c++;
            }
            w = w.getSig();
        }
        return c;
    }

    public static void solucion3(LDobleA a, LSimpleP b, String x) {
        System.out.println("++++++++++++++++++++++++++EJERCICIO 5++++++++++++++++++++++++++++");
        NodoA r = a.getC();
        while (r != null) {
            if (r.getTipo().equalsIgnoreCase(x)) {
                mostrar(r.getA(), b);
            }
            r = r.getSig();
        }
    }

    public static void mostrar(LSimpleI a, LSimpleP b) {
        NodoI r1 = a.getP();
        while (r1 != null) {
            if (r1.getAsistio().equalsIgnoreCase("si")) {
                System.out.println(buscar(r1.getCi(), b));
            }
            r1 = r1.getSig();
        }
    }

    public static String buscar(int ci, LSimpleP b) {
        NodoP r2 = b.getP();
        while (r2 != null) {
            if (r2.getCi() == ci) {
                return r2.getNom();
            }
            r2 = r2.getSig();
        }
        return "";
    }
}
