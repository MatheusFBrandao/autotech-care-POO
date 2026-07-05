# RELATÓRIO INDIVIDUAL DE CONCLUSÃO DE PROJETO: 

**Integrante:** Matheus Freitas Brandão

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
  O SQLite opera por meio da manipulação de um arquivo físico e local de leitura/escrita simultânea (`autotech.db`). Embora atenda perfeitamente aos requisitos desktop, limita a expansão do software. Como melhoria futura, pretendo refatorar a camada DAO para suportar SGBDs centralizados baseados em rede (como PostgreSQL).

---

## V. Reflexão Crítica: Experiência, Aprendizados e Resultados

* **Experiência como Arquiteto:**  
  Atuar como Arquiteto de Software e Engenheiro de Dados neste projeto foi uma experiência transformadora. O desafio não foi apenas escrever código funcional, mas garantir que a estrutura do sistema suportasse o crescimento do projeto sem perder a integridade dos dados. Aprendi que o papel de um arquiteto é antecipar problemas, como a necessidade de isolamento entre as camadas de interface e persistência, o que foi essencial para mantermos o código organizado e livre de efeitos colaterais em outras partes do sistema.

* **Avaliação de Resultados e Critérios:**  
  Considero que os resultados alcançados foram extremamente satisfatórios. Atendemos a todos os requisitos exigidos, especialmente no que tange aos pilares da Programação Orientada a Objetos e à persistência estruturada. A transição de um sistema focado apenas em memória para um sistema com banco de dados real (SQLite) foi o ponto de virada que elevou o projeto a um nível profissional. A organização em pacotes (MVC e DAO) e a conformidade com a documentação técnica (UML) demonstraram que o grupo possui uma visão clara de ciclo de vida de software.

* **Desafios e Aprendizados:**  
  O desafio técnico mais marcante foi o mapeamento entre a herança da POO e a estrutura relacional do SQL. Superar isso me ensinou que, na prática, engenharia de software é a arte de criar pontes entre mundos diferentes. Além disso, a gestão do versionamento e a padronização do código pelo Git foram lições práticas valiosas de trabalho em equipe. Saio deste projeto com a confiança de que entendo não apenas como fazer um programa rodar, mas como estruturá-lo para ser, de fato, um software sustentável e escalável.

* Link da Apresentação: https://drive.google.com/file/d/1s2V_wGswDw_DPnAKF3DL-5sAyN8vkCdB/view?usp=sharing
