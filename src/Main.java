class Main {
    static void main(String[] args) {
    // Probar el valor del contador por defecto
        Contador contador1 = new Contador();
        System.out.println("---Contador por Defecto:");
        System.out.println("Valor por defecto usando el mètodo get(): "+contador1.getValor());
        //Sumarle 1 al valor por defecto con el metodo incrementar
        contador1.incrementar();
        System.out.println("Valor por defecto incrementado en 1: "+contador1.getValor());
        // Decrementamos el valor para intentar llegar un numero negativo
        contador1.decrementar();
        contador1.decrementar();
        System.out.println("Después de decrementar dos veces (límite): "+contador1.getValor());

        // Prueba del constructor que le llegan parametros
        System.out.println("\n--- CONTADOR 2 ---");
        Contador contador2 = new Contador(5);
        System.out.println("Valor inicial: " + contador2.getValor());
        contador2.resetear();
        System.out.println("Después de resetear: " + contador2.getValor());
    }
}
