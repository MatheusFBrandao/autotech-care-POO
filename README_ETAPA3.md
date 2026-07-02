# AutoTech Care — Etapa 3 (JavaFX + SQLite)

Esta etapa reescreve o AutoTech Care como uma aplicação desktop JavaFX completa,
com persistência em SQLite, mantendo e expandindo o domínio orientado a objetos
já existente (`Carro`, `CarroBateria`, `CarroMotor`, `Cliente`, `HistoricoManutencao`,
`IVerificavel`).

> **Nota de transparência:** as classes de domínio originais (pacote `model`)
> não tinham nenhuma camada JavaFX, SQLite ou de IA mais robusta associada a
> elas — esta etapa foi construída do zero sobre esse domínio, usando as
> capturas de tela fornecidas como especificação de comportamento esperado.

## Como executar

Pré-requisitos: JDK 21+ e Maven 3.8+.

```bash
mvn clean javafx:run
```

O Maven baixa automaticamente o JavaFX 21 e o driver SQLite (`org.xerial:sqlite-jdbc`)
do Maven Central na primeira execução. Um arquivo `autotech.db` é criado
automaticamente no diretório de execução na primeira inicialização (schema
criado via `DatabaseManager`).

Se preferir gerar apenas os `.class` e rodar manualmente, use `mvn clean package`
e execute com `--module-path`/`--add-modules` apontando para os jars do
JavaFX baixados pelo Maven (o plugin `javafx-maven-plugin` cuida disso
automaticamente via `javafx:run`, recomendado).

## O que foi entregue (mapeado ao pedido)

### 1. Correção de bugs de UX
- **Contraste do campo de sintomas:** o `TextArea` de sintomas
  (`DiagnosticoView`) agora força explicitamente texto escuro sobre fundo
  claro, tanto via classe CSS dedicada (`.campo-sintoma` em `styles.css`)
  quanto via `setStyle(...)` direto no código — garantia dupla,
  independente do tema escuro do restante da aplicação.
- **Texto cortado no Histórico:** a tabela (`HistoricoView`) agora usa
  *wrap text* (linhas crescem para acomodar o conteúdo, em vez de cortar
  com reticências) **e** um duplo clique em qualquer linha abre um modal
  (`DetalheDiagnosticoDialog`) com o laudo completo, sem qualquer corte.
  Implementamos as duas abordagens citadas no pedido (o "OU" foi tratado
  como "ambas", para máxima robustez).

### 2. Motor de diagnóstico expandido (`service.DiagnosticoIA` + `RegraDiagnostico`)
- Substituída a cadeia de `if/else` original por uma base de conhecimento
  polimórfica: `RegraDiagnostico` é abstrata, com subclasses
  `RegraEletrica`, `RegraMecanicaMotor`, `RegraFreios`, `RegraArrefecimento`,
  `RegraPneusSuspensao` e `RegraGenerica` (fallback).
- Cada regra carrega sua própria lista de palavras-chave e conta quantas
  aparecem no texto do cliente; a regra com mais correspondências vence —
  isso é a "combinação inteligente de palavras-chave" pedida (ex.:
  "bateria" + "painel piscando" + "estalo" → regra elétrica vence e gera
  laudo sugerindo teste de voltagem e verificação do alternador).
- A criticidade (Baixo/Médio/Alto) combina o texto do sintoma **com** os
  dados reais do veículo (`vidaUtilMeses` para `CarroBateria`,
  `nivelOleo` para `CarroMotor`), e nunca retorna laudo de uma linha para
  sintomas mapeáveis.
- Quando o veículo implementa `IVerificavel`, o laudo da IA é combinado
  automaticamente com `realizarCheckup()`, reproduzindo a seção
  "— Checkup automático —" das capturas de tela.

### 3. Configurações + Logout
- Nova aba "⚙️ Configurações" no menu lateral (`MainLayout` +
  `ConfiguracoesView`), com dados da conta, preferências simuladas e o
  botão "Sair da Conta", que pede confirmação, encerra a sessão
  (`SessionManager.logout()`) e redireciona para a tela de Login/Boas-vindas
  (`LoginView`), implementada do zero e ligada ao SQLite (selecionar
  cliente existente ou cadastrar um novo em segundos).

### 4. Marketplace / Parceiros (monetização)
- Nova aba "🛒 Marketplace" (`MarketplaceView` + `MarketplaceService`) com
  catálogo simulado (bateria, alternador, óleo, aditivos, pastilhas de
  freio, pneus, revisão geral).
- Requisito inteligente: `MarketplaceService` consulta o diagnóstico mais
  recente do cliente (`HistoricoDAO.buscarUltimoPorCliente`) e reordena +
  destaca (badge "🔥 RECOMENDADO PARA VOCÊ") os produtos da mesma
  categoria. Sem histórico, mostra apenas itens genéricos de revisão.

## Arquitetura

```
com.autotechcare
├── model       Carro (abstrata), CarroBateria, CarroMotor, Cliente,
│               HistoricoManutencao, IVerificavel, Produto
├── service     DiagnosticoIA + RegraDiagnostico (e subclasses),
│               DatabaseManager, ClienteDAO, CarroDAO, HistoricoDAO,
│               SessionManager, MarketplaceService
└── ui          Main, LoginView, MainLayout, DiagnosticoView,
                HistoricoView, ConfiguracoesView, MarketplaceView,
                CadastroVeiculoDialog, DetalheDiagnosticoDialog
```

O esquema SQLite (`clientes`, `carros`, `historico`) é criado
automaticamente por `DatabaseManager` na primeira conexão — não é
necessário rodar nenhum script manualmente.

## Bugs encontrados e corrigidos durante a validação manual

Testamos a aplicação de ponta a ponta (login, diagnóstico, histórico,
marketplace, configurações/logout) em ambiente gráfico real antes de
entregar, e corrigimos três problemas encontrados nesse processo:

1. O `ComboBox` de veículos/clientes não exibia o item selecionado na
   caixa fechada (apenas no menu aberto) — corrigido com um `buttonCell`
   explícito e cor de texto forçada via código.
2. Uma regra CSS genérica (`.text-area`) sobrescrevia, por ordem de
   cascata, o estilo do painel de resultado do diagnóstico, deixando o
   texto escuro sobre fundo escuro — corrigido restringindo a regra
   genérica apenas a `.text-field`/`.combo-box`.
3. A lista de veículos em memória do `Cliente` não era populada a partir
   do banco no login, fazendo a tela de Configurações exibir "Veículos
   cadastrados: 0" mesmo havendo veículos — corrigido carregando os
   veículos via `CarroDAO` no momento da autenticação.

## Limitações conhecidas / pontos para sua revisão

- O "login" não usa senha — é a seleção de um `Cliente` já cadastrado no
  SQLite (ou cadastro rápido de nome + telefone). Adicionar autenticação
  real (hash de senha, etc.) é um próximo passo natural caso necessário.
- Não há ambiente com acesso à internet para validar a última versão
  publicada de `org.xerial:sqlite-jdbc` no Maven Central no momento desta
  entrega; o `pom.xml` aponta para `3.45.1.0` (estável e amplamente usada).
  Se o Maven reportar uma versão mais nova disponível, sinta-se livre para
  atualizar a propriedade `sqlite.jdbc.version`.
- O Marketplace e o catálogo de produtos são simulados (sem integração
  real de e-commerce/pagamento).
