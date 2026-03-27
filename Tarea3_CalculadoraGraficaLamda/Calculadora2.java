interface Operacion{
    int calcular(int n1, int n2);

    default void mensaje(){
        System.out.println("mensaje generico");
        mensajePrivado();
    }

    private void mensajePrivado(){
        System.out.println("mensaje privado");
    }

    static void mensajeStatic(){
        System.out.println("mensaje estatico");
    }
}

public class Calculadora2 {
    public static void main(String[] args) {
        Operacion suma = (n1, n2)->n1+n2;
        Operacion resta = (n1,n2)->n1-n2;
        int x = 5;
        int y = 2;
        System.out.println("resta: " + resta.calcular(x, y));
        suma.mensaje();
        Operacion.mensajeStatic();
    }
}