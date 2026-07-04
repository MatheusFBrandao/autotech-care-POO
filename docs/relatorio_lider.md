\# RELATÓRIO INDIVIDUAL DE CONCLUSÃO DE PROJETO



\## Disciplina

Projeto Integrador



\## Aluno

\*\*Henrique Brito\*\*



\## Cargo

\*\*Líder Técnico (Tech Lead)\*\*



\---



\# 1. Introdução



Durante a segunda etapa do desenvolvimento do projeto, atuei como Líder Técnico (Tech Lead), sendo responsável pela definição da arquitetura técnica da aplicação, organização do ambiente de desenvolvimento, configuração das ferramentas utilizadas pela equipe e implementação de funcionalidades essenciais para o funcionamento do sistema.



Além do desenvolvimento de código, também participei da padronização do projeto, da revisão técnica das implementações realizadas pelos integrantes e da integração das contribuições na versão principal da aplicação.



\---



\# 2. Atribuições Exercidas



\## 2.1 Gerência de Configuração e DevOps



Assumi a responsabilidade pela organização do fluxo de desenvolvimento utilizando GitHub e Git Flow, garantindo uma estrutura organizada para evolução do projeto.



As principais atividades desenvolvidas foram:



\- Organização das branches do projeto;

\- Revisão técnica de Pull Requests;

\- Validação das alterações antes da integração com a branch principal (main);

\- Padronização do fluxo de desenvolvimento da equipe;

\- Controle da estabilidade do repositório.



Essa organização permitiu que o desenvolvimento ocorresse de maneira simultânea entre os integrantes sem comprometer a integridade do código.



\---



\## 2.2 Arquitetura do Projeto utilizando Maven



Outra responsabilidade importante foi estruturar todo o ambiente de desenvolvimento utilizando Apache Maven.



A configuração realizada permitiu:



\- Padronização das dependências;

\- Automatização do processo de compilação;

\- Configuração do JavaFX;

\- Integração do banco SQLite;

\- Compatibilidade entre os ambientes dos integrantes.



O arquivo \*\*pom.xml\*\* tornou-se o ponto central da configuração do projeto, evitando incompatibilidades de bibliotecas e reduzindo problemas de configuração entre diferentes computadores.



\---



\## 2.3 Gerenciamento de Sessão



Também fui responsável pela implementação da arquitetura de gerenciamento de sessão da aplicação.



Foi desenvolvida uma classe responsável por manter o usuário autenticado durante toda a utilização do sistema.



Essa implementação trouxe diversas vantagens:



\- Centralização do usuário logado;

\- Menor acoplamento entre telas;

\- Facilidade de manutenção;

\- Organização da arquitetura;

\- Compartilhamento seguro das informações do usuário.



\---



\# 3. Principais Implementações



\## Configuração do pom.xml



Durante esta etapa configurei completamente o ambiente Maven da aplicação.



Entre as principais configurações realizadas destacam-se:



\- Definição da versão JDK 21;

\- Configuração do JavaFX 21;

\- Inclusão do JavaFX Controls;

\- Inclusão do JavaFX FXML;

\- Configuração do SQLite JDBC;

\- Configuração do plugin responsável pela execução da aplicação.



Essas configurações passaram a ser utilizadas por toda a equipe durante o desenvolvimento.



\---



\## Implementação do SessionManager



Foi criada uma classe responsável pelo gerenciamento centralizado da sessão.



Entre as funcionalidades implementadas destacam-se:



\- Login do usuário;

\- Logout;

\- Recuperação do usuário autenticado;

\- Controle do estado da aplicação;

\- Limpeza das informações da sessão.



Essa implementação facilitou significativamente a comunicação entre as telas do sistema Desktop.



\---



\# 4. Contribuições Arquiteturais



Além das implementações diretamente relacionadas ao código, participei das decisões de arquitetura do projeto.



Entre elas destacam-se:



\- Definição da organização dos pacotes;

\- Padronização do projeto Maven;

\- Organização da estrutura Desktop utilizando JavaFX;

\- Integração entre Front-end e Back-end;

\- Revisão técnica das implementações da equipe.



Essas atividades contribuíram para manter o projeto organizado e facilitaram futuras expansões da aplicação.



\---



\# 5. Principais Desafios



\## Migração para JavaFX



O maior desafio encontrado durante a segunda etapa foi transformar um sistema inicialmente desenvolvido para execução em terminal em uma aplicação Desktop baseada em JavaFX.



Essa mudança exigiu:



\- reorganização da arquitetura;

\- adaptação das classes;

\- criação de um mecanismo de sessão;

\- separação entre interface gráfica e regras de negócio.



\---



\## Configuração do Ambiente



Outro desafio importante foi garantir que todos os integrantes conseguissem executar corretamente o projeto.



Foram realizados diversos ajustes no Maven até que fosse possível executar o JavaFX de forma padronizada em todos os computadores da equipe.



\---



\# 6. Conhecimentos Adquiridos



Durante esta etapa aprofundei meus conhecimentos em:



\- Apache Maven;

\- JavaFX;

\- SQLite;

\- JDBC;

\- Organização de projetos Java;

\- Arquitetura Desktop;

\- Controle de versão utilizando Git;

\- Revisão de código;

\- Liderança técnica;

\- Integração entre módulos.



Também desenvolvi habilidades relacionadas ao gerenciamento de equipes de desenvolvimento e organização do fluxo de trabalho.



\---



\# 7. Limitações Encontradas



Embora a aplicação tenha alcançado os objetivos propostos, algumas limitações ainda permanecem.



A principal delas está relacionada ao sistema de autenticação.



Atualmente as credenciais são verificadas diretamente na base de dados, sem utilização de mecanismos de criptografia.



Essa abordagem atende aos objetivos acadêmicos, porém não seria adequada para um ambiente de produção.



\---



\# 8. Melhorias Futuras



Como evolução do projeto, considero importantes as seguintes implementações:



\- utilização de BCrypt para armazenamento seguro de senhas;

\- implementação de diferentes níveis de permissão;

\- persistência de sessão;

\- autenticação mais robusta;

\- modularização da arquitetura;

\- melhoria na separação entre camadas da aplicação;

\- ampliação da cobertura de testes.



Essas melhorias aproximariam o projeto das práticas utilizadas em aplicações profissionais.



\---



\# 9. Considerações Finais



Minha participação na segunda etapa do projeto foi voltada principalmente para a liderança técnica, organização da infraestrutura do sistema e desenvolvimento de componentes fundamentais para a aplicação.



Além das implementações realizadas, procurei garantir a qualidade do código produzido pela equipe por meio da revisão técnica das alterações, da organização do repositório e da padronização da arquitetura.



A experiência proporcionou um aprofundamento significativo em desenvolvimento Java Desktop utilizando JavaFX, gerenciamento de dependências com Maven, integração com banco de dados SQLite e utilização de boas práticas de desenvolvimento colaborativo.



Também contribuiu para o desenvolvimento de competências relacionadas à liderança técnica, tomada de decisões arquiteturais e coordenação do fluxo de desenvolvimento em equipe, conhecimentos que certamente serão importantes para projetos futuros e para minha formação como Engenheiro da Computação.

