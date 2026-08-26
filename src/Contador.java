public class Contador {
    int valor;
    Contador(){
        this.valor = 0;
    }
    Contador(int valor){
        this.valor = valor;
    }
    void incrementar(){
        this.valor = valor +1;
    }
    void decrementar(){
        this.valor = valor -1;
        if(this.valor<0){
            this.valor = 0;
        }
    }
    void resetear(){
        this.valor = 0;
    }
    int getValor(){
        return this.valor;
    }
}
