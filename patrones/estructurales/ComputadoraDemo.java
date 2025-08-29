// Clases del subsistema
class CPU {
    public void encender() {
        System.out.println("CPU iniciando...");
    }
    
    public void apagar() {
        System.out.println("CPU apagando...");
    }
    
    public void procesar() {
        System.out.println("CPU procesando datos");
    }
}

class Memoria {
    public void cargar() {
        System.out.println("Cargando datos en memoria RAM");
    }
    
    public void liberar() {
        System.out.println("Liberando memoria RAM");
    }
}

class DiscoData {
    public void leer() {
        System.out.println("Leyendo datos del disco duro");
    }
    
    public void escribir() {
        System.out.println("Escribiendo datos en el disco duro");
    }
}

class TarjetaGrafica {
    public void inicializar() {
        System.out.println("Inicializando tarjeta gráfica");
    }
    
    public void renderizar() {
        System.out.println("Renderizando gráficos");
    }
}

// Facade - ESTA es la clase que implementa el patrón
class ComputadoraFacade {
    private CPU cpu;
    private Memoria memoria;
    private DiscoData disco;
    private TarjetaGrafica grafica;
    
    public ComputadoraFacade() {
        this.cpu = new CPU();
        this.memoria = new Memoria();
        this.disco = new DiscoData();
        this.grafica = new TarjetaGrafica();
    }
    
    public void encenderComputadora() {
        System.out.println("=== Encendiendo computadora ===");
        cpu.encender();
        memoria.cargar();
        disco.leer();
        grafica.inicializar();
        System.out.println("=== Computadora lista para usar ===");
    }
    
    public void ejecutarPrograma() {
        System.out.println("=== Ejecutando programa ===");
        cpu.procesar();
        grafica.renderizar();
        disco.escribir();
        System.out.println("=== Programa ejecutado exitosamente ===");
    }
    
    public void apagarComputadora() {
        System.out.println("=== Apagando computadora ===");
        memoria.liberar();
        cpu.apagar();
        System.out.println("=== Computadora apagada ===");
    }
}

// Clase principal para ejecutar - NOMBRE DIFERENTE
public class ComputadoraDemo {
    public static void main(String[] args) {
        ComputadoraFacade computadora = new ComputadoraFacade();
        computadora.encenderComputadora();
        System.out.println();
        computadora.ejecutarPrograma();
        System.out.println();
        computadora.apagarComputadora();
    }
}