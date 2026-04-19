public class CCircularP {
    private int max=50;
	private int ini,fin;
    private Producto v[]=new Producto[max+1];
	CCircularP ()
    {
		ini=fin=0;
    }


    int nroelem ()
    {
	return ((max + fin - ini) % max);
    }


    boolean esvacia ()
    {
	if (nroelem () == 0)
	    return (true);
	return (false);
    }


    boolean esllena ()
    {
	if (nroelem () == max - 1)
	    return (true);
	return (false);
    }


    
    void adicionar (Producto elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
    }


    Producto eliminar ()
    {
		Producto elem = null;
		if (!esvacia ())
		{
			ini = (ini + 1) % max;
			elem = v [ini];
			if (nroelem () == 0)
			ini = fin = 0;
		}
		else
			System.out.println ("Cola circular vacia");
		return (elem);
	}


    void mostrar ()
    {
	Producto elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CCircularP aux = new CCircularP ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		elem.print();

        
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();

		adicionar (elem);
	    }
	}
    }



    void invertir ()
    {
	CCircularP a = new CCircularP ();
	CCircularP b = new CCircularP ();
	while (!esvacia ())
	{
	    while (nroelem () != 1)
		a.adicionar (eliminar ());
	    b.adicionar (eliminar ());
	    while (!a.esvacia ())
		adicionar (a.eliminar ());
	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }


    void vaciar (CCircularP a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }
}

    

