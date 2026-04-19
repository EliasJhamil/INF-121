public class PilaPP {
    private
    int max=20;
    PilaP v[]= new PilaP[max+1];
    int tope;
    public
    PilaPP()
    {
        tope=0;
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

    void adicionar(PilaP elem) { //el adicionar va a devolver al vector original
        if (!esllena()) {
            tope++;
            v[tope] = elem;
        } else {
            System.out.println("Pila llena");
        }
    }

    PilaP eliminar() {
        PilaP elem = null;
        if (!esvacia()) {
            elem = v[tope];
            tope--;
        } else {
            System.out.println("La pila vacia");
        }
        return (elem);
    }

    void print () {
        PilaP elem;
        if (esvacia ()) {
            System.out.println("Pila vacia");
        }
        else {
            PilaPP aux = new PilaPP ();
            while (!esvacia ()) {
                elem = eliminar ();
                aux.adicionar(elem); 
                elem.mostrar();
                System.out.println("");
            }
            while (!aux.esvacia()) {
                elem = aux.eliminar ();
                adicionar (elem);
            }
        }
    }

    void vaciar(PilaPP a) {
        while (!a.esvacia()) {
            adicionar(a.eliminar());
        }

    }
}


    

