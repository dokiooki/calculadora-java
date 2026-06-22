public class Main {

    public static void main(String[] args) {
    
    Calculadora calc = new Calculadora();

    double resultadoSoma = calc.somar(5, 3);
    double resultadoSubtracao = calc.subtrair(5, 3);
    double resultadoMultiplicacao = calc.multiplicar(5, 3);
    double resultadoDivisao = calc.dividir(5, 3);
    double resultadoPotencia = calc.potencia(5, 3);
    double resultadoRaizQuadrada = calc.raizQuadrada(25);
    double resultadoMMC = calc.mmc(12, 15);
    double resultadoMDC = calc.mdc(12, 15);

    System.out.println(resultadoSoma);
    System.out.println(resultadoSubtracao);
    System.out.println(resultadoMultiplicacao);
    System.out.println(resultadoDivisao);
    System.out.println(resultadoPotencia);
    System.out.println(resultadoRaizQuadrada);
    System.out.println(resultadoMMC);
    System.out.println(resultadoMDC);  

    }

}
