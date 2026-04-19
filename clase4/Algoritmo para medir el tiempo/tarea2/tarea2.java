import java.util.Random;
public class tarea2 {
    public static void main(String[] args){
        long tiempoInicio, tiempoFin, tiempoTotal;
        tiempoInicio = System.currentTimeMillis();
        int n=10,c=0;
        int[] v= new int[n];
        v[1]=(int)(Math.random()*10);
        for(int i=2; i<n;i++)
        {
            v[i]=(int)(Math.random()*10);//instaura un ramdom del 1 al 10
            if(v[1]==v[i])
            {
                c=c+1;
            }
        }
        System.out.println("El numero de veces que se repite es >> "+c);




        tiempoFin = System.currentTimeMillis();
        tiempoTotal = tiempoFin - tiempoInicio;
        System.out.println("Tiempo de proceso: "+tiempoTotal);
    
}
}
