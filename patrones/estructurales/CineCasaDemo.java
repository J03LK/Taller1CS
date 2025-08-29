// Clases del subsistema
class Proyector {
    public void encender() {
        System.out.println("Proyector encendido");
    }
    
    public void apagar() {
        System.out.println("Proyector apagado");
    }
    
    public void configurarResolucion() {
        System.out.println("Resolución configurada a 4K");
    }
}

class SistemaAudio {
    public void encender() {
        System.out.println("Sistema de audio encendido");
    }
    
    public void apagar() {
        System.out.println("Sistema de audio apagado");
    }
    
    public void configurarVolumen() {
        System.out.println("Volumen configurado para cine");
    }
}

class ReproductorBluRay {
    public void encender() {
        System.out.println("Reproductor Blu-ray encendido");
    }
    
    public void apagar() {
        System.out.println("Reproductor Blu-ray apagado");
    }
    
    public void reproducirPelicula() {
        System.out.println("Reproduciendo película...");
    }
}

class Luces {
    public void atenuar() {
        System.out.println("Luces atenuadas para ambiente de cine");
    }
    
    public void encenderNormal() {
        System.out.println("Luces encendidas normalmente");
    }
}

// Facade - ESTA es la clase principal del patrón
class CineCasaFacade {
    private Proyector proyector;
    private SistemaAudio audio;
    private ReproductorBluRay reproductor;
    private Luces luces;
    
    public CineCasaFacade() {
        this.proyector = new Proyector();
        this.audio = new SistemaAudio();
        this.reproductor = new ReproductorBluRay();
        this.luces = new Luces();
    }
    
    public void iniciarPelicula() {
        System.out.println("=== Iniciando experiencia de cine ===");
        luces.atenuar();
        proyector.encender();
        proyector.configurarResolucion();
        audio.encender();
        audio.configurarVolumen();
        reproductor.encender();
        reproductor.reproducirPelicula();
        System.out.println("=== ¡Disfruta la película! ===");
    }
    
    public void terminarPelicula() {
        System.out.println("=== Terminando experiencia de cine ===");
        reproductor.apagar();
        audio.apagar();
        proyector.apagar();
        luces.encenderNormal();
        System.out.println("=== Sistema apagado ===");
    }
}

// Clase principal para ejecutar - NOMBRE DIFERENTE
public class CineCasaDemo {
    public static void main(String[] args) {
        CineCasaFacade cine = new CineCasaFacade();
        cine.iniciarPelicula();
        System.out.println("\n--- 2 horas después ---\n");
        cine.terminarPelicula();
    }
}