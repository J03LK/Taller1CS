from abc import ABC, abstractmethod

class ControlTraficos(ABC):
    @abstractmethod
    def solicitar_permiso(self, avion, solicitud):
        pass
    
    @abstractmethod
    def registrar_avion(self, avion):
        pass

class TorreControl(ControlTraficos):
    def __init__(self):
        self.aviones = []
        self.pista_ocupada = False
        
    def registrar_avion(self, avion):
        self.aviones.append(avion)
        print(f"Avión {avion.identificador} registrado en torre de control")
        
    def solicitar_permiso(self, avion, solicitud):
        if solicitud == "aterrizar":
            if not self.pista_ocupada:
                self.pista_ocupada = True
                avion.recibir_respuesta(f"Permiso concedido para aterrizar. Pista libre.")
                # Notificar a otros aviones en espera
                for otro_avion in self.aviones:
                    if otro_avion != avion:
                        otro_avion.recibir_notificacion(f"Pista ocupada por {avion.identificador}")
            else:
                avion.recibir_respuesta("Permiso denegado. Pista ocupada. Mantenga patrón de espera.")
                
        elif solicitud == "despegar":
            if not self.pista_ocupada:
                self.pista_ocupada = True
                avion.recibir_respuesta("Permiso concedido para despegar. Viento favorable.")
            else:
                avion.recibir_respuesta("Espere. Pista ocupada.")
                
        elif solicitud == "liberar_pista":
            self.pista_ocupada = False
            avion.recibir_respuesta("Pista liberada correctamente")
            # Notificar a otros aviones que la pista está libre
            for otro_avion in self.aviones:
                if otro_avion != avion:
                    otro_avion.recibir_notificacion("Pista disponible")

class Avion:
    def __init__(self, identificador, torre_control):
        self.identificador = identificador
        self.torre_control = torre_control
        self.torre_control.registrar_avion(self)
        
    def solicitar_aterrizaje(self):
        print(f"{self.identificador} solicita: Permiso para aterrizar")
        self.torre_control.solicitar_permiso(self, "aterrizar")
    
    def solicitar_despegue(self):
        print(f"{self.identificador} solicita: Permiso para despegar")
        self.torre_control.solicitar_permiso(self, "despegar")
        
    def liberar_pista(self):
        print(f"{self.identificador} informa: Liberando pista")
        self.torre_control.solicitar_permiso(self, "liberar_pista")
    
    def recibir_respuesta(self, respuesta):
        print(f"{self.identificador} recibe de Torre: {respuesta}")
        
    def recibir_notificacion(self, notificacion):
        print(f"{self.identificador} notificado: {notificacion}")

# Uso del mediator
torre = TorreControl()
avion1 = Avion("Flight AA123", torre)
avion2 = Avion("Flight UA456", torre)
avion3 = Avion("Flight DL789", torre)

print("\n--- Simulación de tráfico aéreo ---")
avion1.solicitar_aterrizaje()
print()
avion2.solicitar_aterrizaje()
print()
avion1.liberar_pista()
print()
avion2.solicitar_aterrizaje()
print()
avion3.solicitar_despegue()