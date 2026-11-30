package postogasolina.models;
import postogasolina.models.pessoa.*;
import postogasolina.models.unidade.UnidadeNegocio;
import postogasolina.models.BombaCombustivel;
import postogasolina.models.Pedido;

public class PostoGasolina
{
    private String nome;
    private String cnpj;
    private String endereco;

    public void cadastrarCliente (Cliente c) {}
    public void contratarFuncionario (Funcionario f) {}
    public void addUnidadeNegocio (UnidadeNegocio u) {}
    public BombaCombustivel buscarBomba (int id) {}
    public Pedido registrarPedido (Cliente c, Funcionario F) {}
    public String gerarRelatorio () {}
}