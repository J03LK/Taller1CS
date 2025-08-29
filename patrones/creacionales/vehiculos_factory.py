class Vehiculo:
    def acelerar(self):
        pass
    
    def frenar(self):
        pass

class Carro:
    def acelerar(self):
        return "El carro acelera con motor de gasolina"
    
    def frenar(self):
        return "El carro frena con frenos de disco"

class Motocicleta:
    def acelerar(self):
        return "La motocicleta acelera rápidamente"
    
    def frenar(self):
        return "La motocicleta frena con frenos ABS"

class Bicicleta:
    def acelerar(self):
        return "La bicicleta acelera con pedaleo"
    
    def frenar(self):
        return "La bicicleta frena con frenos de mano"

class VehiculoFactory:
    def crear_vehiculo(self, tipo_vehiculo):
        if tipo_vehiculo == "carro":
            return Carro()
        elif tipo_vehiculo == "motocicleta":
            return Motocicleta()
        elif tipo_vehiculo == "bicicleta":
            return Bicicleta()
        else:
            raise ValueError("Tipo de vehículo desconocido")

# Uso del factory
factory = VehiculoFactory()

carro = factory.crear_vehiculo("carro")
moto = factory.crear_vehiculo("motocicleta")
bici = factory.crear_vehiculo("bicicleta")

print(carro.acelerar())
print(moto.frenar())
print(bici.acelerar())