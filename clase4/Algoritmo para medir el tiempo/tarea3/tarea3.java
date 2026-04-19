import java.util.Random;
public class tarea3 {
    public static void main(String[] args){
        long tiempoInicio, tiempoFin, tiempoTotal;
        tiempoInicio = System.currentTimeMillis();

        int n=10,c=0;
        int[] v= new int[n];
        
        for(int i=0; i<n;i++)
        {
            v[i]=(int)(Math.random()*10);//instaura un ramdom del 1 al 10
            if(v[i]<5)
            {
                c=c+1;
            }
        }
        System.out.println("El numero menores a 5 son>> "+c);




        tiempoFin = System.currentTimeMillis();
        tiempoTotal = tiempoFin - tiempoInicio;
        System.out.println("Tiempo de proceso: "+tiempoTotal);
    
}
}
