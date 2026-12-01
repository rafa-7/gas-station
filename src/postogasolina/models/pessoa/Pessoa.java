package postogasolina.models.pessoa;

public abstract class Pessoa
{
    protected String nome;
    protected String cpf;
    protected String telefone;

    public Pessoa(String nome, String cpf)
    {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString()
    {
        return nome + " (CPF: " + cpf + ")";
    }
}
