package postogasolina.models.unidade;

public abstract class UnidadeNegocio
{
    protected String nome;
    protected boolean ativo;

    public UnidadeNegocio(String nome)
    {
        this.nome = nome;
        this.ativo = true;
    }

    public String getNome() { return nome; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public abstract double calcularFaturamento();
}
