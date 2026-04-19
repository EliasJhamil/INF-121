
public class tiempo {
    public static void main(String[] args){
        long tiempoInicio, tiempoFin, tiempoTotal;
        tiempoInicio = System.currentTimeMillis();
        int n=1000000;
        int c;
        for(int i=1;i<=n*100;i++){
            c=i*i;
        }
        tiempoFin = System.currentTimeMillis();
        tiempoTotal = tiempoFin - tiempoInicio;
        System.out.println("Tiempo de proceso: "+tiempoTotal);
    }
}