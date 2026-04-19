package MultiListas;

public class mainL {
    public static void main(String[] args) {
        //sea una lista de Buses cada bus tiene :placa,marca y una lista de pasaasjeros(nombre,edad)
        LSimpleP a1 = new LSimpleP();
        a1.adicion("Lucy", 10);
        a1.adicion("Pedro", 20);
        a1.adicion("Ana", 17);
        a1.adicion("Maria", 9);

        LSimpleP a2 = new LSimpleP();
        a2.adicion("Luis", 10);
        a2.adicion("Rosio", 20);

        LSimpleP a3 = new LSimpleP();
        a3.adicion("Rene", 10);
        a3.adicion("Jaime", 20);
        a3.adicion("Alison", 17);

        LSimpleP a4 = new LSimpleP();
        a4.adicion("Carlos", 10);

        LSimpleB  B = new LSimpleB();
        B.adicion("abc123", "toyota", a1);
        B.adicion("xyz444", "nissan", a2);
        B.adicion("www333", "chevrolet", a3);
        B.adicion("aaa321", "toyota", a4);
        B.mostrar();
        //Lista de Buses que almacena placa,marca;
        //Direccion 
        LSimpleB2 B2 = new LSimpleB2();
        B2.adicion("abc123", "toyota", a1.getP());
        B2.adicion("xyz444", "nissan", a2.getP());
        B2.adicion("www333", "chevrolet", a3.getP());
        B2.adicion("aaa321", "toyota", a4.getP());
        System.out.println("DIRECCION PRIMER");
        B2.mostrar();
        // 2
        System.out.println("DIRECCION PRIMER");
        B2.mostrar2();
        //4 cuantos pasaajeros tienen la edad x
        System.out.println("- ejercicio 4");
        edadX(B, 10);
        edadX2(B2,10);
        //5 MOSTRAR A LOS PASAJEROS DEL BUS CON PLACA X
        System.out.println("- ejercicio 5");
        ejercicio5(B, "abc123");
        //6 MOSTRAR LA PLACA DEL BUS DONDE ESTA PASAJERO CON NOMBRE X
        System.out.println("- ejercicio 6");
        ejercicio6(B, "Rene");
        //(++)MOSTRAR AL ULTIMO PASAJERO DE CADA BUS
        System.out.println("(++)");
        ultimo(B);
    }
    public static void ultimo(LSimpleB a){
        NodoB r = a.getP();
        while (r!=null) {
            NodoP r2 = r.getA().getP();
            while (r2!=null) {
                if (r2.getSig()== null) {
                    System.out.println("< "+r2.getNombre()+" "+r2.getEdad()+" >");
                }
                r2=r2.getSig();
            }
            r=r.getSig();
        }
    }
    public static void ejercicio6(LSimpleB a,String x){
        NodoB r = a.getP();
        while (r!=null) {
            NodoP r2 = r.getA().getP();
            while (r2!=null) {
                if (r2.getNombre()==x) {
                    System.out.println(r.getPlaca());
                }
                r2=r2.getSig();
            }
            r=r.getSig();
        }
    }
    public static void ejercicio5(LSimpleB a,String x){
        NodoB r= a.getP();
        while (r!=null) {
            if (r.getPlaca()==x) {
                r.getA().mostrar();
            }
            r=r.getSig();
        }
    }
    public static void edadX(LSimpleB a,int x){
        int c=0;
        NodoB r=a.getP();
        while (r!=null) {
            NodoP r2 = r.getA().getP();
            while (r2!=null) {
                if (r2.getEdad() == x) {
                    c++;
                }
                r2=r2.getSig();
            }
            r=r.getSig();
            System.out.println("Cantidad: "+c);
        }
    }
    public static void edadX2(LSimpleB2 a,int x){
        int c=0;
        NodoB2 r=a.getP();
        while (r!=null) {
            NodoP r2 = r.getA();
            while (r2!=null) {
                if (r2.getEdad() == x) {
                    c++;
                }
                r2=r2.getSig();
            }
            r=r.getSig();
        }
        System.out.println("Cantidad: "+c);
    }
}
