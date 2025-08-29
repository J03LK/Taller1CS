// Interfaz base
interface InstrumentoMusical {
    String tocar();
    String afinar();
}

// Implementaciones concretas
class Piano implements InstrumentoMusical {
    @Override
    public String tocar() {
        return "♪ Tocando melodía en el piano ♪";
    }
    
    @Override
    public String afinar() {
        return "Afinando las cuerdas del piano";
    }
}

class Guitarra implements InstrumentoMusical {
    @Override
    public String tocar() {
        return "♪ Rasgueo de guitarra ♪";
    }
    
    @Override
    public String afinar() {
        return "Afinando las 6 cuerdas de la guitarra";
    }
}

class Violin implements InstrumentoMusical {
    @Override
    public String tocar() {
        return "♪ Melodía suave de violín ♪";
    }
    
    @Override
    public String afinar() {
        return "Afinando las cuerdas del violín con las clavijas";
    }
}

// Factory
class InstrumentoFactory {
    public InstrumentoMusical crearInstrumento(String tipoInstrumento) {
        switch (tipoInstrumento.toLowerCase()) {
            case "piano":
                return new Piano();
            case "guitarra":
                return new Guitarra();
            case "violin":
                return new Violin();
            default:
                throw new IllegalArgumentException("Tipo de instrumento desconocido");
        }
    }
}

// Clase principal
public class InstrumentosFactory {
    public static void main(String[] args) {
        InstrumentoFactory factory = new InstrumentoFactory();
        
        InstrumentoMusical piano = factory.crearInstrumento("piano");
        InstrumentoMusical guitarra = factory.crearInstrumento("guitarra");
        InstrumentoMusical violin = factory.crearInstrumento("violin");
        
        System.out.println(piano.tocar());
        System.out.println(guitarra.afinar());
        System.out.println(violin.tocar());
    }
}