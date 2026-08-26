# Programacion Orientada A Objetos
- Modulo 1
- Ejercicio 3 (Consigna): Control de Límites Internos (Contador)
  Objetivo de aprendizaje: Proteger la coherencia de los datos internos mediante reglas de negocio dentro de los métodos.

Consigna:

Defina la clase Contador con un atributo entero valor.

Declare dos constructores: uno por defecto (que inicialice el valor en 0) y uno parametrizado que reciba un valor inicial.

Proporcione los métodos:

incrementar(): Suma 1 a valor.

decrementar(): Resta 1 a valor, garantizando que este no adquiera valores negativos (si llega a cero, permanece en cero).

resetear(): Restablece el atributo valor a 0.

getValor(): Retorna el valor entero actual.

# Logica y Funcionamiento del Programa
    Para resolver este ejercicio sobre el control de límites, el código se estructuró en dos clases:

Contador.java: Define el molde del objeto y aplica sobrecarga de constructores (uno por defecto que inicializa en 0, y otro parametrizado para recibir un valor). La clase protege la coherencia de sus datos mediante reglas de negocio; específicamente en el método decrementar(), donde una estructura condicional (if) evita que el valor descienda a números negativos. Su estado se expone únicamente a través del método de retorno getValor().

Main.java: Contiene la ejecución principal. Se instancian dos objetos distintos para probar ambos constructores. Se simulan operaciones de incremento, decremento y reseteo, forzando intencionalmente un decremento por debajo de cero para demostrar que la regla de negocio funciona y el contador no adopta valores negativos.

# Captura de Ejecucion por Consola
![Contador.png](Contador.png)