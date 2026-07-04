## Relatório Individual de Conclusão de Projeto: Breno Cordeiro
**Cargo Cadastrado:** Engenheiro de Qualidade (QA Engineer)

---

### I. Detalhamento do Escopo Técnico e Atribuições Consolidadas

* **Governança de Sanidade de Inputs:** Responsável por blindar o sistema contra falhas de entrada de dados, implementando máscaras de validação e restrições rigorosas em toda a camada de interface, prevenindo a corrupção do banco de dados SQLite.
* **Desenvolvimento de Componentes Modais de Tratamento:** Codifiquei e controlei o comportamento de janelas de diálogo, forçando fluxos sequenciais corretos de preenchimento e integrando mensagens de erro em tempo real para exceções de sistema.
* **Desenvolvimento de Validação de Dados (Input Validation):** Especializei a camada de interface para garantir que campos críticos, como placa de veículos e telefone de clientes, obedeçam a formatos padrões (Regex), elevando a confiabilidade das informações persistidas.

---

### II. Mapeamento das Entregas e Contribuições no Código-Fonte

* **Segurança no Cadastro de Veículos (`CadastroVeiculoDialog.java`):** Implementei validações rigorosas para a placa (formato ABC1D23) e limiares de segurança para o nível de óleo, bloqueando valores inconsistentes (negativos ou acima de **100%**) antes da persistência.
* **Validação de Cadastro de Clientes (`LoginView.java`):** Refinei o fluxo de novo cadastro de clientes, integrando métodos de limpeza (sanitização) e validação numérica para telefones (DDD + número), assegurando o padrão de dados exigido pela regra de negócio.
* **Refinamento da Lógica de Diagnóstico (`CarroMotor.java`):** Ajustei os limiares de criticidade do motor, estabelecendo a faixa de **20%** como o novo parâmetro de segurança para diagnóstico de nível de óleo, garantindo laudos mais precisos e seguros.
* **Janela de Exibição Integral de Laudos (`DetalheDiagnosticoDialog.java`):** Desenvolvi o controlador de diálogo isolado para leitura de laudos extensos, mitigando problemas de layout e garantindo legibilidade.

---

### III. Insights de Engenharia e Desafios Superados

* **Insight de Qualidade de Dados:** Entendi que a validação na interface (UI) é a primeira linha de defesa do banco de dados. Sem o uso de Regex para placas e telefones, a integridade da aplicação ficaria vulnerável a inputs humanos errôneos, comprometendo funcionalidades futuras.
* **Tratamento de Exceções Gráficas:** O desafio de interceptar entradas inválidas em tempo de execução foi superado com a união de `try-catch` com validações lógicas pré-submissão. Isso eliminou a necessidade de depender apenas do tratamento de erro de banco, tornando a UX muito mais intuitiva.

---

### IV. Limitações Identificadas e Plano de Melhorias Futuras

* **Evolução da Validação de Dados:** Embora tenhamos implementado máscaras rigorosas de placa e telefone, o próximo ciclo de desenvolvimento deve contemplar a integração de E-mail com bibliotecas de validação de formato e, possivelmente, uma validação contra APIs de consulta de veículos.
* **Transição para Automação de Testes:** A homologação nesta etapa focou na interface (JavaFX) e testes manuais de integração. Recomendo, para futuras iterações, a introdução de JUnit 5 e TestFX via Maven para automatizar essas verificações de input e garantir a regressão contínua do sistema.

* link: https://drive.google.com/file/d/1nE2ZzFfN_G9ELBRgxkbV0QRccJgtUWs0/view?usp=sharing
