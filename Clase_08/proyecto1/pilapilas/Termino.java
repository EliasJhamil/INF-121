public class Termino{
    private
    int coeficiente, exponente;
    Termino(int a, int b)
    {
        coeficiente=a;
        exponente=b;
    }
    public int getCoeficiente() {
        return coeficiente;
    }
    public int getExponente() {
        return exponente;
    }
    public void setCoeficiente(int coeficiente) {
        this.coeficiente = coeficiente;
    }
    public void setExponente(int exponente) {
        this.exponente = exponente;
    }
    void print()
    {
        System.out.println(coeficiente+"x°"+exponente);
    }
}