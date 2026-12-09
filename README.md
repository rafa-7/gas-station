# Sistema para postos de combustíveis (POO)

`Sistema completo para postos de combustíveis`

### Objetivos

- O sistema deve ser **enxuto** e capaz de atender às **principais
demandas** de um posto de combustível.

- O sistema deve ser expansível, respeitando as regras **SOLID**.

- O sistema deve ter uma interface `(TUI ou GUI)`.

### Características

- Extensibilidade via Polimorfismo `(UnidadeNegocio)`: O núcleo do posto **(PostoGasolina)** gerencia uma coleção 
de unidades de negócio abstratas. Atualmente implementado pelo LavaJato, **o modelo permite acoplar facilmente 
novos serviços no futuro (como troca de óleo ou borracharia)** sem alterar a estrutura principal do sistema.

- Unificação Comercial `(Vendavel)`: A interface Vendavel padroniza **qualquer item ou serviço passível de cobrança
ou bonificação**. Isso permite que um Pedido processe serviços de lavagem (OrdemServico) 
e **eventuais produtos futuros de forma transparente** através de ItemPedido.

- Gestão de Entidades e Herança `(Pessoa)`: Centraliza os dados cadastrais comuns (nome, cpf, telefone) na classe
abstrata Pessoa, especializando comportamentos distintos para Funcionario (matrícula, cargo, salário) e Cliente 
(carteira de veículos e saldo de pontos de fidelidade).

- Tipagem Segura: estados, categorias e tarifas fixas são protegidos por **Enums** `(TipoCombustivel, PorteVeiculo, 
TipoLavagem, StatusOrdem)`.

- Rastreabilidade de Preços: A classe `ItemPedido` armazena o `precoUnitarioRegistrado` no momento da compra, 
garantindo que alterações futuras nas tabelas de preço não **distorçam o histórico financeiro de pedidos já encerrados**.

### Regras de negócio

- Controle de Capacidade e Nível Crítico: Cada `BombaCombustivel` (que implementa `Abastecivel`) gerencia seu **próprio volume atual, capacidade máxima e preço por litro dinâmico**. O sistema monitora níveis críticos (`nivelCritico()`) para alertar sobre a **necessidade de reposição e impedir abastecimentos acima do volume disponível**.

- Cálculo de Abastecimento: O valor financeiro do abastecimento é calculado multiplicando a **litragem fornecida pelo preço vigente na bomba utilizada**.

### Módulo Lava-Jato

- Precificação Dinâmica por Porte do Veículo: Cada Cliente pode cadastrar um ou mais Veiculos, classificados por PorteVeiculo **(MOTO, HATCH, SEDAN, SUV_PICKUP)**. O valor final de uma `OrdemServico` é calculado aplicando o **multiplicadorTarifa do porte do veículo sobre o precoBase do TipoLavagem escolhido**.

- Controle de Boxes e Fila (Queue): O LavaJato opera com uma capacidade máxima simultânea (`capacidadeBoxes`). Quando todos os boxes estão ocupados **(boxesOcupados == capacidadeBoxes)**, novas ordens permanecem na fila com status **AGUARDANDO** até que uma lavagem em andamento **(EM_EXECUCAO)** seja finalizada **(CONCLUIDA)** e libere vaga.

### Pontos adicionais

- Comanda Única (`Pedido`): Um único Pedido vincula o `Cliente` e o `Funcionario` responsável, podendo consolidar tanto um abastecimento na pista quanto **múltiplos serviços realizados no lava-jato**.

- Programa de Pontos e Bonificação (`Bonificavel`): A cada abastecimento, o cliente acumula pontos de fidelidade proporcionalmente à litragem **(PONTOS_POR_LITRO)**. Ao atingir os critérios de bonificação (`direitoBonus()`), o sistema permite aplicar um **item Vendavel como bônus gratuito no pedido (`aplicarBonus()`)**, incentivando quem abastece no posto a utilizar os serviços do lava-jato.

- Relatórios Gerenciais: O sistema consolida o **faturamento individual** de cada `UnidadeNegocio` (`calcularFaturamento()`) e integra esses dados no relatório geral do posto (`gerarRelatorioConsolidado()`).


### Tecnologias 

- Java `JDK v25.0`

-  [PlantUML](https://github.com/plantuml/plantuml) `v1.2026.10`

### Compilação

- Compile todas classes usando `compile.sh`

```compile.sh
scripts/./compile.sh
```

- Rode o programa final utilizando `run.sh`
```run.sh 
scripts/./run.sh
```

- Caso queira limpar os binários use `clear.sh`
```clear.sh 
scripts/./clear.sh
```

### Estrutura

```structure
├── docs                        -> Toda a documentação (incluindo diagrama)
├── out                         -> Binários finais
├── scripts                     -> Scripts para compilação
└── src                         -> Pasta raíz
    └── postogasolina           -> Pacote principal
        ├── enums               -> Todos os enums usados
        ├── interfaces          -> Todas as interfaces usadas
        └── models              -> Todas as classes secundárias
            ├── pessoa          -> Todas as classes secundárias relacionadas às pessoas
            └── unidade         -> Todas as classes secundárias relacionadas a unidade do posto

```
