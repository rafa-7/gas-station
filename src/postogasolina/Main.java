package postogasolina;

import postogasolina.enums.PorteVeiculo;
import postogasolina.enums.TipoCombustivel;
import postogasolina.enums.TipoLavagem;
import postogasolina.models.BombaCombustivel;
import postogasolina.models.Pedido;
import postogasolina.models.PostoGasolina;
import postogasolina.models.Veiculo;
import postogasolina.models.pessoa.Cliente;
import postogasolina.models.pessoa.Funcionario;
import postogasolina.models.unidade.LavaJato;
import postogasolina.models.unidade.OrdemServico;

public class Main
{
    public static void main(String[] args)
    {
        // ---------- Montagem do posto ----------
        PostoGasolina posto = new PostoGasolina(
                "Posto Estrela", "12.345.678/0001-90", "Av. Brasil, 1000 - Goiânia/GO");

        BombaCombustivel bombaGasolina =
                new BombaCombustivel(TipoCombustivel.GASOLINA_COMUM, 5.89, 10000);
        BombaCombustivel bombaEtanol =
                new BombaCombustivel(TipoCombustivel.ETANOL, 3.99, 8000);
        posto.adicionarBomba(bombaGasolina);
        posto.adicionarBomba(bombaEtanol);

        LavaJato lavaJato = new LavaJato("Lava-Jato Estrela", 2);
        posto.adicionarUnidadeNegocio(lavaJato);

        Funcionario frentista =
                new Funcionario("Carlos Souza", "111.222.333-44", "Frentista", 2200.00);
        posto.contratarFuncionario(frentista);

        Cliente cliente = new Cliente("Ana Lima", "555.666.777-88");
        cliente.setTelefone("(62) 99999-0000");
        posto.cadastrarCliente(cliente);

        Veiculo suv = new Veiculo("ABC-1D23", "Jeep Compass", PorteVeiculo.SUV_PICKUP);
        Veiculo moto = new Veiculo("XYZ-9Z87", "Honda CG 160", PorteVeiculo.MOTO);
        cliente.adicionarVeiculo(suv);
        cliente.adicionarVeiculo(moto);

        System.out.println(">>> Posto montado: " + posto.getNome());
        System.out.println("    " + bombaGasolina);
        System.out.println("    " + bombaEtanol);
        System.out.println("    Cliente: " + cliente + " | Funcionário: " + frentista);
        System.out.println();

        // ---------- Abastecimento (comanda única) ----------
        Pedido pedido = posto.registrarPedido(cliente, frentista);
        pedido.registrarAbastecimento(bombaGasolina, 60);

        System.out.printf(">>> Pedido #%d: abastecidos %.1f L de %s - R$ %.2f%n",
                pedido.getId(), pedido.getLitrosAbastecidos(),
                bombaGasolina.getTipoCombustivel().getDescricao(),
                pedido.calcularValorCombustivel());
        System.out.printf("    Pontos de fidelidade do cliente: %d%n%n",
                cliente.getPontosFidelidade());

        // ---------- Lava-jato: fila com 2 boxes ----------
        OrdemServico ordemSuv = lavaJato.agendarLavagem(suv, TipoLavagem.COMPLETA);
        OrdemServico ordemMoto = lavaJato.agendarLavagem(moto, TipoLavagem.SIMPLES);
        OrdemServico ordemExtra = lavaJato.agendarLavagem(suv, TipoLavagem.POLIMENTO);

        System.out.printf(">>> 3 lavagens agendadas (fila: %d, boxes: %d)%n",
                lavaJato.getTamanhoFila(), lavaJato.getCapacidadeBoxes());

        lavaJato.iniciarProximaLavagem(); // ordemSuv ocupa o box 1
        lavaJato.iniciarProximaLavagem(); // ordemMoto ocupa o box 2
        OrdemServico semBox = lavaJato.iniciarProximaLavagem(); // boxes cheios

        System.out.printf("    Em execução: %s e %s | terceira na fila? %s (fila: %d)%n",
                ordemSuv.getStatus(), ordemMoto.getStatus(),
                semBox == null ? "sim" : "não", lavaJato.getTamanhoFila());

        lavaJato.finalizarLavagem(ordemSuv.getId());   // libera um box
        lavaJato.iniciarProximaLavagem();              // ordemExtra entra
        lavaJato.finalizarLavagem(ordemMoto.getId());
        lavaJato.finalizarLavagem(ordemExtra.getId());

        System.out.printf("    Após finalizações: %s / %s / %s%n%n",
                ordemSuv.getStatus(), ordemMoto.getStatus(), ordemExtra.getStatus());

        // ---------- Cobrança das lavagens no pedido ----------
        pedido.adicionarItem(ordemSuv, 1);
        pedido.adicionarItem(ordemExtra, 1);
        System.out.printf(">>> %s - R$ %.2f (base R$ %.2f x tarifa %.1f do porte %s)%n",
                ordemSuv.getDescricao(), ordemSuv.getPreco(),
                ordemSuv.getServico().getPrecoBase(),
                suv.getPorte().getMultiplicadorTarifa(), suv.getPorte());
        System.out.printf(">>> %s - R$ %.2f%n%n", ordemExtra.getDescricao(), ordemExtra.getPreco());

        // ---------- Programa de pontos: lavagem da moto de bônus ----------
        System.out.printf(">>> Cliente tem %d pontos. Direito a bônus (mínimo %d)? %s%n",
                cliente.getPontosFidelidade(), Pedido.PONTOS_PARA_BONUS,
                pedido.direitoBonus() ? "sim" : "não");

        boolean bonusAplicado = pedido.aplicarBonus(ordemMoto);
        System.out.printf("    Bônus aplicado (%s): %s | Pontos restantes: %d%n%n",
                ordemMoto.getDescricao(), bonusAplicado ? "sim, gratuito" : "não",
                cliente.getPontosFidelidade());

        // ---------- Fechamento do pedido ----------
        System.out.printf(">>> TOTAL DO PEDIDO #%d: R$ %.2f%n", pedido.getId(), pedido.calcularTotal());
        System.out.printf("    Combustível: R$ %.2f | Serviços: R$ %.2f | Bônus gratuito: %s%n%n",
                pedido.calcularValorCombustivel(),
                pedido.calcularTotal() - pedido.calcularValorCombustivel(),
                pedido.getBonus() != null ? pedido.getBonus().getDescricao() : "nenhum");

        // ---------- Relatório consolidado ----------
        System.out.println(posto.gerarRelatorioConsolidado());
    }
}
