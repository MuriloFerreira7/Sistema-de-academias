# Trabalho_LP2_3Bimestre
Sistema de Gestão de Academias

Este projeto é um sistema de gerenciamento para redes de academias, desenvolvido em Java Orientado a Objetos com MySQL como banco de dados. Ele permite que diferentes unidades de uma mesma rede executem operações de cadastro, consulta e manutenção de informações sem precisar acessar diretamente o SGBD. O objetivo é fornecer um sistema funcional, padronizado e fácil de operar, que atenda às necessidades do dia a dia das academias.

Tecnologias Utilizadas

Java (Programação Orientada a Objetos)

MySQL

MySQL Workbench (SGBD utilizado no desenvolvimento)

Estrutura do Projeto
academias/
└── src/
├── main/
│ ├── java/academias/
│ │ ├── controller/
│ │ ├── model/
│ │ ├── view/
│ │ │ └── Main.java
│ │ └── ...
│ └── resources/
│ ├── diagrama_de_classes.png (ou .jpg)
│ ├── requisitos.pdf
│ ├── casos_de_uso.pdf
│ └── modelo.sql

Descrição dos principais arquivos

Main.java (em academias/src/main/java/academias/view): ponto de entrada da aplicação. Controla menus e navegação entre opções. Chama o CRUD.java.

CRUD.java: contém as operações de interação direta com o usuário, acionando os controllers, que por sua vez chamam os DAOs.

resources/: contém diagrama de classes, requisitos, casos de uso e o arquivo modelo.sql com a modelagem do banco.

Sobre o Sistema
O sistema foi desenvolvido para auxiliar a gestão diária de uma rede de academias. Cada unidade pode utilizar o sistema de forma independente, porém todas compartilham informações essenciais por meio do mesmo banco de dados. Dessa forma, o sistema mantém um funcionamento padronizado entre as unidades, garantindo consistência nos registros.

Pontos importantes:

O usuário NÃO precisa acessar o MySQL Workbench: todas as operações (inserir, remover, consultar, atualizar) são feitas pelo sistema via DAOs.

Áreas e exercícios são padronizados entre todas as unidades; não é permitido ter conjuntos de exercícios diferentes para a mesma área em unidades distintas.

O sistema foi desenhado para ficar ativo e disponível para operações enquanto as unidades o utilizam.

Como Executar

Abra o projeto na sua IDE de preferência.

Certifique-se de que o MySQL está rodando e que o esquema do banco foi criado usando o arquivo modelo.sql (local: academias/src/main/resources/modelo.sql).

Navegue até academias/src/main/java/academias/view/Main.java.

Execute Main.java para iniciar o sistema.

Objetivo Geral
Fornecer uma ferramenta simples, funcional e organizada para o gerenciamento de academias, reunindo em um único ambiente as funcionalidades principais para cadastro, consulta e controle, sem exigir acesso direto ao SGBD e garantindo consistência entre unidades da rede.