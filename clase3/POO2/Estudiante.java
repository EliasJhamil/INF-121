public class Estudiante extends Persona {
    private int ru;

    Estudiante(int a,String b, String c, String d,int e,int f)
    {
        
        super(b,c,d,e,f);
        ru=a;              //El super va primero, invocamos el super en honor a la clase superior que en este caso seria Persona

    }

    void print()
    {
        super.print();   //el super invoca el metodo print de PERSONA, este se encargaria de imprimir los elementos de persona
        System.out.println(ru);
    }
}
