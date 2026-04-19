public class main {
    public static void main(String[] args) {
        Lista A = new Lista();
        Equipo e1 = new Equipo("aaa", 1, 1);
        Equipo e2 = new Equipo("bbb", 2, 2);
        Equipo e3 = new Equipo("ccc", 3, 3);
        Equipo e4 = new Equipo("ddd", 4, 4);
        Equipo e5 = new Equipo("eee", 5, 5);
        Equipo e6 = new Equipo("ttt", 6, 6);

        Partido p1=new Partido("1 nov", "12pm", 2, 1);
        Partido p2=new Partido("5 nov", "3pm", 0, 0);
        Partido p3=new Partido("6 nov", "7am", 2, 3);

        A.adicion(e1, e2, p1);
        A.adicion(e3, e4, p2);
        A.adicion(e5, e6, p3);

        A.mostrar();
        


    }
    
}
