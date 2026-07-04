\# Relatório Individual de Conclusão de Projeto

\## Segunda Etapa do Projeto



\*\*Aluno:\*\* Henrique Brito  

\*\*Cargo:\*\* Líder Técnico (Tech Lead)  

\*\*Disciplina:\*\* Programação Orientada a Objetos  

\*\*Projeto:\*\* Sistema Desktop de Gerenciamento Automotivo  

\*\*Tecnologias Utilizadas:\*\* Java 21, JavaFX, Maven, SQLite, Git e GitHub



\---



\# 1. Introdução



Durante a segunda etapa do projeto permaneci atuando como \*\*Líder Técnico (Tech Lead)\*\* da equipe, assumindo responsabilidades relacionadas tanto à organização do desenvolvimento quanto à implementação de componentes fundamentais da arquitetura da aplicação.



Além da supervisão do fluxo de trabalho da equipe, participei diretamente da evolução técnica do sistema, auxiliando na migração da aplicação de uma arquitetura baseada em terminal para uma aplicação Desktop utilizando \*\*JavaFX\*\*, organizando o ambiente de desenvolvimento através do \*\*Apache Maven\*\* e implementando o mecanismo responsável pelo gerenciamento da sessão do usuário.



As atividades realizadas tiveram como principal objetivo garantir que todos os integrantes trabalhassem sobre uma mesma base tecnológica, reduzindo conflitos durante a integração do código e permitindo uma evolução organizada do projeto.



\---



\# 2. Atribuições Exercidas



\## 2.1 Gerência de Configuração e DevOps



Fiquei responsável por administrar toda a estrutura de desenvolvimento da equipe utilizando Git e GitHub.



Entre minhas responsabilidades estiveram:



\- organização do fluxo de branches;

\- acompanhamento dos Pull Requests;

\- realização de Code Reviews;

\- integração das funcionalidades desenvolvidas pelos integrantes;

\- manutenção da estabilidade da branch principal (main);

\- auxílio na resolução de conflitos durante merges.



Essa organização permitiu que o projeto evoluísse de forma colaborativa, minimizando perdas de código e facilitando a integração contínua das funcionalidades implementadas.



\---



\## 2.2 Arquitetura do Projeto utilizando Maven



Outra responsabilidade assumida foi a configuração da infraestrutura do projeto utilizando o \*\*Apache Maven\*\*.



Através do arquivo `pom.xml` foram definidos:



\- versão do Java utilizada (JDK 21);

\- gerenciamento automático das dependências;

\- configuração do JavaFX;

\- integração do driver SQLite;

\- padronização do processo de compilação;

\- configuração do plugin responsável pela execução da aplicação.



Essa padronização eliminou diversos problemas de incompatibilidade entre os ambientes dos integrantes da equipe, tornando o processo de desenvolvimento muito mais consistente.



\---



\## 2.3 Desenvolvimento do Gerenciador de Sessão



Também fui responsável pela implementação do mecanismo de autenticação da aplicação.



Foi desenvolvida a classe `SessionManager`, responsável por centralizar todas as informações referentes ao usuário autenticado.



As principais funcionalidades implementadas foram:



\- autenticação do usuário;

\- armazenamento temporário da sessão;

\- disponibilização dos dados para as demais telas;

\- encerramento seguro da sessão;

\- limpeza dos dados em memória durante o logout.



Esse componente evitou que diferentes telas precisassem trocar objetos diretamente entre si, reduzindo o acoplamento entre os módulos da aplicação.



\---



\# 3. Principais Contribuições Técnicas



\## Configuração do Projeto (pom.xml)



Realizei toda a configuração inicial do projeto Maven, incluindo:



\- definição do compilador Java 21;

\- inclusão das bibliotecas JavaFX;

\- integração do driver JDBC para SQLite;

\- configuração do plugin de execução do JavaFX;

\- organização da estrutura de build do projeto.



Essa configuração tornou possível que qualquer integrante pudesse clonar o repositório e executar o sistema com poucas etapas de configuração.



\---



\## Implementação do SessionManager



Foi criada uma classe responsável pelo gerenciamento centralizado da sessão do usuário.



Essa implementação disponibilizou métodos como:



\- `login(Cliente cliente)`

\- `logout()`

\- recuperação do usuário autenticado

\- verificação do estado da sessão



Essa arquitetura simplificou a comunicação entre as telas do sistema e tornou o código mais organizado.



\---



\## Organização do Ambiente de Desenvolvimento



Além da implementação de código, participei da organização da estrutura geral do projeto, auxiliando na definição da arquitetura utilizada durante a segunda etapa.



Foram padronizados:



\- organização das pastas;

\- dependências;

\- estrutura Maven;

\- fluxo de integração do código;

\- boas práticas de versionamento.



\---



\# 4. Desafios Técnicos Encontrados



Durante o desenvolvimento alguns desafios precisaram ser solucionados.



\## Migração para JavaFX



A maior mudança da segunda etapa foi a migração de uma aplicação baseada em terminal para uma aplicação Desktop utilizando JavaFX.



Essa mudança exigiu uma reorganização completa da arquitetura do sistema, principalmente no gerenciamento das informações compartilhadas entre diferentes telas.



A criação do `SessionManager` foi fundamental para resolver esse problema.



\---



\## Compatibilidade entre Ambientes



Outro desafio importante foi garantir que todos os integrantes conseguissem executar corretamente o projeto em seus computadores.



Para isso foi necessário configurar corretamente:



\- plugins Maven;

\- dependências JavaFX;

\- bibliotecas SQLite;

\- parâmetros de compilação.



Após essa configuração o processo de execução tornou-se praticamente idêntico para toda a equipe.



\---



\# 5. Conhecimentos Adquiridos



Durante esta etapa do projeto adquiri experiência prática em diversos assuntos importantes para o desenvolvimento de software.



Entre eles destacam-se:



\- Git Flow;

\- Code Review;

\- gerenciamento de branches;

\- Apache Maven;

\- JavaFX;

\- arquitetura Desktop;

\- gerenciamento de dependências;

\- SQLite;

\- gerenciamento de sessão;

\- organização de projetos Java;

\- integração contínua utilizando GitHub.



Além dos conhecimentos técnicos, a experiência como Líder Técnico permitiu desenvolver habilidades relacionadas à coordenação da equipe, revisão de código e tomada de decisões arquiteturais.



\---



\# 6. Limitações Identificadas



Apesar dos resultados alcançados, algumas limitações foram identificadas durante o desenvolvimento.



Atualmente o processo de autenticação realiza a validação diretamente utilizando os dados armazenados na base SQLite.



Embora essa abordagem seja suficiente para fins acadêmicos, ela não atende aos requisitos de segurança esperados em uma aplicação de produção.



\---



\# 7. Melhorias Futuras



Como evolução natural do projeto, proponho a implementação das seguintes melhorias:



\- autenticação utilizando hash criptográfico (BCrypt ou PBKDF2);

\- criptografia das credenciais;

\- gerenciamento de permissões por perfil de usuário;

\- persistência segura da sessão;

\- melhoria da arquitetura utilizando injeção de dependências;

\- implementação de testes automatizados;

\- utilização de banco de dados servidor (PostgreSQL ou MySQL);

\- integração com serviços em nuvem.



Essas melhorias aproximariam o sistema de padrões utilizados em aplicações profissionais.



\---



\# 8. Considerações Finais



Minha atuação durante a segunda etapa concentrou-se tanto na liderança técnica quanto na implementação de componentes estruturais do projeto.



As contribuições realizadas envolveram desde a organização do ambiente de desenvolvimento até a implementação de mecanismos fundamentais para o funcionamento da aplicação Desktop.



A configuração do Maven, a implementação do gerenciamento de sessão e a administração do fluxo de desenvolvimento contribuíram diretamente para a estabilidade do projeto e para a integração do trabalho realizado pelos demais integrantes.



Além do crescimento técnico obtido durante o desenvolvimento, a experiência fortaleceu competências relacionadas à liderança, organização de equipes, arquitetura de software e boas práticas de engenharia de software, conhecimentos que certamente serão aplicados em projetos futuros.

