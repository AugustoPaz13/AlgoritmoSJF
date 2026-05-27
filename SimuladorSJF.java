import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class SimuladorSJF {
    public static void main(String[] args) {

        int cantidadCorridas = 3;
        int procesosPorCorrida = 5;

        for (int i = 1; i <= cantidadCorridas; i++) {
            System.out.println("=========================================================================");
            System.out.println("                      CORRIDA N° " + i);
            System.out.println("=========================================================================");
            ejecutarSimulacion(procesosPorCorrida);
            System.out.println("\n");
        }
    }

    private static void ejecutarSimulacion(int cantidadProcesos) {
        // 1. Simular procesos con tiempos randómicos que se registren en una tabla
        List<Proceso> tablaProcesos = generarProcesosRandom(cantidadProcesos);

        System.out.println("1) Tabla de procesos generados (Orden de llegada):");
        mostrarProcesos(tablaProcesos);

        // 2. Tomando los datos de esa tabla ejecute de acuerdo al algoritmo Short Job First
        tablaProcesos.sort(Comparator.comparingInt(Proceso::getTiempoEjecucion));

        // 3. Calcular las métricas correspondientes basado en el nuevo orden
        calcularMetricas(tablaProcesos);

        System.out.println("\n2) Procesos ordenados por algoritmo SJF y métricas calculadas:");
        mostrarProcesos(tablaProcesos);
        
        // 4. Mostrar promedios de la corrida
        mostrarPromedios(tablaProcesos);
    }

    private static List<Proceso> generarProcesosRandom(int cantidad) {
        List<Proceso> procesos = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= cantidad; i++) {
            // Generamos un tiempo de ejecución (burst time) aleatorio entre 1 y 20
            int tiempoEjecucion = random.nextInt(20) + 1;
            procesos.add(new Proceso("P" + i, tiempoEjecucion));
        }
        return procesos;
    }

    private static void calcularMetricas(List<Proceso> procesos) {
        int tiempoActualizador = 0; // Lleva la cuenta del tiempo que va pasando en la CPU

        for (Proceso p : procesos) {
            // El tiempo de espera es el momento en que la CPU se liberó para este proceso
            p.setTiempoEspera(tiempoActualizador);
            
            // Avanzamos el "reloj" de la CPU simulando que se ejecutó el proceso
            tiempoActualizador += p.getTiempoEjecucion();
            
            // El tiempo de retorno es Espera + Ejecución
            p.setTiempoRetorno(p.getTiempoEspera() + p.getTiempoEjecucion());
        }
    }

    private static void mostrarProcesos(List<Proceso> procesos) {
        System.out.printf("%-10s %-20s %-20s %-20s\n", "Proceso", "T. Ejecución (Burst)", "T. Espera (Wait)", "T. Retorno (Turnaround)");
        System.out.println("---------------------------------------------------------------------------------");
        for (Proceso p : procesos) {
            System.out.printf("%-10s %-20d %-20d %-20d\n",
                    p.getId(), p.getTiempoEjecucion(), p.getTiempoEspera(), p.getTiempoRetorno());
        }
    }

    private static void mostrarPromedios(List<Proceso> procesos) {
        double sumaEspera = 0;
        double sumaRetorno = 0;

        for (Proceso p : procesos) {
            sumaEspera += p.getTiempoEspera();
            sumaRetorno += p.getTiempoRetorno();
        }

        double promedioEspera = sumaEspera / procesos.size();
        double promedioRetorno = sumaRetorno / procesos.size();

        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("MÉTRICAS GLOBALES DE LA CORRIDA -> Promedio Espera: %.2f | Promedio Retorno: %.2f\n", 
                promedioEspera, promedioRetorno);
    }
}


        

            

            
                
                