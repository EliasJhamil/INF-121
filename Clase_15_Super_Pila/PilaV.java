public class PilaV{
    private
    int max=20;
    Verdura v[]= new Verdura[max+1];
    int tope;

    PilaV()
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

    void adicionar(Verdura elem) { //el adicionar va a devolver al vector original
        if (!esllena()) {
            tope++;
            v[tope] = elem;
        } else {
            System.out.println("Pila llena");
        }
    }

    Verdura eliminar() {
        Verdura elem = null;
        if (!esvacia()) {
            elem = v[tope];
            tope--;
        } else {
            System.out.println("La pila vacia");
        }
        return (elem);
    }

    /*void mostrar() {
        Verdura elem;
        if (esvacia()) {
            System.out.println("Pila vacia");
        } else {
            System.out.println("\n Strings de la Pila ");
            PilaV aux = new PilaV();
            while (!esvacia()) {
                elem = eliminar();
                aux.adicionar(elem);
                System.out.println(elem);//  este metodo esta vinculado con la clase Alumno
            }
            while (!aux.esvacia()) {
                elem = aux.eliminar();
                adicionar(elem);
            }
        }
    }*/
    void mostrar ()
    {
	Verdura elem;
	if (esvacia ())
	    System.out.println ("Pila vacia");
	else
	{
	    System.out.println ("\n Verduras de la Pila ");
	    PilaV aux = new PilaV ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		elem.mostrarv();
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();
		adicionar (elem);
	    }
	}
    }
    void vaciar(PilaV a) {
        while (!a.esvacia()) {
            adicionar(a.eliminar());
        }

    }
}

