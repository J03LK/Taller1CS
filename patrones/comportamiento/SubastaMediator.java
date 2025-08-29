import java.util.*;

// Interfaz del mediador
abstract class PlataformaSubasta {
    public abstract void realizarOferta(Postor postor, double cantidad);
    public abstract void registrarPostor(Postor postor);
}

// Mediador concreto
class SalaSubasta extends PlataformaSubasta {
    private String producto;
    private double precioActual;
    private List<Postor> postores;
    private Postor postorGanador;
    
    public SalaSubasta(String producto, double precioInicial) {
        this.producto = producto;
        this.precioActual = precioInicial;
        this.postores = new ArrayList<>();
        this.postorGanador = null;
    }
    
    @Override
    public void registrarPostor(Postor postor) {
        postores.add(postor);
        System.out.println("Postor " + postor.getNombre() + " se ha unido a la subasta de " + producto);
    }
    
    @Override
    public void realizarOferta(Postor postor, double cantidad) {
        if (cantidad > precioActual) {
            double precioAnterior = precioActual;
            precioActual = cantidad;
            postorGanador = postor;
            
            postor.recibirConfirmacion("¡Oferta aceptada! Nuevo precio: $" + cantidad);
            
            // Notificar a otros postores
            for (Postor otroPostor : postores) {
                if (!otroPostor.equals(postor)) {
                    otroPostor.recibirNotificacion(
                        postor.getNombre() + " ha ofertado $" + cantidad + ". Precio anterior: $" + precioAnterior
                    );
                }
            }
        } else {
            postor.recibirConfirmacion("Oferta rechazada. Debe ser mayor a $" + precioActual);
        }
    }
    
    public void finalizarSubasta() {
        if (postorGanador != null) {
            System.out.println("\n🎉 SUBASTA FINALIZADA 🎉");
            System.out.println("Ganador: " + postorGanador.getNombre());
            System.out.println("Precio final: $" + precioActual);
            System.out.println("Producto: " + producto);
            
            // Notificar a todos los postores
            for (Postor postor : postores) {
                if (postor.equals(postorGanador)) {
                    postor.recibirResultado("¡FELICIDADES! Has ganado la subasta");
                } else {
                    postor.recibirResultado("Subasta finalizada. No has sido el ganador.");
                }
            }
        }
    }
    
    public String getProducto() { return producto; }
    public double getPrecioActual() { return precioActual; }
}

// Clase participante
class Postor {
    private String nombre;
    private PlataformaSubasta salaSubasta;
    
    public Postor(String nombre, PlataformaSubasta salaSubasta) {
        this.nombre = nombre;
        this.salaSubasta = salaSubasta;
        this.salaSubasta.registrarPostor(this);
    }
    
    public void ofertar(double cantidad) {
        System.out.println(nombre + " oferta: $" + cantidad);
        salaSubasta.realizarOferta(this, cantidad);
    }
    
    public void recibirConfirmacion(String mensaje) {
        System.out.println(nombre + " recibe: " + mensaje);
    }
    
    public void recibirNotificacion(String notificacion) {
        System.out.println(nombre + " es notificado: " + notificacion);
    }
    
    public void recibirResultado(String resultado) {
        System.out.println(nombre + " - RESULTADO: " + resultado);
    }
    
    public String getNombre() {
        return nombre;
    }
}

// Clase principal
public class SubastaMediator {
    public static void main(String[] args) {
        SalaSubasta subasta = new SalaSubasta("Laptop Gaming", 500);
        Postor postor1 = new Postor("Carlos", subasta);
        Postor postor2 = new Postor("Ana", subasta);
        Postor postor3 = new Postor("Miguel", subasta);
        
        System.out.println("\n--- Iniciando subasta de " + subasta.getProducto() + 
                            " (Precio inicial: $" + subasta.getPrecioActual() + ") ---");
        postor1.ofertar(600);
        System.out.println();
        postor2.ofertar(550);  // Oferta rechazada
        System.out.println();
        postor2.ofertar(700);
        System.out.println();
        postor3.ofertar(750);
        System.out.println();
        postor1.ofertar(800);
        System.out.println();
        subasta.finalizarSubasta();
    }
}