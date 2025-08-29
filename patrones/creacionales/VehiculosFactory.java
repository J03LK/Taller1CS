// Interfaz base
interface Vehiculo {
    String acelerar();
    String frenar();
}

// Implementaciones concretas
class Carro implements Vehiculo {
    @Override
    public String acelerar() {
        return "El carro acelera con motor de gasolina";
    }
    
    @Override
    public String frenar() {
        return "El carro frena con frenos de disco";
    }
}

class Motocicleta implements Vehiculo {
    @Override
    public String acelerar() {
        return "La motocicleta acelera rápidamente";
    }
    
    @Override
    public String frenar() {
        return "La motocicleta frena con frenos ABS";
    }
}

class Bicicleta implements Vehiculo {
    @Override
    public String acelerar() {
        return "La bicicleta acelera con pedaleo";
    }
    
    @Override
    public String frenar() {
        return "La bicicleta frena con frenos de mano";
    }
}

// Factory
class VehiculoFactory {
    public Vehiculo crearVehiculo(String tipoVehiculo) {
        switch (tipoVehiculo.toLowerCase()) {
            case "carro":
                return new Carro();
            case "motocicleta":
                return new Motocicleta();
            case "bicicleta":
                return new Bicicleta();
            default:
                throw new IllegalArgumentException("Tipo de vehículo desconocido");
        }
    }
}

// Clase principal
public class VehiculosFactory {
    public static void main(String[] args) {
        VehiculoFactory factory = new VehiculoFactory();
        
        Vehiculo carro = factory.crearVehiculo("carro");
        Vehiculo moto = factory.crearVehiculo("motocicleta");
        Vehiculo bici = factory.crearVehiculo("bicicleta");
        
        System.out.println(carro.acelerar());
        System.out.println(moto.frenar());
        System.out.println(bici.acelerar());
    }
}