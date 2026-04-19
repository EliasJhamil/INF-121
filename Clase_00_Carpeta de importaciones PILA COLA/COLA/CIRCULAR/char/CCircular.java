public class CCircular {
    private 
    int max=50;
    char v[] = new char[max+1];
    int ini,fin;

	
    public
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


    void adicionar (char elem)
    {
	if (!esllena ())
	{

	    fin = (fin + 1) % max;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola circular llena");
    }


    char eliminar ()
    {
	char elem = ' ' ;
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
	char elem;
	if (esvacia ())
	    System.out.println ("Cola vacia xxx");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    CCircular aux = new CCircular ();
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		System.out.print (" " + elem);
	    }
	    while (!aux.esvacia ())
	    {
		elem = aux.eliminar ();

		adicionar (elem);
	    }
	}
    }


    void llenar (int n)
    {
	int i;
	for (i = 1 ; i <= n ; i++)
	    adicionar (Leer.datoInt ());
    }


 /*   char maximo ()  // segn tengo entendido, este metodo es netamente para enteros 
    {
	char m = ' ', elem;
	CCircular aux = new CCircular ();
	if (esvacia ())
	    System.out.println ("\nCola Simple vacia");
	else
	{
	    m = eliminar ();
	    aux.adicionar (m);
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		if (m < elem)
		    m = elem;

	    }
	    while (!aux.esvacia ())
		adicionar (aux.eliminar ());

	}
	return (m);
    }
 
// este metodo igualmente es para enteros no para cadenas o char
    int minimo ()
    {
	int m = 0, elem;
	CCircular aux = new CCircular ();
	if (esvacia ())
	    System.out.println ("\nColaSimple vacia");
	else
	{
	    m = eliminar ();
	    aux.adicionar (m);
	    while (!esvacia ())
	    {
		elem = eliminar ();
		aux.adicionar (elem);
		if (m > elem)
		    m = elem;

	    }
	    while (!aux.esvacia ())
		adicionar (aux.eliminar ());

	}
	return (m);
    }*/
//++++++++++++

    void ordenar ()
    {
	CCircular a = new CCircular ();
	CCircular b = new CCircular ();
	char m, elem;
	while (!esvacia ())
	{
	    m = eliminar ();

	    while (!esvacia ())
	    {
		elem = eliminar ();
		if (m > elem)
		{
		    a.adicionar (m);
		    m = elem;
		}
		else
		    a.adicionar (elem);
	    }
	    b.adicionar (m);
	    while (!a.esvacia ())
		adicionar (a.eliminar ());

	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }


    void invertir ()
    {
	CCircular a = new CCircular ();
	CCircular b = new CCircular ();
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


    void vaciar (CCircular a)
    {
	while (!a.esvacia ())
	    adicionar (a.eliminar ());

    }

    
}
