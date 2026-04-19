public class PilaT {

    private int max = 50;
    private Termino v[] = new Termino[max + 1];
    private int tope;

    public PilaT() {
        tope = 0;
    }

    boolean esvacia() {
        if (tope == 0) {
            return true;
        }
        return false;
    }

    boolean esllena() {
        if (tope == max) {
            return (true);
        }
        return (false);
    }

    int nroelem() {
        return (tope);
    }

    void adicionar(Termino elem) { //el adicionar va a devolver al vector original
        if (!esllena()) {
            tope++;
            v[tope] = elem;
        } else {
            System.out.println("Pila llena");
        }
    }

    Termino eliminar() {
        Termino elem = null;
        if (!esvacia()) {
            elem = v[tope];
            tope--;
        } else {
            System.out.println("La pila vacia");
        }
        return (elem);
    }

    void printstack() {
        Termino elem;
        if (esvacia()) {
            System.out.println("Pila vacia");
        } else {
            System.out.println("\n Terminos de la Pila ");
            PilaT aux = new PilaT();
            while (!esvacia()) {
                elem = eliminar();
                aux.adicionar(elem);
                elem.print(); //  este metodo esta vinculado con la clase Alumno
            }
            while (!aux.esvacia()) {
                elem = aux.eliminar();
                adicionar(elem);
            }
        }
    }

    void vaciar(PilaT a) {
        while (!a.esvacia()) {
            adicionar(a.eliminar());
        }

    }
}
