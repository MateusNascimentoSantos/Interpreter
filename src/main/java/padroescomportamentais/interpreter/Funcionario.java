package padroescomportamentais.interpreter;

public class Funcionario {
    private double salarioBase;
    private double horasExtras;
    private double descontos;

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(double horasExtras) {
        this.horasExtras = horasExtras;
    }

    public double getDescontos() {
        return descontos;
    }

    public void setDescontos(double descontos) {
        this.descontos = descontos;
    }

    public double calcularSalario() {
        return Empresa.calcularSalario(this.salarioBase, this.horasExtras, this.descontos);
    }
}
