public class Proyectos{
    private
    int c1,c2,nota;
    String titulo;
    public
    Proyectos(String a, int b, int c,int d)
    {
        titulo=a;
        c1=b;
        c2=c;
        nota=d;

    }

    public void setC1(int c1) {
        this.c1 = c1;
    }
    public void setC2(int c2) {
        this.c2 = c2;
    }
    public void setNota(int nota) {
        this.nota = nota;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public int getC1() {
        return c1;
    }
    public int getC2() {
        return c2;
    }
    public int getNota() {
        return nota;
    }public String getTitulo() {
        return titulo;
    }
    void print()
    {
        System.out.println(titulo+" "+c1+" "+c2+" "+nota);
    }

    public void mostrar() {
     System.out.println(titulo+" "+c1+" "+c2+" "+nota);}
}