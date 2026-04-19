public class main {
    public static void main(String[] args) {
        LSimpleP a1= new LSimpleP();
        a1.adicion("Lucy", 10);
        a1.adicion("Martin", 50);
        a1.adicion("Alex", 18);
        a1.adicion("Laura", 19);

        LSimpleP a2 = new LSimpleP();
        a2.adicion("Liz", 20);
        a2.adicion("Gustavo", 20);

        LSimpleP a3= new LSimpleP();
        a2.adicion("Maria", 2);
        a2.adicion("Jose", 20);
        a2.adicion("Scarlett",16);

        LSimpleP a4=new LSimpleP();
        a2.adicion("Mariana", 5);
        a2.adicion("Paola",20);


        

        LSimpleB B=new LSimpleB();

        B.adiFinal(4042, "Toyota", a1);
        B.adiFinal(2345, "Suzuki", a2);
        B.adiFinal(9712, "Mirror", a3);
        B.adiFinal(7300, "Toyota", a4);
        // B.mostrar();  
        
        LSimpleB2 C = new LSimpleB2();
        C.adiFinal(3275, "KingLong", a1.getP());
        C.adiFinal(3725, "Subaru", a2.getP());
        C.adiFinal(8945, "Susuki", a3.getP());
        C.adiFinal(2387, "Kai", a4.getP());
        System.out.println("Direccion Primer nodo");
        //C.mostrar();
        System.out.println("Direccion Primer nodo");
        //C.mostrar2();
        //4. Cuantos pasajeros tienen la edad X
        //EdadX(B, 10);
        //EdadX2(C, 10);
        //5. Mostrar a los pasajeros del bus con la placa X
        ejer5(B, 9712);
        //6. Mostrar la placa del bus donde esta el pasajero con nombre X
        //7. Mostrar al Ultimo pasajero de cada Bus
    }

    public static void EdadX(LSimpleB a, int x)
    {
        int c=0;
        NodoB r= a.getP();
        while (r!=null) {
            //revisa edad de los pasajeros
            NodoP w=r.getA().getP();
            while (w!=null) {
                if(w.getEdad()==x)
                    c++;
                w=w.getSig();
            }
            r=r.getSig();
        }
        System.out.println("Cantidad>> "+c);
    }
    /*public static void edadX2(LSimpleB a, int x) {
        int c = 0;
        NodoB2 r = a.getP();
        while (r != null) {
            //revisor edad pasajeros
            NodoP w = r.getDp();
            while (w != null) {
                if (w.getEdad() == x) {
                    c++;
                }
                w = w.getSig();
            }
            r = r.getSig();
        }
        System.out.println("La cantidad de es: " + c);
    }*/
     //5. Mostrar a los pasajeros del bus con la placa X
     public static void ejer5(LSimpleB a, int x){
        NodoB r = a.getP();
        while(r!=null){
            if(r.getPlaca()==x){
                NodoP w = r.getA().getP();
                while(w!=null){
                    w.mostrar();
                    w = w.getSig();
                }
            }
            r = r.getSig();
        }
    }
    public static void nameX(LSimpleB a, String x){
        NodoB r = a.getP();
        while(r!=null){
            NodoP w = r.getA().getP();
            while(w!=null){
                if(w.getNombre().equalsIgnoreCase(x)){
                    System.out.println(r.getPlaca());
                }
                w = w.getSig();
            }
            r = r.getSig();
        }
    }
    public static void lastP(LSimpleB a){
        NodoB r = a.getP();
        while(r!=null){
            int c = 0;
            NodoP w = r.getA().getP();
            while(w!=null){
                c++;
                w = w.getSig();
            }
            int f = 0;
            NodoP w1 = r.getA().getP();
            while(w1!=null){
                f++;
                if(f==c){
                    w1.mostrar();
                }
                w1 = w1.getSig();
            }
            r = r.getSig();
        }
    }

    
}
