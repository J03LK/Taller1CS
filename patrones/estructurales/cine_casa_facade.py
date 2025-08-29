class Proyector:
    def encender(self):
        print("Proyector encendido")
    
    def apagar(self):
        print("Proyector apagado")
    
    def configurar_resolucion(self):
        print("Resolución configurada a 4K")

class SistemaAudio:
    def encender(self):
        print("Sistema de audio encendido")
    
    def apagar(self):
        print("Sistema de audio apagado")
    
    def configurar_volumen(self):
        print("Volumen configurado para cine")

class ReproductorBluRay:
    def encender(self):
        print("Reproductor Blu-ray encendido")
    
    def apagar(self):
        print("Reproductor Blu-ray apagado")
    
    def reproducir_pelicula(self):
        print("Reproduciendo película...")

class Luces:
    def atenuar(self):
        print("Luces atenuadas para ambiente de cine")
    
    def encender_normal(self):
        print("Luces encendidas normalmente")

class CineCasaFacade:
    def __init__(self):
        self.proyector = Proyector()
        self.audio = SistemaAudio()
        self.reproductor = ReproductorBluRay()
        self.luces = Luces()
    
    def iniciar_pelicula(self):
        print("Iniciando experiencia de cine")
        self.luces.atenuar()
        self.proyector.encender()
        self.proyector.configurar_resolucion()
        self.audio.encender()
        self.audio.configurar_volumen()
        self.reproductor.encender()
        self.reproductor.reproducir_pelicula()
        print("¡Disfruta la película!")
    
    def terminar_pelicula(self):
        print("Terminando experiencia de cine")
        self.reproductor.apagar()
        self.audio.apagar()
        self.proyector.apagar()
        self.luces.encender_normal()
        print("Sistema apagado")

# Uso del facade
cine = CineCasaFacade()
cine.iniciar_pelicula()
print("\n--- 2 horas después ---\n")
cine.terminar_pelicula()