package postogasolina.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import postogasolina.models.pessoa.Cliente;
import postogasolina.models.pessoa.Funcionario;
import postogasolina.models.unidade.UnidadeNegocio;

public class PostoGasolina
{
    private final String nome;
    private final String cnpj;
    private final String endereco;

    private final List<BombaCombustivel> bombas = new ArrayList<>();
    private final List<UnidadeNegocio> unidades = new ArrayList<>();
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();

    public PostoGasolina(String nome, String cnpj, String endereco)
    {
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
    }

    public void cadastrarCliente(Cliente c)
    {
        if (c != null && !clientes.contains(c))
            clientes.add(c);
    }

    public void contratarFuncionario(Funcionario f)
    {
        if (f != null && !funcionarios.contains(f))
            funcionarios.add(f);
    }

    public void adicionarUnidadeNegocio(UnidadeNegocio u)
    {
        if (u != null && !unidades.contains(u))
            unidades.add(u);
    }

    public void adicionarBomba(BombaCombustivel b)
    {
        if (b != null && !bombas.contains(b))
            bombas.add(b);
    }

    public BombaCombustivel buscarBomba(int id)
    {
        for (BombaCombustivel bomba : bombas)
            if (bomba.getId() == id)
                return bomba;
        return null;
    }

    public Pedido registrarPedido(Cliente c, Funcionario f)
    {
        Pedido pedido = new Pedido(c, f);
        pedidos.add(pedido);
        c.adicionarPedido(pedido);
        return pedido;
    }

    public String gerarRelatorioConsolidado()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append(" RELATÓRIO CONSOLIDADO - ").append(nome).append('\n');
        sb.append(" CNPJ: ").append(cnpj).append(" | ").append(endereco).append('\n');
        sb.append("========================================\n");

        double totalCombustivel = 0.0;
        for (Pedido pedido : pedidos)
            totalCombustivel += pedido.calcularValorCombustivel();

        sb.append(String.format("Pedidos registrados: %d%n", pedidos.size()));
        sb.append(String.format("Faturamento com combustível: R$ %.2f%n", totalCombustivel));

        double totalUnidades = 0.0;
        for (UnidadeNegocio unidade : unidades)
        {
            double faturamento = unidade.calcularFaturamento();
            totalUnidades += faturamento;
            sb.append(String.format("Unidade %-20s %s - R$ %.2f%n",
                    unidade.getNome(), unidade.isAtivo() ? "(ativa)  " : "(inativa)", faturamento));
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("FATURAMENTO TOTAL: R$ %.2f%n", totalCombustivel + totalUnidades));

        for (BombaCombustivel bomba : bombas)
            if (bomba.nivelCritico())
                sb.append(String.format("[ALERTA] Bomba %d (%s) em nível crítico: %.1f L%n",
                        bomba.getId(), bomba.getTipoCombustivel().getDescricao(), bomba.verificarVolume()));

        return sb.toString();
    }

    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public String getEndereco() { return endereco; }
    public List<BombaCombustivel> getBombas() { return Collections.unmodifiableList(bombas); }
    public List<UnidadeNegocio> getUnidades() { return Collections.unmodifiableList(unidades); }
    public List<Cliente> getClientes() { return Collections.unmodifiableList(clientes); }
    public List<Funcionario> getFuncionarios() { return Collections.unmodifiableList(funcionarios); }
    public List<Pedido> getPedidos() { return Collections.unmodifiableList(pedidos); }
}
