FATEC IPIRANGA "PASTOR ENÉAS TOGNINI" • LINGUAGEM DE PROGRAMAÇÃO I (2026.2)  
Proposta Técnica de Sistema (E0) 

Documento de Especificação de Requisitos e Planejamento Incremental 

Aluno(a): Bruno Moncayo de Camargo

RA: 2040482612035 

Tema Sorteado: Sistema de Controle de Estoque

1\. Apresentação e Contextualização do Tema 

O presente documento estabelece a proposta técnica para o desenvolvimento do sistema semestral da disciplina de Linguagem de Programação I. O domínio escolhido para este projeto é o Sistema de Controle de Estoque, estruturado para atender às demandas operacionais de estabelecimentos de pequeno porte focado em comércio de produtos não pereciveis

O objetivo é automatizar o cadastro de animais, o controle do estoque do estabelecimento, permitindo controlar produtos, verificar quantidades e mover os produtos do estoque , evoluindo de forma incremental ao longo do semestre acadêmico. 

2\. Entidade Central e Atributos Mínimos 

A arquitetura de dados orientada a objetos simplificada do sistema baseia-se na entidade central Produto, contendo os seguintes atributos fundamentais: 

código (int): identificador numerico do produto no sistema

nome (string): nome para identificar o produto

quantidade em estoque (int): indicador de quantidade no sistema

preço unitário (double): preço das unidades de cada produto

categoria (string): categoria que cada produto se encontra 

3\. Escopo e Diretrizes de Implementação 

Orientações Gerais: O sistema será desenvolvido em linguagem Java, seguindo estritamente as regras de modularização, uso correto de estruturas de dados e versionamento contínuo via GitHub, conforme especificado no regulamento da disciplina. 

4\. Requisitos Funcionais e Cronograma de Entregas 

O sistema será construído de forma modular e incremental, dividindo-se nas cinco etapas previstas no cronograma oficial da disciplina: 

| Etapa  | Conceito Principal  | Funcionalidade Descrita |
| :---- | :---- | :---- |
| E1  | Vetores (Arrays) | cadastro de produtos em vetores paralelos ou vetor de objetos simples; busca por código; produto de maior/menor preço; valor total do estoque.  |
| E2  | Matrizes | matriz de movimentações mensais (linhas \= produtos, colunas \= meses), com totais por produto e por mês. |
| E3  | Strings e Validação | validação do código do produto (formato fixo definido pelo aluno) e relatório formatado de estoque baixo (abaixo de um limite). |
| E4  | Métodos e Modularização | todas as operações acima como métodos reutilizáveis, com parâmetros e retorno, sem lógica duplicada no main. |
| E5  | Manipulação de Arquivos | estoque salvo em arquivo texto e recarregado automaticamente ao iniciar o programa. |

5\. Repositório e Padrão de Versionamento 

O projeto será versionado em um repositório individual privado no GitHub, configurado com o docente como colaborador, seguindo estritamente a nomenclatura institucional: 

Nome do Repositório: fatec-ipiranga-lpi-2026-2-2040482612035-Camargo

Padrão de Arquivos Java: 2040482612035\_BrunoCamargo\_Atividade05\_Seq\[N\].java 

Fluxo de Trabalho: Um commit dedicado por entrega, acompanhado de tag imutável correspondente (ex: git tag E1 && git push origin E1), garantindo a evidência da evolução real do código. 

6\. Considerações Finais 

Esta proposta técnica consolida o planejamento inicial do desenvolvimento do software. O escopo apresentado atende integralmente aos critérios da rubrica de avaliação, assegurando a robustez pedagógica e técnica exigida para a aprovação na disciplina de Linguagem de Programação I. 