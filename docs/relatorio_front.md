[Relatorio_Frontend_Pedro_Victor.md](https://github.com/user-attachments/files/29665403/Relatorio_Frontend_Pedro_Victor.md)
# Relatório Individual de Conclusão de Projeto: Pedro Victor

**Cargo Cadastrado:** Desenvolvedor Frontend (UI/UX Engineer)

---

## I. Detalhamento do Escopo Técnico e Atribuições Consolidadas

### Concepção da Interface Desktop com JavaFX
Assumi a responsabilidade de migrar a experiência do usuário da antiga interface de terminal para um ambiente gráfico estruturado em abas dinâmicas, utilizando o framework JavaFX para dar ao software uma identidade profissional de sistema de gerenciamento de oficinas.

### Estilização e Identidade Visual (CSS)
Projetei o design system do aplicativo através da criação e manutenção de folhas de estilo globais em CSS, definindo padrões de cores, tipografia, efeitos de foco em inputs e tabelas interativas.

### Refatoração de Usabilidade (UX)
Atuei diretamente na resolução de problemas críticos de acessibilidade e design apontados em testes manuais, focando na aplicação de técnicas de contraste duplo em campos de texto e na formatação flexível de dados.

---

## II. Mapeamento das Entregas e Contribuições no Código-Fonte

### Gerenciador de Telas Principal (`MainLayout.java`)
Desenvolvi o contêiner estrutural da aplicação, dividindo o software em um painel esquerdo estático de controle de abas e um painel central dinâmico que renderiza as views de cadastro, diagnóstico e histórico sob demanda.

### Filtros de Estilo e Acessibilidade (`styles.css`)
Codifiquei a classe personalizada `.campo-sintoma` para forçar o contraste rigoroso de texto escuro sobre fundo claro no campo de preenchimento de sintomas, solucionando o bug de legibilidade em telas de alto brilho.

### Exibição de Dados Flexíveis (`HistoricoView.java`)
Configurei os componentes de tabela (`TableView`) aplicando propriedades de wrap text para permitir que laudos técnicos extensos realizassem quebra automática de linha, evitando qualquer tipo de corte visual de informação.

---

## III. Insights de Engenharia e Desafios Superados

### Insight de Acessibilidade Visual
Interfaces que operam com temas mistos sofrem com a herança indesejada de CSS do JavaFX. Forçar regras duplas de contraste diretamente nos nós de controle injetados garante que o usuário consiga preencher laudos e sintomas de forma legível em qualquer monitor.

### Controle de Cascata CSS
Meu principal desafio foi neutralizar o comportamento do JavaFX que aplicava regras de componentes globais dentro de contêineres filhos específicos, quebrando o alinhamento das tabelas. Superei o problema refinando os seletores de ID e aplicando regras estritas de escopo no arquivo CSS.

---

## IV. Limitações Identificadas e Plano de Melhorias Futuras

### Dimensionamento Rígido de Janelas
Embora a interface atual respeite as proporções de contraste e legibilidade, o layout das janelas modais de diálogo utiliza propriedades de tamanho preferencial estático. Uma melhoria futura consistirá na injeção de bindings dinâmicos para tornar a interface 100% responsiva a redimensionamentos manuais ou monitores Ultrawide.
