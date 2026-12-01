package postogasolina.models.pessoa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import postogasolina.models.Pedido;
import postogasolina.models.Veiculo;

public class Cliente extends Pessoa
{
    private int pontosFidelidade;
    private final List<Veiculo> veiculos = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();

    public Cliente(String nome, String cpf)
    {
        super(nome, cpf);
    }

    public void adicionarPontos(int pontos)
    {
        if (pontos > 0)
            pontosFidelidade += pontos;
    }

    public boolean resgatarPontos(int pontos)
    {
        if (pontos <= 0 || pontos > pontosFidelidade)
            return false;

        pontosFidelidade -= pontos;
        return true;
    }

    public void adicionarVeiculo(Veiculo v)
    {
        if (v != null && !veiculos.contains(v))
            veiculos.add(v);
    }

    public void adicionarPedido(Pedido p)
    {
        if (p != null && !pedidos.contains(p))
            pedidos.add(p);
    }

    public int getPontosFidelidade() { return pontosFidelidade; }
    public List<Veiculo> getVeiculos() { return Collections.unmodifiableList(veiculos); }
    public List<Pedido> getPedidos() { return Collections.unmodifiableList(pedidos); }
}
