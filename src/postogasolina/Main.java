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
        PostoGasolina postoIpiranga = new PostoGasolina("Posto Ipiranga",
        "12.345.678/9101-12", "Av. Castelo Branco, 143 - Goiânia/GO");

        BombaCombustivel bombaGasolina = new BombaCombustivel(TipoCombustivel.GASOLINA_COMUM, 
        5.89, 10000);

        BombaCombustivel bombaEtanol = new BombaCombustivel(TipoCombustivel.ETANOL, 
        3.99, 8000);

        postoIpiranga.adicionarBomba(bombaGasolina);
        postoIpiranga.adicionarBomba(bombaEtanol);

        LavaJato lavaJato = new LavaJato("Lava-Jato Ipiranga", 2);
        postoIpiranga.adicionarUnidadeNegocio(lavaJato);

        Funcionario frentista = new Funcionario("Carlos Souza", 
        "111.222.333-44", "Frentista", 2200.00);

        postoIpiranga.contratarFuncionario(frentista);

        Cliente cliente = new Cliente("Rafael", "123.456.789-10");
        cliente.setTelefone("(62)99182-7034");

        postoIpiranga.cadastrarCliente(cliente);

        Veiculo suv = new Veiculo("ABC-1234", "Jeep Compass", PorteVeiculo.SUV_PICKUP);
        Veiculo moto = new Veiculo("XYZ-6789", "Honda Biz", PorteVeiculo.MOTO);

        cliente.adicionarVeiculo(suv);
        cliente.adicionarVeiculo(moto);

        System.out.println("Nome do posto: " + postoIpiranga.getNome());
        System.out.println("Bomba de gasolina: " + bombaGasolina);
        System.out.println("Bomba de etanol: " + bombaEtanol);
        System.out.println("Cliente: " + cliente);
        System.out.println("Funcionário: " + frentista);
        System.out.println();

        Pedido pedido = postoIpiranga.registrarPedido(cliente, frentista);
        pedido.registrarAbastecimento(bombaGasolina, 60);

        System.out.printf("Pedido #%d: abastecidos %.1f L de %s - R$ %.2f%n",
            pedido.getId(), pedido.getLitrosAbastecidos(),
            bombaGasolina.getTipoCombustivel().getDescricao(),
            pedido.calcularValorCombustivel()
        );
    
        System.out.printf("    Pontos de fidelidade do cliente: %d%n%n",
                cliente.getPontosFidelidade());

        OrdemServico ordemSuv = lavaJato.agendarLavagem(suv, TipoLavagem.COMPLETA);
        OrdemServico ordemMoto = lavaJato.agendarLavagem(moto, TipoLavagem.SIMPLES);
        OrdemServico ordemExtra = lavaJato.agendarLavagem(suv, TipoLavagem.POLIMENTO);

        System.out.printf("3 lavagens agendadas (fila: %d, boxes: %d)%n",
            lavaJato.getTamanhoFila(), lavaJato.getCapacidadeBoxes()
        );

        lavaJato.iniciarProximaLavagem(); 
        lavaJato.iniciarProximaLavagem(); 
        OrdemServico semBox = lavaJato.iniciarProximaLavagem(); 

        System.out.printf("Em execução: %s e %s",
            ordemSuv.getStatus(), ordemMoto.getStatus()
        );

        System.out.println();

        System.out.printf("terceira na fila? %s (fila: %d)%n",
            semBox == null ? "sim" : "não", lavaJato.getTamanhoFila()
        );

        lavaJato.finalizarLavagem(ordemSuv.getId());   
        lavaJato.iniciarProximaLavagem();              
        lavaJato.finalizarLavagem(ordemMoto.getId());
        lavaJato.finalizarLavagem(ordemExtra.getId());

        System.out.printf("Após finalizações: %s / %s / %s%n%n",
            ordemSuv.getStatus(), ordemMoto.getStatus(), ordemExtra.getStatus()
        );

        pedido.adicionarItem(ordemSuv, 1);
        pedido.adicionarItem(ordemExtra, 1);
        
        System.out.printf("%s - R$ %.2f (base R$ %.2f x tarifa %.1f do porte %s)%n",
            ordemSuv.getDescricao(), ordemSuv.getPreco(),
            ordemSuv.getServico().getPrecoBase(),
            suv.getPorte().getMultiplicadorTarifa(), suv.getPorte()
        );

        System.out.printf("%s - R$ %.2f%n%n", ordemExtra.getDescricao(), ordemExtra.getPreco());

        System.out.printf("Cliente tem %d pontos. Direito a bônus (mínimo %d)? %s%n",
            cliente.getPontosFidelidade(), Pedido.PONTOS_PARA_BONUS,
            pedido.direitoBonus() ? "sim" : "não"
        );

        boolean bonusAplicado = pedido.aplicarBonus(ordemMoto);

        System.out.printf("    Bônus aplicado (%s): %s | Pontos restantes: %d%n%n",
            ordemMoto.getDescricao(), bonusAplicado ? "sim, gratuito" : "não",
            cliente.getPontosFidelidade()
        );

        // ---------- Fechamento do pedido ----------
        System.out.printf("Total do pedido #%d: R$ %.2f%n", pedido.getId(), pedido.calcularTotal());
        System.out.printf("Combustível: R$ %.2f | Serviços: R$ %.2f | Bônus gratuito: %s%n%n",
            pedido.calcularValorCombustivel(),
            pedido.calcularTotal() - pedido.calcularValorCombustivel(),
            pedido.getBonus() != null ? pedido.getBonus().getDescricao() : "nenhum"
        );


        System.out.println(postoIpiranga.gerarRelatorioConsolidado());
    }
}
