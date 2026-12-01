package postogasolina.models.pessoa;

public class Funcionario extends Pessoa
{
    private static int proximaMatricula = 1;

    private final int matricula;
    private String cargo;
    private double salario;

    public Funcionario(String nome, String cpf, String cargo, double salario)
    {
        super(nome, cpf);
        this.matricula = proximaMatricula++;
        this.cargo = cargo;
        this.salario = salario;
    }

    public int getMatricula() { return matricula; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    @Override
    public String toString()
    {
        return super.toString() + " - " + cargo + " (matrícula " + matricula + ")";
    }
}
