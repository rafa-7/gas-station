package postogasolina.models.unidade;

abstract class UnidadeNegocio
{
    public String nome;
    public boolean ativo;

    public UnidadeNegocio (String nome)
    {
        this.nome = nome;
    }

    public boolean isAtivo () { return ativo; }
    public void setAtivo (boolean ativo) {  }
    abstract double calcularFaturamento ();
}