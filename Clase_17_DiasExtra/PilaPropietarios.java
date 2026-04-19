public class PilaPropietarios {
    private 
    int max=30;
    Propietario v[]= new Propietario[max+1];
    int tope;

    public
    PilaPropietarios()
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

    void adicionar(Propietario elem) { //el adicionar va a devolver al vector original
        if (!esllena()) {
            tope++;
            v[tope] = elem;
        } else {
            System.out.println("Pila llena");
        }
    }

    Propietario eliminar() {
        Propietario elem = null;
        if (!esvacia()) {
            elem = v[tope];
            tope--;
        } else {
            System.out.println("La pila vacia");
        }
        return (elem);
    }

    /*void mostrar() {
        Propietario elem;
        if (esvacia()) {
            System.out.println("Pila vacia");
        } else {
            System.out.println("\n Strings de la Pila ");
            PilaPropietarios
             aux = new PilaPropietarios
            ();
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
	Propietario elem;
	if (esvacia ())
	    System.out.println ("Pila vacia");
	else
	{
	    System.out.println ("\n Propietarios de la Pila ");
	    PilaPropietarios
         aux = new PilaPropietarios
         ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		elem.mostrar();
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();
		adicionar (elem);
	    }
	}
    }
    void vaciar(PilaPropietarios a) {
        while (!a.esvacia()) {
            adicionar(a.eliminar());
        }

    }
}


    

