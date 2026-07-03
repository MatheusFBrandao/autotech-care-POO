# AutoTech Care - APP de Gestão Automotiva Inteligente

Aplicação Desktop robusta desenvolvida 100% em Java que utiliza a especificação do ecossistema Maven, interface gráfica JavaFX e persistência em banco de dados SQLite. O sistema expande os pilares de POO (Herança, Polimorfismo e Interfaces) para transformar a manutenção veicular corretiva em preventiva através de um motor de diagnóstico especialista.

---

## 1. Introdução e Justificativa

### 1.1 Contextualização e Descrição do Problema
O setor automotivo depende cada vez mais de organização, agilidade e histórico confiável dos veículos atendidos. Em oficinas mecânicas, é comum que as informações do cliente e do automóvel fiquem distribuídas em anotações manuais, planilhas ou mensagens informais. Isso dificulta o acompanhamento de manutenções, revisões e falhas recorrentes, além de reforçar a cultura de um serviço estritamente situacional, onde o proprietário apenas procura o mecânico em casos de pane.

A ausência de um controle unificado causa perda de informações, atrasos no atendimento e impede a identificação de padrões de defeito. Quando a análise preventiva é negligenciada, o cliente continua rodando até que ocorra uma quebra grave, afetando diretamente a segurança da vida e o orçamento do proprietário.

### 1.2 Motivação e Justificativa
Este projeto é motivado pela oportunidade de transformar a postura reativa do mercado em uma abordagem preventiva e estratégica. Ao unificar o cadastro de usuários e frotas a uma estrutura desktop que analisa sintomas, o sistema ajuda a prever falhas lógicas e estruturais antes que elas aconteçam. Para a oficina, isso representa controle operacional; para o cliente, resulta em economia e preservação do patrimônio.

### 1.3 Objetivos do Sistema
* **Objetivo Geral:** Desenvolver um aplicativo gerenciador em Java voltado para oficinas mecânicas, permitindo o acompanhamento histórico através de uma base de conhecimento analítica para identificar possíveis falhas futuras com base no comportamento de cada automóvel.
* **Objetivos Específicos:**
  * Cadastrar de forma estruturada os dados do cliente e do veículo (placa, modelo, motorização, quilometragem e estilo de uso).
  * Manter a rastreabilidade histórica de ocorrências e serviços executados em tempo real livre de cortes de dados.
  * Integrar um mecanismo analítico polimórfico para processar sintomas através de correlação inteligente de palavras-chave.
  * Disponibilizar um módulo de Marketplace contextual, oferecendo recomendações de produtos de acordo com os problemas mecânicos detectados.

---

## 2. Escopo e Análise de Mercado

### 2.1 Análise de Concorrentes
* **Drivvo:** Excelente para gestão de custos e abastecimento, mas carece de uma análise analítica estruturada sobre sintomas mecânicos.
* **Carrorama:** Focado em alertas de calendário padrão, sem personalização analítica por componente técnico.
* **Engie:** Realiza o diagnóstico direto via hardware OBD, exigindo um componente físico extra plugado ao automóvel.

### 2.2 Referências Técnicas e Legais
1. **Conformidade com a LGPD:** Tratamento seguro de dados cadastrais sensíveis (nome, telefone e CPF) associados à identificação do cliente.
2. **Normas da ABNT:** Padronização rigorosa da documentação técnica e relatórios gerados.
3. **Mecanismo de Criticidade:** Algoritmo polimórfico que combina o texto do sintoma com os dados dinâmicos do veículo (`vidaUtilMeses` para baterias e `nivelOleo` para motores).

---

## 3. Modelagem e Arquitetura do Sistema

O sistema segue a arquitetura padrão de diretórios do Maven, segregando as responsabilidades em camadas bem definidas (`model`, `service`, `ui` e `DAO`).

### 3.1 Estrutura de Pacotes

com.autotechcare
├── model   -> Entidades de domínio (Carro, CarroBateria, CarroMotor, Cliente, Produto, etc.)
├── service -> Motor de Diagnóstico IA, Regras Polimórficas e Gerenciamento de Sessão
├── ui      -> Controladores de interface gráfica JavaFX e Janelas Modais de Diálogo
└── DAO     -> Camada de Persistência e consultas estruturadas ao banco SQLite

### 3.2 Diagramas de Classes
* **Primeira versão do diagrama:**
  ![Diagrama de Classes - 1ª Etapa](https://www.plantuml.com/plantuml/dpng/ZLBDQXj13BxFKmZtKAV50L-NKf8wXUPW2asRQr1cP5jqThHeDARqvtdw17s2l5Xdautj3Gxak9_s-nbzEik6QgMDpjWYmGNZMh5520IBY3bJXey_Eao1Wy0Cpel9L_8RMA2IYxGoC07bzSOWi98tbkISxwbLW2aPmIy709MSfAK6hamvhGV8g6f86iDl0GFxAeHwJUnBbAb7LMbwLvMJ1hR2mVrn3c-pANg3mR0V3tQle9L0KGwLAzX5zBZ3giG1ymCQAUCkxvO3VZEEIygK6-1aGpmbZFmJTR4X_xrqqvDd19TYelldyvRYvqZIG91o6-abQjMKT8MUuFAQb5ViiQfKpHSd-SJPHDdB4bCnIXvb5ocWOGCNQFG8KFPQFUH9JuVx7wpNfAXVA6AlBjEXbRrlVqf9ibNdo_ETO-Paqk8z3uCywRrJyPGpwjN3RtdyeDVGy-x-tlsZ39HDYnL5pkxnqYRp2Sncxs7oPZ8SGmETv5pOFNo--psRZSeUuRlEtE6ow_3qT4mwFXwuxiZ6Qw8XsNoVJ6dDsHI3t7IeU9mtt_F66stk6xXHoYNsgtHdb49futy0)
* **Versão atualizada (Etapa 2.1 - Arquitetura Maven & Camada DAO):**
  ![Diagrama de Classes Atualizado](https://www.plantuml.com/plantuml/dpng/RP71IiD048RlUOeX8AHWmQivI6Chc8CWrZx0T3Cj0vlTCBkfley77w2Fa1Tp4hTeqCiU_ltdd-zdLY6YnBwr6Phe1TQMoKNAEbNPS8SkGbwh8WSqL7LT3XXWLyyD6yQZyq45NrUJewxcZaSE6g__J-ZwICwWdtoZdcLfAoplDBg45x8O4GAxw5k48hz71M24Ww31V97jQhNgZX8wyOP2GDb-cyDVinRZaseZKrt1CYqHKY27aBzg10fSnefdyNlSi-K66uBRcwj5dZNqEoNj7zbBSFG6_xGhDcg-JkcmxOyQtinmfkhZyvDrOcTwYrBvDOhuOf7-4_BQkmDBYyFdyE51uGBQ4xQapPLm5fmOB_SiuU6TzmJJeORpT2aWs8xpuFmqCfn5rMn5hkbR-mK0)

### 3.3 Diagramas de Sequência
* **Primeira versão do diagrama:**
  ![Diagrama de Sequência - 1ª Etapa](https://www.plantuml.com/plantuml/dpng/RP71IiD048RlUOeX8AHWmQivI6Chc8CWrZx0T3Cj0vlTCBkfley77w2Fa1Tp4hTeqCiU_ltdd-zdLY6YnBwr6Phe1TQMoKNAEbNPS8SkGbwh8WSqL7LT3XXWLyyD6yQZyq45NrUJewxcZaSE6g__J-ZwICwWdtoZdcLfAoplDBg45x8O4GAxw5k48hz71M24Ww31V97jQhNgZX8wyOP2GDb-cyDVinRZaseZKrt1CYqHKY27aBzg10fSnefdyNlSi-K66uBRcwj5dZNqEoNj7zbBSFG6_xGhDcg-JkcmxOyQtinmfkhZyvDrOcTwYrBvDOhuOf7-4_BQkmDBYyFdyE51uGBQ4xQapPLm5fmOB_SiuU6TzmJJeORpT2aWs8xpuFmqCfn5rMn5hkbR-mK0)
* **Versão atualizada (Etapa 2.1 - Fluxo de Persistência com SQLite):**
  ![Diagrama de Sequência Atualizado](https://www.plantuml.com/plantuml/dpng/JSunIaD140RWVaynl4gB52RMah22MWX2JFfXtoGPcEp2p6oXuc4yW5MEy2xc9kJ9w_w1x_-PfJcgrwC4ePs35r3U7nnwLahE9GTCNXIwA4pP2MvUIxkvrMuxG8COmbbYtWj1jwfUtYaT8A8Ih3_CwTZ1Lm2eHWcjaOWzcYigR6duJLNAPMSJxwPgNOGJUrEFZFiydCmv5NXPNV5yYfz8AITk-8rqnm8zmSRgyACyZY-cVijMKVWJ5PxPV3XfspwNOibMnT6khVlm7KA4sUpXyj-OvlzfCQP6bvJxUfG_)

### 3.4 Diagramas de Casos de Uso
* **Primeira versão do diagrama:**
  ![Diagrama de Casos de Uso - 1ª Etapa](https://www.plantuml.com/plantuml/dpng/JSunIaD140RWVaynl4gB52RMah22MWX2JFfXtoGPcEp2p6oXuc4yW5MEy2xc9kJ9w_w1x_-PfJcgrwC4ePs35r3U7nnwLahE9GTCNXIwA4pP2MvUIxkvrMuxG8COmbbYtWj1jwfUtYaT8A8Ih3_CwTZ1Lm2eHWcjaOWzcYigR6duJLNAPMSJxwPgNOGJUrEFZFiydCmv5NXPNV5yYfz8AITk-8rqnm8zmSRgyACyZY-cVijMKVWJ5PxPV3XfspwNOibMnT6khVlm7KA4sUpXyj-OvlzfCQP6bvJxUfG_)
* **Versão atualizada (Etapa 2.1 - Controle de QA e Sessão Desktop):**
  ![Diagrama de Casos de Uso Atualizado](https://www.plantuml.com/plantuml/dpng/ZLBDQXj13BxFKmZtKAV50L-NKf8wXUPW2asRQr1cP5jqThHeDARqvtdw17s2l5Xdautj3Gxak9_s-nbzEik6QgMDpjWYmGNZMh5520IBY3bJXey_Eao1Wy0Cpel9L_8RMA2IYxGoC07bzSOWi98tbkISxwbLW2aPmIy709MSfAK6hamvhGV8g6f86iDl0GFxAeHwJUnBbAb7LMbwLvMJ1hR2mVrn3c-pANg3mR0V3tQle9L0KGwLAzX5zBZ3giG1ymCQAUCkxvO3VZEEIygK6-1aGpmbZFmJTR4X_xrqqvDd19TYelldyvRYvqZIG91o6-abQjMKT8MUuFAQb5ViiQfKpHSd-SJPHDdB4bCnIXvb5ocWOGCNQFG8KFPQFUH9JuVx7wpNfAXVA6AlBjEXbRrlVqf9ibNdo_ETO-Paqk8z3uCywRrJyPGpwjN3RtdyeDVGy-x-tlsZ39HDYnL5pkxnqYRp2Sncxs7oPZ8SGmETv5pOFNo--psRZSeUuRlEtE6ow_3qT4mwFXwuxiZ6Qw8XsNoVJ6dDsHI3t7IeU9mtt_F66stk6xXHoYNsgtHdb49futy0)

---

## 4. Funcionalidades de Destaque (Etapa Atual)

* **Motor Especialista Polimórfico:** Substituição de condicionais simples por uma base de conhecimento estruturada abstrata (`RegraDiagnostico`), dividida em classes especialistas (`RegraEletrica`, `RegraMecanicaMotor`, `RegraFreios`, etc.) que analisam pesos de strings sintomáticas informadas.
* **Módulo Marketplace Inteligente:** O subsistema mapeia e ordena produtos recomendados exibindo badges de destaque dinâmicos baseado nas falhas detectadas no último diagnóstico salvo do cliente.
* **Persistência Relacional Automatizada:** Integração transparente com o SQLite gerenciada pelo `DatabaseManager`, que constrói as tabelas estruturais automaticamente na primeira execução do software sem necessidade de scripts externos.
* **Garantia de Acessibilidade Visual (UX):** Correção completa de contraste em campos de texto cruciais via CSS customizado e implementação de componentes do tipo *wrap text* em tabelas, associado a modais detalhados para mitigar cortes de dados informativos.

---

## 5. Pré-requisitos e Execução

### 5.1 Pré-requisitos Técnicos
* Java Development Kit (JDK) 21 ou superior.
* Apache Maven 3.8 ou superior.

### 5.2 Como Executar o Projeto
O Maven resolverá todas as dependências do JavaFX 21 e do driver JDBC do SQLite automaticamente. Abra o terminal na raiz do projeto e execute:

```bash
mvn clean javafx:run
```

Para gerar os binários compilados empacotados, execute `mvn clean package`. O banco de dados local `autotech.db` será gerado automaticamente no diretório de execução assim que o aplicativo inicializar.

## 6. Organização da Equipe e Atribuições

* **Henrique Brito (Líder Técnico):** Configuração inicial do ambiente Maven, governança de branches e Code Review.
* **Derick Catissi (Backend):** Implementação das regras analíticas especialistas de negócio e herança polimórfica.
* **Matheus Brandão (Arquiteto de Software):** Modelagem de dados, arquitetura da camada DAO, mapeamento SQLite e documentação UML.
* **Pedro Victor (Frontend):** Desenvolvimento da interface gráfica desktop em JavaFX e estilização em CSS.
* **Breno Cordeiro (QA/Testes):** Desenvolvimento de janelas modais de validação de inputs e suíte de testes automatizados com asserções.