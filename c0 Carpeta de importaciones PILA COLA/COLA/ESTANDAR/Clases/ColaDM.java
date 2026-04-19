public class ColaDM {
    private
    int max=70;
    D_M v[]=new D_M[max+1];
    int ini,fin;

    public
    boolean esvacia ()
    {
	if (ini == 0 && fin == 0)
	    return (true);
	return (false);
    }


    boolean esllena ()
    {
	if (fin == max)
	    return (true);
	return (false);
    }


    int nroelem ()
    {
	return (fin - ini);
    }


    void adicionar (D_M elem)
    {
	if (!esllena ())
	{
	    fin++;
	    v [fin] = elem;
	}
	else
	    System.out.println ("Cola Simple llena");
    }


    D_M eliminar ()
    {
	D_M elem= new D_M();
	if (!esvacia ())
	{
	    ini++;
	    elem = v [ini];
	    if (ini == fin)
		ini = fin = 0;
	}
	else
	    System.out.println ("Cola Simple vacia");
	return (elem);
    }


    void mostrar ()
    {
	D_M elem;
	if (esvacia ())
	    System.out.println ("Cola vacia");
	else
	{
	    System.out.println ("\n Datos de la Cola ");
	    ColaDM aux = new ColaDM ();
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


    void llenar (int n)
    {
	int i;
	for (i = 1 ; i <= n ; i++){
		D_M z = new D_M();         //aqui se suponen que lees xd
        z.print();
        adicionar(z);}
    }



    void invertir ()
    {
	ColaDM a = new ColaDM ();
	ColaDM b = new ColaDM ();
	while (!esvacia ())
	{
	    while (nroelem () != 1)
		a.adicionar (eliminar ());
	    b.adicionar (eliminar());
	    while (!a.esvacia ())
		adicionar (a.eliminar ());
	}
	while (!b.esvacia ())
	    adicionar (b.eliminar ());

    }

    
    void vaciar (ColaDM a)
    {
	while (!a.esvacia ())
	    adicionar(a.eliminar ());

    }
    
}
