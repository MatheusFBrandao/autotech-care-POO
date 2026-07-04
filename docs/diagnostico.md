# Tabela de descrição do Caso de Uso:

| Campo | Detalhes |
| :--- | :--- |
| **Caso de Uso** | UC-01: Realizar Diagnóstico Preliminar via IA |
| **Ator Principal** | Cliente (Motorista) |
| **Objetivo** | Permitir que o Cliente identifique falhas prováveis e registre o histórico de saúde do veículo. |
| **Pré-condição** | O usuário deve estar autenticado via SessionManager, possuindo um objeto Cliente ativo e com seus veículos hidratados do banco SQLite via camada DAO no ato do login[cite: 2]. |
| **Fluxo Principal** | 1. O Cliente informa o sintoma.<br>2. O sistema instancia `DiagnosticoIA` para processar o texto[cite: 1].<br>3. A IA retorna a causa provável.<br>4. O sistema cria um novo `HistoricoManutencao` persistindo-o no banco através do DAO correspondente[cite: 2]. |
| **Pós-condição** | Um registro de diagnóstico é persistido localmente no arquivo autotech.db por meio do HistoricoDAO[cite: 2]. |

---

## Fluxo Principal (Sucesso)

1. Cliente acessa o sistema AutoTech Care
2. Cliente seleciona a opção "Realizar Diagnóstico (IA)"
3. Sistema recupera e exibe a lista de veículos vinculados ao ID do cliente logado (dados buscados do banco via carroDAO)[cite: 2]
4. Cliente seleciona um veículo
5. Sistema solicita confirmação para iniciar diagnóstico
6. Cliente confirma a operação
7. Sistema coleta dados de telemetria do veículo:
    * Se for **CarroBateria**: coleta `vidaUtilMeses`
    * Se for **CarroMotor**: coleta `nivelOleo`
8. Sistema aciona a IA para analisar os dados
9. IA processa as informações e identifica possíveis problemas
10. Sistema exibe resultado do diagnóstico na interface gráfica
11. Sistema pergunta se cliente deseja salvar o diagnóstico
12. Cliente confirma salvamento
13. Sistema chama o método `realizarCheckup()` da classe correspondente (CarroBateria ou CarroMotor), aplicando as regras de negócio
14. Sistema aciona a camada DAO e persiste o laudo gerado na tabela do banco relacional SQLite[cite: 2]

---

## Fluxos Alternativos

### Fluxo A1: Nenhum veículo cadastrado

* No passo 3 do fluxo principal, se não houver veículos associados ao Cliente no banco de dados[cite: 2]:
    i. Sistema exibe mensagem na interface: "Nenhum veículo cadastrado. Cadastre um veículo primeiro"
    ii. Sistema redireciona para a janela de diálogo CadastroVeiculoDialog
    iii. Caso de uso é encerrado

### Fluxo A2: Cliente não salva diagnóstico

* No passo 11 do fluxo principal:
    i. Cliente seleciona "Não salvar"
    ii. Sistema exibe diagnóstico na tela para consulta temporária, mas não chama a rotina do DAO
    iii. Diagnóstico não é registrado de forma permanente no arquivo autotech.db[cite: 2]
    iv. Caso de uso é encerrado

### Fluxo A3: Veículo do tipo CarroBateria

* Durante o passo 7:
    i. Sistema identifica via metadados/discriminador que o veículo é um CarroBateria[cite: 2]
    ii. Coleta o atributo `vidaUtilMeses`
    iii. Se `vidaUtilMeses < 6` : IA sugere substituição da bateria
    iv. Se `vidaUtilMeses >= 6` : IA sugere monitoramento preventivo

### Fluxo A4: Veículo do tipo CarroMotor (Valores Ajustados para Segurança)

* Durante o passo 7:
    i. Sistema identifica via metadados/discriminador que o veículo é um CarroMotor[cite: 2]
    ii. Coleta o atributo `nivelOleo`
    iii. Se `nivelOleo < 20%` : IA emite alerta de nível crítico e perigoso de óleo no motor
    iv. Se `nivelOleo >= 20%` e `< 50%` : IA sugere agendamento de troca ou reposição em breve
    v. Se `nivelOleo >= 50%` : IA indica nível adequado e seguro para rodagem

---

## Fluxos de Exceção

### Exceção E1: Falha na comunicação com IA

* Durante o passo 8 ou 9:
    i. Sistema detecta falha técnica ou resposta nula do processamento da IA
    ii. Sistema aciona um componente modal de tratamento gráfico (pop-up de erro) para alertar o usuário
    iii. A operação é interrompida, nenhum comando SQL é enviado ao banco[cite: 2]
    iv. Caso de uso é encerrado sem salvar dados

### Exceção E2: Tentativa de inserção com dados de input inválidos

* Durante as telas de parametrização ou no passo 7 (caso exija digitação manual):
    i. O Engenheiro de QA aplicou travas de sanidade na interface: se o formato da placa não bater com o Regex (ABC1D23) ou o telefone for inválido, o sistema bloqueia o avanço
    ii. Se o nível de óleo ou quilometragem contiver strings ou números negativos, a validação gráfica do CadastroVeiculoDialog impede o envio
    iii. O sistema exibe o aviso através de mensagemErro.setText() e força o usuário a corrigir os campos antes de prosseguir

### Exceção E3: Veículo não mapeado na Persistência

* Durante o passo 13 ou 14:
    i. Sistema tenta realizar as rotinas polimórficas do veículo
    ii. Se houver falha de mapeamento da subclasse no modelo relacional, a camada DAO intercepta o erro através de um bloco try-catch[cite: 2]
    iii. O DatabaseManager impede a quebra abrupta da aplicação e exibe um alerta gráfico de inconsistência para o motorista
    iv. Caso de uso é encerrado

---

## Requisitos Especiais

* O diagnóstico gerado deve ser exibido em componentes redimensionáveis dedicados, prevenindo quebras de layout visuais em laudos muito extensos.
* A aplicação desktop deve interagir em tempo de execução com o driver JDBC do SQLite configurado no Maven[cite: 2].
* Veículos das classes `CarroBateria` e `CarroMotor` devem implementar obrigatoriamente a interface `IVerificavel` para que o polimorfismo seja aceito nas rotinas de busca.

---

## Regras de Negócio

* **RN01:** Todo veículo deve herdar da classe abstrata mãe `Carro`[cite: 2].
* **RN02:** O mapeamento de herança polimórfica das subclasses (`CarroBateria` e `CarroMotor`) é persistido no SQLite usando uma estrutura de tabela única com coluna discriminadora gerenciada internamente pela arquitetura de dados[cite: 2].
* **RN03:** O histórico de diagnósticos de um Cliente é atrelado à sua chave primária relacional no ato de salvamento do HistoricoDAO, blindando as consultas futuras do Marketplace contra views vazias ou dados órfãos[cite: 2].