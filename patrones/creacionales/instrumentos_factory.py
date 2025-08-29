class InstrumentoMusical:
    def tocar(self):
        pass
    
    def afinar(self):
        pass

class Piano:
    def tocar(self):
        return "♪ Tocando melodía en el piano ♪"
    
    def afinar(self):
        return "Afinando las cuerdas del piano"

class Guitarra:
    def tocar(self):
        return "♪ Rasgueo de guitarra ♪"
    
    def afinar(self):
        return "Afinando las 6 cuerdas de la guitarra"

class Violin:
    def tocar(self):
        return "♪ Melodía suave de violín ♪"
    
    def afinar(self):
        return "Afinando las cuerdas del violín con las clavijas"

class InstrumentoFactory:
    def crear_instrumento(self, tipo_instrumento):
        if tipo_instrumento == "piano":
            return Piano()
        elif tipo_instrumento == "guitarra":
            return Guitarra()
        elif tipo_instrumento == "violin":
            return Violin()
        else:
            raise ValueError("Tipo de instrumento desconocido")

# Uso del factory
factory = InstrumentoFactory()

piano = factory.crear_instrumento("piano")
guitarra = factory.crear_instrumento("guitarra")
violin = factory.crear_instrumento("violin")

print(piano.tocar())
print(guitarra.afinar())
print(violin.tocar())