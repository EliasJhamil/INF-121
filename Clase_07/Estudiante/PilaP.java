public class PilaP {
    private int max=50;
    private Proyectos v[]=new Proyectos[max+1];
    private int tope;
    
    PilaP(){
        tope=0;
    }
    boolean esvacia()
    {
        if(tope==0)
            return true;
        return false;
    }
    boolean esllena ()
    {
	if (tope == max)
	    return (true);
	return (false);
    }
    int nroelem ()
    {
	return (tope);
    }
    void adicionar (Proyectos elem)
    {
	if (!esllena ())
	{
	    tope++;
	    v [tope] = elem;
	}
	else
	    System.out.println ("Pila llena");
    }
    Proyectos eliminar ()
    {
	Proyectos elem = null;
	if (!esvacia ())
	{
	    elem = v [tope];
	    tope--;
	}
	else
	    System.out.println ("Pila vacia");
	return (elem);
    }
    void mostrar ()
    {
	Proyectos elem;
	if (esvacia ())
	    System.out.println ("Pila vacia");
	else
	{
	    System.out.println ("\n Proyectoss de la Pila ");
	    PilaP aux = new PilaP ();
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
    void vaciar (PilaP a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());
	
    }     
      
    
}