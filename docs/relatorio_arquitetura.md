# RELATÓRIO INDIVIDUAL DE CONCLUSÃO DE PROJETO: MATHEUS BRANDÃO
**Cargo Cadastrado:** Arquiteto de Software e Engenheiro de Dados

---

## I. Detalhamento do Escopo Técnico e Atribuições Consolidadas

* **Arquitetura da Camada de Persistência Relacional:**  
  Assumi a responsabilidade de projetar a topologia e o modelo de dados para garantir que a aplicação guardasse o histórico operacional de forma persistente, escolhengdo e configurando a engine local do SQLite.

* **Padronização do Padrão Data Access Object (DAO):**  
  Implementei o isolamento completo entre as views da interface JavaFX e os comandos brutos SQL, encapsulando transações em classes utilitárias especialistas para blindar as regras de negócio.

* **Modelagem de Artefatos UML:**  
  Atualizei e mantive a conformidade dos diagramas técnicos do sistema (Diagrama de Classes de Domínio, Diagrama de Sequência e Casos de Uso), mapeando os fluxos decorrentes da inserção do banco de dados relacional e dos controladores de eventos UI.

---

## II. Mapeamento das Entregas e Contribuições no Código-Fonte

* **Gerenciador do Banco de Dados (`DatabaseManager.java`):**  
  Projetei o bootstrap automatizado que estabelece a conexão JDBC com o arquivo `autotech.db` e dispara os scripts estruturais DDL de criação das tabelas na primeira execução do software, dispensando intervenções externas.

* **Mapeamento de Consultas Estruturadas (`HistoricoDAO.java`):**  
  Desenvolvi os métodos de gravação de laudos mecânicos e, em especial, a rotina de busca de séries históricas por cliente, fornecendo a base de dados em tempo real necessária para alimentar o Marketplace inteligente.

* **Estruturação de Pacotes Maven:**  
  Desenhei a organização lógica de pacotes do projeto dividindo ficiosamente o código nas subpastas (`model`, `service`, `ui` e `DAO`), assegurando um projeto limpo e legível para auditorias.

---

## III. Insights de Engenharia e Desafios Superados

* **Insight de Consistência de Dados:**  
  O isolamento das operações de dados via padrão DAO eliminou completamente o risco de estados inconsistentes em memória. Garantir que as listas de veículos de um Cliente sejam hidratadas a partir de chaves primárias relacionais no ato do login impediu bugs de views vazias observados no início do projeto.

* **Desafio de Modelagem Orientada a Objetos:**  
  Mapear herança polimórfica de subclasses mecânicas (`CarroBateria` e `CarroMotor`) para tabelas estritas do SQL foi um grande desafio, superado com a criação de uma estrutura relacional de tabela única adaptada com colunas discriminadoras de tipo.

---

## IV. Limitações Identificadas e Plano de Melhorias Futuras

* **Dependência de Armazenamento Local (Localhost):**  
  O SQLite opera por meio da manipulação de um arquivo físico e local de leitura/escrita simultânea (`autotech.db`). Embora atenda perfeitamente aos requisitos desktop, limita a expansão do software[cite: 2]. Como melhoria futura, pretendo refatorar a camada DAO para suportar SGBDs centralizados baseados em rede (como PostgreSQL).
