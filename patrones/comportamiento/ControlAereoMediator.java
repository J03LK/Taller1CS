import java.util.*;

// Interfaz del mediador
abstract class ControlTraficos {
    public abstract void solicitarPermiso(Avion avion, String solicitud);
    public abstract void registrarAvion(Avion avion);
}

// Mediador concreto
class TorreControl extends ControlTraficos {
    private List<Avion> aviones;
    private boolean pistaOcupada;
    
    public TorreControl() {
        this.aviones = new ArrayList<>();
        this.pistaOcupada = false;
    }
    
    @Override
    public void registrarAvion(Avion avion) {
        aviones.add(avion);
        System.out.println("Avión " + avion.getIdentificador() + " registrado en torre de control");
    }
    
    @Override
    public void solicitarPermiso(Avion avion, String solicitud) {
        switch (solicitud) {
            case "aterrizar":
                if (!pistaOcupada) {
                    pistaOcupada = true;
                    avion.recibirRespuesta("Permiso concedido para aterrizar. Pista libre.");
                    // Notificar a otros aviones
                    for (Avion otroAvion : aviones) {
                        if (!otroAvion.equals(avion)) {
                            otroAvion.recibirNotificacion("Pista ocupada por " + avion.getIdentificador());
                        }
                    }
                } else {
                    avion.recibirRespuesta("Permiso denegado. Pista ocupada. Mantenga patrón de espera.");
                }
                break;
                
            case "despegar":
                if (!pistaOcupada) {
                    pistaOcupada = true;
                    avion.recibirRespuesta("Permiso concedido para despegar. Viento favorable.");
                } else {
                    avion.recibirRespuesta("Espere. Pista ocupada.");
                }
                break;
                
            case "liberar_pista":
                pistaOcupada = false;
                avion.recibirRespuesta("Pista liberada correctamente");
                // Notificar que la pista está libre
                for (Avion otroAvion : aviones) {
                    if (!otroAvion.equals(avion)) {
                        otroAvion.recibirNotificacion("Pista disponible");
                    }
                }
                break;
        }
    }
}

// Clase participante
class Avion {
    private String identificador;
    private ControlTraficos torreControl;
    
    public Avion(String identificador, ControlTraficos torreControl) {
        this.identificador = identificador;
        this.torreControl = torreControl;
        this.torreControl.registrarAvion(this);
    }
    
    public void solicitarAterrizaje() {
        System.out.println(identificador + " solicita: Permiso para aterrizar");
        torreControl.solicitarPermiso(this, "aterrizar");
    }
    
    public void solicitarDespegue() {
        System.out.println(identificador + " solicita: Permiso para despegar");
        torreControl.solicitarPermiso(this, "despegar");
    }
    
    public void liberarPista() {
        System.out.println(identificador + " informa: Liberando pista");
        torreControl.solicitarPermiso(this, "liberar_pista");
    }
    
    public void recibirRespuesta(String respuesta) {
        System.out.println(identificador + " recibe de Torre: " + respuesta);
    }
    
    public void recibirNotificacion(String notificacion) {
        System.out.println(identificador + " notificado: " + notificacion);
    }
    
    public String getIdentificador() {
        return identificador;
    }
}

// Clase principal
public class ControlAereoMediator {
    public static void main(String[] args) {
        TorreControl torre = new TorreControl();
        Avion avion1 = new Avion("Flight AA123", torre);
        Avion avion2 = new Avion("Flight UA456", torre);
        Avion avion3 = new Avion("Flight DL789", torre);
        
        System.out.println("\n--- Simulación de tráfico aéreo ---");
        avion1.solicitarAterrizaje();
        System.out.println();
        avion2.solicitarAterrizaje();
        System.out.println();
        avion1.liberarPista();
        System.out.println();
        avion2.solicitarAterrizaje();
        System.out.println();
        avion3.solicitarDespegue();
    }
}