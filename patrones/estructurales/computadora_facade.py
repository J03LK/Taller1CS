class CPU:
    def encender(self):
        print("CPU iniciando...")
    
    def apagar(self):
        print("CPU apagando...")
    
    def procesar(self):
        print("CPU procesando datos")

class Memoria:
    def cargar(self):
        print("Cargando datos en memoria RAM")
    
    def liberar(self):
        print("Liberando memoria RAM")

class DiscoData:
    def leer(self):
        print("Leyendo datos del disco duro")
    
    def escribir(self):
        print("Escribiendo datos en el disco duro")

class TarjetaGrafica:
    def inicializar(self):
        print("Inicializando tarjeta gráfica")
    
    def renderizar(self):
        print("Renderizando gráficos")

class ComputadoraFacade:
    def __init__(self):
        self.cpu = CPU()
        self.memoria = Memoria()
        self.disco = DiscoData()
        self.grafica = TarjetaGrafica()
    
    def encender_computadora(self):
        print("Encendiendo computadora")
        self.cpu.encender()
        self.memoria.cargar()
        self.disco.leer()
        self.grafica.inicializar()
        print("Computadora lista para usar")
    
    def ejecutar_programa(self):
        print("Ejecutando programa")
        self.cpu.procesar()
        self.grafica.renderizar()
        self.disco.escribir()
        print("Programa ejecutado exitosamente")
    
    def apagar_computadora(self):
        print("Apagando computadora")
        self.memoria.liberar()
        self.cpu.apagar()
        print("Computadora apagada")

# Uso del facade
computadora = ComputadoraFacade()
computadora.encender_computadora()
print()
computadora.ejecutar_programa()
print()
computadora.apagar_computadora()