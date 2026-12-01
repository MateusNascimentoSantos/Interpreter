package padroescomportamentais.interpreter;

public class Empresa {

    public static String formula = "horasExtras * 25 + salarioBase - descontos";

    public static double calcularSalario(double salarioBase, double horasExtras, double descontos) {
        String expressao;
        expressao = formula.replace("salarioBase", Double.toString(salarioBase));
        expressao = expressao.replace("horasExtras", Double.toString(horasExtras));
        expressao = expressao.replace("descontos", Double.toString(descontos));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
