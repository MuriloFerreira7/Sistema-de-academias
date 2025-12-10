package academias.view;

import java.util.Scanner;

import academias.model.Academia;
import academias.model.Aluno;
import academias.model.Area;

public class Main {
    final static Scanner LER = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            CRUD.limparTela();
            System.out.println("o que você deseja fazer?");
            System.out.println("1-gerenciar dados");
            System.out.println("2-consultar dados");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            CRUD.limparTela();
            switch (caso) {
                case 1 -> gerenciarDados();
                case 2 -> consultarDados();
                case 3 -> {
                    return;
                }
            }
        }
    }

    public static void consultarDados() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja consultar?");
            System.out.println("1-academias");
            System.out.println("2-alunos");
            System.out.println("3-funcionarios");
            System.out.println("4-Areas");
            System.out.println("5-exercicios");
            System.out.println("6-fechar");
            int caso = lerOpcaoMenu(1, 6);
            switch (caso) {
                case 1 -> consultarAcademias();
                case 2 -> consultarAlunos();
                case 3 -> consultarFuncionarios();
                case 4 -> consultarAreas();
                case 5 -> consultarExercicios();
                case 6 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarExercicios() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você eseja consultar?");
            System.out.println("1-listar todos os exercicios");
            System.out.println("2-fechar");
            int caso = lerOpcaoMenu(1, 2);
            switch(caso) {
                case 1 -> CRUD.listarExercicios();
                case 2 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAreas() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja consultar?");
            System.out.println("1-listar todas as areas");
            System.out.println("2-consultar dados de uma area existente");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.listarAreas();
                case 2 -> consultarAreaExistente();
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAreaExistente() {
        CRUD.limparTela();
        System.out.println("Qual area você deseja consultar?");
        Area area = CRUD.buscarArea();
        CRUD.limparTela();
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja consultar?");
            System.out.println("1-listar exercicios");
            System.out.println("2-fechar");
            int caso = lerOpcaoMenu(1, 2);
            switch(caso) {
                case 1 -> CRUD.listarExercicios(area);
                case 2 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarFuncionarios() {
        while(true) {
            CRUD.limparTela();
            System.out.println("o que você deseja consultar?");
            System.out.println("1-listar todos os funcionários");
            System.out.println("2-fechar");
            int caso = lerOpcaoMenu(1, 2);
            switch(caso) {
                case 1 -> CRUD.listarFuncionarios();
                case 2 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAlunos() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja consultar?");
            System.out.println("1-listar todos os alunos");
            System.out.println("2-consultar dados de um aluno existente");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.listarAlunos();
                case 2 -> consultarAlunoExistente();
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAlunoExistente() {
        CRUD.limparTela();
        System.out.println("Escolha um aluno para consultar!");
        Aluno aluno = CRUD.buscarAluno();
        CRUD.limparTela();
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja consultar?");
            System.out.println("1-listar advertencias");
            System.out.println("2-listar avaliações físicas");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.listarAdvertencias(aluno);
                case 2 -> CRUD.listarAvaliacaoFisicas(aluno);
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAcademias() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que deseja consultar?");
            System.out.println("1-listar academias");
            System.out.println("2-consultar dados de uma academia existente");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.listarAcademias();
                case 2 -> consultarAcademiaExistente();
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void consultarAcademiaExistente() {
        CRUD.limparTela();
        System.out.println("Escolha uma academia para consultar!");
        Academia academia = CRUD.buscarAcademia();
        CRUD.limparTela();
        while (true) { 
            CRUD.limparTela();
            System.out.println("O que você deseja consultar na academia " + academia.getNome() + "?");
            System.out.println("1-listar alunos");
            System.out.println("2-listar funcionarios");
            System.out.println("3-listar areas");
            System.out.println("4-fechar");
            int caso = lerOpcaoMenu(1, 4);
            switch(caso) {
                case 1 -> CRUD.listarAlunos(academia);
                case 2 -> CRUD.listarFuncionarios(academia);
                case 3 -> CRUD.listarAreas(academia);
                case 4 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarDados() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja gerenciar?");
            System.out.println("1-academias");
            System.out.println("2-alunos");
            System.out.println("3-funcionarios");
            System.out.println("4-Areas");
            System.out.println("5-exercicios");
            System.out.println("6-fechar");
            int caso = lerOpcaoMenu(1, 6);
            switch (caso) {
                case 1 -> gerenciarAcademias();
                case 2 -> gerenciarAlunos();
                case 3 -> gerenciarFuncionarios();
                case 4 -> gerenciarAreas();
                case 5 -> gerenciarExercicios();
                case 6 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarExercicios() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer?");
            System.out.println("1-cadastrar exercicio");
            System.out.println("2-remover exercicio");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.cadastrarExercicio();
                case 2 -> CRUD.removerExercicio();
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAreas() {
        while(true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer?");
            System.out.println("1-cadastrar Area");
            System.out.println("2-remover area");
            System.out.println("3-gerenciar dados de uma area existente");
            System.out.println("4-fechar");
            int caso = lerOpcaoMenu(1, 4);
            switch(caso) {
                case 1 -> CRUD.cadastrarArea();
                case 2 -> CRUD.removerArea();
                case 3 -> gerenciarAreaExistente();
                case 4 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAreaExistente() {
        CRUD.limparTela();
        System.out.println("Qual area você deseja gerenciar?");
        Area area = CRUD.buscarArea();
        CRUD.limparTela();
        while (true) { 
            CRUD.limparTela();
            System.out.println("O que você deseja fazer na area " + area.getNome());
            System.out.println("1-adicionar exercicio");
            System.out.println("2-remover exercicio");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch(caso) {
                case 1 -> CRUD.adicionarExercicio(area);
                case 2 -> CRUD.removerExercicio(area);
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAcademias() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer?");
            System.out.println("1-cadastrar Academia");
            System.out.println("2-remover academia");
            System.out.println("3-Gerenciar dados de uma academia existente");
            System.out.println("4-fechar");
            int caso = lerOpcaoMenu(1, 4);
            switch (caso) {
                case 1 -> CRUD.cadastrarAcademia();
                case 2 -> CRUD.removerAcademia();
                case 3 -> gerenciarAcademiaExistente();
                case 4 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAcademiaExistente() {
        CRUD.limparTela();
        System.out.println("Escolha uma academia para gerenciar!");
        Academia academia = CRUD.buscarAcademia();
        CRUD.limparTela();
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer na academia " + academia.getNome() + "?");
            System.out.println("1-adicionar aluno");
            System.out.println("2-adicionar funcionario");
            System.out.println("3-remover aluno");
            System.out.println("4-remover funcionario");
            System.out.println("5-adicionar area");
            System.out.println("6-remover area");
            System.out.println("7-fechar");
            int caso = lerOpcaoMenu(1, 7);
            switch (caso) {
                case 1 -> CRUD.adicionarAluno(academia);
                case 2 -> CRUD.adicionarFuncionario(academia);
                case 3 -> CRUD.removerAluno(academia);
                case 4 -> CRUD.removerFuncionario(academia);
                case 5 -> CRUD.adicionarArea(academia);
                case 6 -> CRUD.removerArea(academia);
                case 7 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAlunos() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer?");
            System.out.println("1-cadastrar aluno");
            System.out.println("2-remover aluno");
            System.out.println("3-gerenciar dados de um(a) aluno(a) existente");
            System.out.println("4-fechar");
            int caso = lerOpcaoMenu(1, 4);
            switch (caso) {
                case 1 -> CRUD.cadastrarAluno();
                case 2 -> CRUD.removerAluno();
                case 3 -> gerenciarAlunoExistente();
                case 4 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarAlunoExistente() {
        CRUD.limparTela();
        System.out.println("Escolha um aluno para gerenciar!");
        Aluno aluno = CRUD.buscarAluno();
        CRUD.limparTela();
        while (true) {    
            CRUD.limparTela();
            System.out.println("O que você deseja gerenciar no aluno " + aluno.getNome() + "?");
            System.out.println("1-adicionar avaliação física");
            System.out.println("2-adicionar advertencia");
            System.out.println("3-remover avaliação fisica");
            System.out.println("4-remover advertencia");
            System.out.println("5-fechar");
            int caso = lerOpcaoMenu(1, 5);
            switch (caso) {
                case 1 -> CRUD.adicionarAvaliacaoFisica(aluno);
                case 2 -> CRUD.adicionarAdvertencia(aluno);
                case 3 -> CRUD.removerAvaliacaoFisica(aluno);
                case 4 -> CRUD.removerAdvertencia(aluno);
                case 5 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static void gerenciarFuncionarios() {
        while (true) {
            CRUD.limparTela();
            System.out.println("O que você deseja fazer?");
            System.out.println("1-cadastrar funcionario");
            System.out.println("2-remover funcionario");
            System.out.println("3-fechar");
            int caso = lerOpcaoMenu(1, 3);
            switch (caso) {
                case 1 -> CRUD.cadastrarFuncionario();
                case 2 -> CRUD.removerFuncionario();
                case 3 -> {
                    CRUD.limparTela();
                    return;
                }
            }
        }
    }

    public static int lerOpcaoMenu(int min, int max) {
        int opcao = -1;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print("Digite a opção desejada: ");
                opcao = LER.nextInt();
                if (opcao >= min && opcao <= max) {
                    valido = true;
                } else {
                    System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Digite um número válido!");
                LER.nextLine();
            }
        }
        return opcao;
    }
}
