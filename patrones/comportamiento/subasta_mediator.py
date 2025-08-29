from abc import ABC, abstractmethod

class PlataformaSubasta(ABC):
    @abstractmethod
    def realizar_oferta(self, postor, cantidad):
        pass
    
    @abstractmethod
    def registrar_postor(self, postor):
        pass

class SalaSubasta(PlataformaSubasta):
    def __init__(self, producto, precio_inicial):
        self.producto = producto
        self.precio_actual = precio_inicial
        self.postores = []
        self.postor_ganador = None
        
    def registrar_postor(self, postor):
        self.postores.append(postor)
        print(f"Postor {postor.nombre} se ha unido a la subasta de {self.producto}")
        
    def realizar_oferta(self, postor, cantidad):
        if cantidad > self.precio_actual:
            precio_anterior = self.precio_actual
            self.precio_actual = cantidad
            self.postor_ganador = postor
            
            postor.recibir_confirmacion(f"¡Oferta aceptada! Nuevo precio: ${cantidad}")
            
            # Notificar a otros postores
            for otro_postor in self.postores:
                if otro_postor != postor:
                    otro_postor.recibir_notificacion(
                        f"{postor.nombre} ha ofertado ${cantidad}. Precio anterior: ${precio_anterior}"
                    )
        else:
            postor.recibir_confirmacion(f"Oferta rechazada. Debe ser mayor a ${self.precio_actual}")
    
    def finalizar_subasta(self):
        if self.postor_ganador:
            print(f"\n🎉 SUBASTA FINALIZADA 🎉")
            print(f"Ganador: {self.postor_ganador.nombre}")
            print(f"Precio final: ${self.precio_actual}")
            print(f"Producto: {self.producto}")
            
            # Notificar a todos los postores
            for postor in self.postores:
                if postor == self.postor_ganador:
                    postor.recibir_resultado("¡FELICIDADES! Has ganado la subasta")
                else:
                    postor.recibir_resultado("Subasta finalizada. No has sido el ganador.")

class Postor:
    def __init__(self, nombre, sala_subasta):
        self.nombre = nombre
        self.sala_subasta = sala_subasta
        self.sala_subasta.registrar_postor(self)
        
    def ofertar(self, cantidad):
        print(f"{self.nombre} oferta: ${cantidad}")
        self.sala_subasta.realizar_oferta(self, cantidad)
    
    def recibir_confirmacion(self, mensaje):
        print(f"{self.nombre} recibe: {mensaje}")
        
    def recibir_notificacion(self, notificacion):
        print(f"{self.nombre} es notificado: {notificacion}")
        
    def recibir_resultado(self, resultado):
        print(f"{self.nombre} - RESULTADO: {resultado}")

# Uso del mediator
subasta = SalaSubasta("Laptop Gaming", 500)
postor1 = Postor("Carlos", subasta)
postor2 = Postor("Ana", subasta)
postor3 = Postor("Miguel", subasta)

print(f"\n--- Iniciando subasta de {subasta.producto} (Precio inicial: ${subasta.precio_actual}) ---")
postor1.ofertar(600)
print()
postor2.ofertar(550)  # Oferta rechazada
print()
postor2.ofertar(700)
print()
postor3.ofertar(750)
print()
postor1.ofertar(800)
print()
subasta.finalizar_subasta()