
public class Calculadora {

    //metodo fica com acesso default/package-private.
    //só pode ser acessado por classes no mesmo pacote.
    //se fosse public, poderia ser acessado por qualquer classe, mesmo fora do pacote.
    double somar (double a, double b) {
    return a + b;
    }


    double subtrair (double a, double b) {
        return a - b;
    }

    double multiplicar (double a, double b) {
        return a * b;
    }

    double dividir (double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return a / b;
    }

    double potencia (double a, double b) {
        return Math.pow(a, b);
    }

    double raizQuadrada (double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Número negativo não tem raiz quadrada real.");
        }
        return Math.sqrt(a);
    }

    double mmc (int a, int b) {
        return (a * b) / mdc(a, b);
    }

    double mdc (int a, int b) {
        if (b == 0) {
            return a;
        }
        return mdc(b, a % b);
        //método MDC chama ele mesmo até chegar no caso final 
    }
}
