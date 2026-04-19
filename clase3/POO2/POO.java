public class POO {
    public static void main(String[] args)
    {
        Persona A= new Persona("Jhamil ", "Mamani ", "Colque ", 79111239 , 9870322 );
        Persona A1=new Persona("Luana", "Torrez", "Vargas", 65151619 , 9876543);
        Persona A2=new Persona("Melissa", "Ramirez", "Mendoza", 78933839, 8474846);
        Estudiante E1=new Estudiante(1845, "Alex", "Castillo ", "Di Maria", 79111238, 9446486);
        A.print();
        A1.print();
        A2.print();
        E1.print();    //el .print va a invocar la funcion print de ESTUDIANTE pero recordemos que tambien esa funcion imprime a Persona

        Proyecto P1= new Proyecto("La vida de los animales", "Biologia", 123, "Carlos", "Poloa", "Origena", 1845, 987644);
        Proyecto P2=new Proyecto("Informatica", 123, "Mauricio", "Fernandez", "Quispe", 18456, 987654);
        P1.print();
        P2.print();


    }
}
