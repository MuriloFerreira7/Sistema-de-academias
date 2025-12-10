package academias.view;

import java.util.ArrayList;
import java.util.Scanner;

import academias.controller.AcademiaController;
import academias.controller.Academia_AlunoController;
import academias.controller.Academia_AreaController;
import academias.controller.Academia_FuncionarioController;
import academias.controller.AdvertenciaController;
import academias.controller.AlunoController;
import academias.controller.AreaController;
import academias.controller.Area_ExercicioController;
import academias.controller.AvaliacaoFisicaController;
import academias.controller.ExercicioController;
import academias.controller.FuncionarioController;
import academias.model.Academia;
import academias.model.Advertencia;
import academias.model.Aluno;
import academias.model.Area;
import academias.model.AvaliacaoFisica;
import academias.model.Exercicio;
import academias.model.Funcionario;

public class CRUD {

    final static Scanner LER = new Scanner(System.in);

    public static void removerExercicio() {
        limparTela();
        System.out.println("Qual exercicio você deseja remover?");
        Exercicio exercicio = buscarExercicio();
        limparTela();
        ExercicioController exercicioController = new ExercicioController();
        exercicioController.removerExercicio(exercicio.getId());
        System.out.println("Sucesso ao remover exercicio!");
    }

    public static void cadastrarExercicio() {
        limparTela();
        String nome = lerCampoObrigatorio("Nome do exercicio: ");
        limparTela();
        String conjuntoMuscularAlvo = lerCampoObrigatorio("conjunto muscular alvo do exercicio: ");
        limparTela();
        String nivelDeDificuldade = lerCampoObrigatorio("Nive de dificuldade do exercicio: ");
        limparTela();
        Exercicio exercicio = new Exercicio(nome, conjuntoMuscularAlvo, nivelDeDificuldade);
        ExercicioController exercicioController = new ExercicioController();
        exercicioController.inserirExercicio(exercicio);
        System.out.println("Exercicio cadastrado com sucesso! o id do exercicio é " + exercicio.getId());
    }

    public static void removerExercicio(Area area) {
        limparTela();
        System.out.println("qual exercicio você deseja remover da area " + area.getNome() + "?");
        Exercicio exercicio = buscarExercicio();
        limparTela();
        Area_ExercicioController area_ExercicioController = new Area_ExercicioController();
        area_ExercicioController.removerExercicio_Area(exercicio.getId(), area.getId());
        System.out.println("exercicio removido com sucesso!");
    }

    public static void adicionarExercicio(Area area) {
        limparTela();
        System.out.println("qual exercicio você deseja adicionar a area " + area.getNome() + "?");
        Exercicio exercicio = buscarExercicio();
        limparTela();
        Area_ExercicioController area_ExercicioController = new Area_ExercicioController();
        area_ExercicioController.inserirExercicio_Area(exercicio, area);
        System.out.println("exercicio adicionado com sucesso!");
    }

    public static Exercicio buscarExercicio() {
        ExercicioController exercicioController = new ExercicioController();
        ArrayList<Exercicio> exercicios = exercicioController.listarExercicios();
        for (int i = 0; i < exercicios.size(); i++) {
            System.out.printf("%d - nome: %s | id: %d\n", (i + 1), exercicios.get(i).getNome(), exercicios.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > exercicios.size());
        return exercicios.get((caso - 1));
    }

    public static void removerAvaliacaoFisica(Aluno aluno) {
        limparTela();
        System.out.println("Qual avaliação física deseja remover de " + aluno.getNome() + "?");
        AvaliacaoFisica avaliacaoFisica = buscarAvaliacaoFisica(aluno);
        limparTela();
        AvaliacaoFisicaController avaliacaoFisicaController = new AvaliacaoFisicaController();
        avaliacaoFisicaController.removerAvaliacaoFisica(avaliacaoFisica.getId());
        System.out.println("Avaliação física removida com suvesso!");
    }

    public static AvaliacaoFisica buscarAvaliacaoFisica(Aluno aluno) {
        AvaliacaoFisicaController avaliacaoFisicaController = new AvaliacaoFisicaController();
        ArrayList<AvaliacaoFisica> avaliacoesFisicas = avaliacaoFisicaController.listarAvaliacaoFisicas(aluno);
        for (int i = 0; i < avaliacoesFisicas.size(); i++) {
            System.out.printf("%d - peso: %s | id: %d\n", (i + 1), avaliacoesFisicas.get(i).getPeso(), avaliacoesFisicas.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > avaliacoesFisicas.size());
        return avaliacoesFisicas.get((caso - 1));
    }

    public static void adicionarAvaliacaoFisica(Aluno aluno) {
        limparTela();
        String bracoEsquerdo = lerCampoObrigatorio("braço esquerdo do aluno(cm): ");
        limparTela();
        String bracoDireito = lerCampoObrigatorio("braço direito do aluno(cm): ");
        limparTela();
        String pernaEsquerda = lerCampoObrigatorio("perna esquerda do aluno(cm): ");
        limparTela();
        String pernaDireito = lerCampoObrigatorio("perna direita do aluno(cm): ");
        limparTela();
        String cintura = lerCampoObrigatorio("cintura do aluno(cm): ");
        limparTela();
        String abdomen = lerCampoObrigatorio("abdomen do aluno(Cm): ");
        limparTela();
        String busto = lerCampoObrigatorio("busto do aluno(cm): ");
        limparTela();
        String pescoco = lerCampoObrigatorio("pescoço do aluno(cm): ");
        limparTela();
        String gorduraCorporal = lerCampoObrigatorio("gordura gorporal(%%): ");
        limparTela();
        String bancoDeWells = lerCampoObrigatorio("banco de wells(cm): ");
        limparTela();
        String altura = lerCampoObrigatorio("altura do aluno(cm): ");
        limparTela();
        String peso = lerCampoObrigatorio("peso do aluno(kg): ");
        limparTela();
        AvaliacaoFisica avaliacaoFisica = new AvaliacaoFisica(bracoEsquerdo, bracoDireito, pernaEsquerda, pernaDireito, cintura, abdomen, busto, pescoco, gorduraCorporal, bancoDeWells, altura, peso, 0);
        AvaliacaoFisicaController avaliacaoFisicaController = new AvaliacaoFisicaController();
        avaliacaoFisicaController.inserirAvaliacaoFisica(avaliacaoFisica, aluno.getId());
        System.out.println("Sucesso ao criar avaliação física! o id da avaliação física é " + avaliacaoFisica.getId());

    }

    public static void removerAdvertencia(Aluno aluno) {
        AdvertenciaController advertenciaController = new AdvertenciaController();
        System.out.println("Qual advertencia deseja remover?");
        Advertencia adv = buscarAdvertencia(aluno);
        limparTela();
        advertenciaController.removerAdvertencia(adv.getId());
        System.out.println("Advertencia removida com sucesso!");
    }

    public static Advertencia buscarAdvertencia(Aluno aluno) {
        AdvertenciaController advertenciaController = new AdvertenciaController();
        ArrayList<Advertencia> advertencias = advertenciaController.listarAdvertencias(aluno);
        for (int i = 0; i < advertencias.size(); i++) {
            System.out.printf("%d - motivo: %s | id: %d\n", (i + 1), advertencias.get(i).getMotivo(), advertencias.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > advertencias.size());
        return advertencias.get((caso - 1));
    }

    public static void adicionarAdvertencia(Aluno aluno) {
        limparTela();
        String motivo = lerCampoObrigatorio("motivo da advertencia: ");
        limparTela();
        String penalidade = lerCampoObrigatorio("penalidade da advertencia: ");
        limparTela();
        String data = lerCampoObrigatorio("data da advertencia: ");
        limparTela();
        Advertencia adv = new Advertencia(0, motivo, penalidade, data);
        AdvertenciaController advertenciaController = new AdvertenciaController();
        advertenciaController.inserirAdvertencia(adv, aluno.getId());
        System.out.println("Advertencia adicionada com sucesso! O id da advertencia é " + adv.getId());
    }

    public static void removerAluno() {
        AlunoController alunoController = new AlunoController();
        System.out.println("Qual aluno você deseja remover?");
        Aluno aluno = buscarAluno();
        limparTela();
        alunoController.deletarAluno(aluno);
        System.out.println("Aluno removido com sucesso!");
    }

    public static void removerArea(Academia academia) {
        Academia_AreaController a_aController = new Academia_AreaController();
        System.out.println("Qual area você deseja remover da academia " + academia.getNome() + "?");
        Area area = buscarArea();
        limparTela();
        a_aController.removerArea_Academia(area.getId(), academia.getId());
        System.out.println("Area removida da academia com sucesso!");
    }

    public static void adicionarArea(Academia academia) {
        Academia_AreaController a_aController = new Academia_AreaController();
        System.out.println("Qual area você deseja adicionar a academia " + academia.getNome() + "?");
        Area area = buscarArea();
        limparTela();
        a_aController.inserirArea_Academia(area, academia);
        System.out.println("Area adicionada a academia com sucesso!");
    }

    public static Area buscarArea() {
        AreaController areaController = new AreaController();
        ArrayList<Area> areas = areaController.listarAreas();
        for (int i = 0; i < areas.size(); i++) {
            System.out.printf("%d - nome: %s | id: %d\n", (i + 1), areas.get(i).getNome(), areas.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > areas.size());
        return areas.get((caso - 1));
    }

    public static void removerFuncionario(Academia academia) {
        Academia_FuncionarioController a_fController = new Academia_FuncionarioController();
        System.out.println("Qual funcionario deseja remover da academia " + academia.getNome() + "?");
        Funcionario funcionario = buscarFuncionario();
        limparTela();
        a_fController.removerFuncionario_Academia(funcionario.getId(), academia.getId());
        System.out.println("Funcionario removido da academia com sucesso!");
    }

    public static void removerAluno(Academia academia) {
        Academia_AlunoController a_aController = new Academia_AlunoController();
        System.out.println("Qual aluno deseja remover da academia " + academia.getNome() + "?");
        Aluno aluno = buscarAluno();
        limparTela();
        a_aController.removerAluno_Academia(aluno.getId(), academia.getId());
        System.out.println("Aluno removido da academia com sucesso!");
    }

    public static void adicionarFuncionario(Academia academia) {
        Academia_FuncionarioController a_fController = new Academia_FuncionarioController();
        System.out.println("Qual funcionario deseja adicionar a academia " + academia.getNome() + "?");
        Funcionario funcionario = buscarFuncionario();
        limparTela();
        a_fController.inserirFuncionario_Academia(funcionario, academia);
        System.out.println("Funcionario adicionado a academia com sucesso!");
    }

    public static void removerFuncionario() {
        limparTela();
        System.out.println("Qual funcionario você deseja remover?");
        Funcionario funcionario = buscarFuncionario();
        limparTela();
        FuncionarioController funcionarioController = new FuncionarioController();
        funcionarioController.deletarFuncionario(funcionario);
        System.out.println("Sucesso ao remover funcionario!");
    }

    public static Funcionario buscarFuncionario() {
        FuncionarioController funcionarioController = new FuncionarioController();
        ArrayList<Funcionario> funcionarios = funcionarioController.listarFuncionarios();
        for (int i = 0; i < funcionarios.size(); i++) {
            System.out.printf("%d - nome: %s | id: %d\n", (i + 1), funcionarios.get(i).getNome(), funcionarios.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > funcionarios.size());
        return funcionarios.get((caso - 1));
    }

    public static void adicionarAluno(Academia academia) {
        Academia_AlunoController a_aController = new Academia_AlunoController();
        System.out.println("Qual aluno deseja adicionar a academia " + academia.getNome() + "?");
        Aluno aluno = buscarAluno();
        limparTela();
        a_aController.inserirAluno_Academia(aluno, academia);
        System.out.println("Aluno adicionado a academia com sucesso!");
    }

    public static Aluno buscarAluno() {
        AlunoController alunoController = new AlunoController();
        ArrayList<Aluno> alunos = alunoController.listarAlunos();
        for (int i = 0; i < alunos.size(); i++) {
            System.out.printf("%d - nome: %s | id: %d\n", (i + 1), alunos.get(i).getNome(), alunos.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > alunos.size());
        return alunos.get((caso - 1));
    }

    public static void cadastrarArea() {
        String nome = lerCampoObrigatorio("nome da Area: ");
        limparTela();
        Area area = new Area(nome, null);
        AreaController areaController = new AreaController();
        areaController.inserirArea(area);
        System.out.println("Sucesso ao cadastrar Area! O id da area é " + area.getId());
    }

    public static void removerArea() {
        limparTela();
        System.out.println("qual area você deseja remover?");
        Area area = buscarArea();
        limparTela();
        AreaController areaController = new AreaController();
        areaController.removerArea(area.getId());
        System.out.println("Area removida com sucesso!");
    }

    public static void cadastrarFuncionario() {
        String nome = lerCampoObrigatorio("nome do Funcionario: ");
        limparTela();
        String cpf = lerCampoObrigatorio("CPF do funcionario: ");
        limparTela();
        String rg = lerCampoObrigatorio("RG do funcionario: ");
        limparTela();
        String email = lerCampoObrigatorio("email do funcionario: ");
        limparTela();
        String telefone = lerCampoObrigatorio("telefone do funcionario: ");
        limparTela();
        String dataDeNascimento = lerCampoObrigatorio("data de nascimento do funcionario: ");
        limparTela();
        String areaAtuacao = lerCampoObrigatorio("area de atuação do funcionario: ");
        limparTela();
        String salario = lerCampoObrigatorio("salario do funcionario: ");
        limparTela();
        String necessidadeEspecial = verificarNecessidadeEspecial("Funcionario");
        limparTela();
        Funcionario funcionario = new Funcionario(nome, cpf, rg, email, telefone, dataDeNascimento, areaAtuacao, salario, necessidadeEspecial, null);
        FuncionarioController funcionarioController = new FuncionarioController();
        funcionarioController.inserirFuncionario(funcionario);
        System.out.println("Funcionario cadastrado com sucesso! o id do funcionario é " + funcionario.getId());
    }

    public static void cadastrarAluno() {
        AlunoController alunoController = new AlunoController();
        String nome = lerCampoObrigatorio("Nome do aluno: ");
        limparTela();
        String cpf = lerCampoObrigatorio("CPF do aluno: ");
        limparTela();
        String rg = lerCampoObrigatorio("RG do aluno: ");
        limparTela();
        String email = lerCampoObrigatorio("email do aluno: ");
        limparTela();
        String telefone = lerCampoObrigatorio("telefone do aluno: ");
        limparTela();
        String dataDeNascimento = lerCampoObrigatorio("Data de nascimento do aluno: ");
        limparTela();
        String necessidadeEspecial = verificarNecessidadeEspecial("Aluno");
        limparTela();
        String objetivo = lerCampoObrigatorio("Objetivo do aluno: ");
        limparTela();
        Aluno aluno = new Aluno(nome, cpf, rg, email, telefone, dataDeNascimento, objetivo, necessidadeEspecial);
        alunoController.inserirAluno(aluno);
        System.out.println("Aluno cadastrado com sucesso! O id do aluno é " + aluno.getId());
    }

    public static String verificarNecessidadeEspecial(String pessoa) {
        boolean deuCerto = false;
        boolean temNecessidade = true;
        boolean primeiraVez = true;// limpar o buffer do teclado
        System.out.printf("o %s tem alguma necessidade especial?(true ou false):", pessoa);
        while (!deuCerto) {
            deuCerto = true;
            if (primeiraVez) {
                primeiraVez = false;
            } else {
                LER.nextLine();
            }
            try {
                temNecessidade = LER.nextBoolean();
            } catch (Exception e) {
                System.out.println("TRUE OU FALSE(minusculo)");
                deuCerto = false;
            }
        }
        String necessidadeEspecial;
        if (temNecessidade) {
            System.out.printf("necessidade especial do %s: ", pessoa);
            LER.nextLine();
            necessidadeEspecial = LER.nextLine();
        } else {
            necessidadeEspecial = null;
            LER.nextLine();
        }
        return necessidadeEspecial;
    }

    public static void removerAcademia() {
        System.out.println("Escolha uma das academias abaixo para remover!");
        Academia academia = buscarAcademia();
        limparTela();
        AcademiaController academiaController = new AcademiaController();
        academiaController.removerAcademia(academia.getId());
        System.out.println("Sucesso ao remover academia!");
    }

    public static Academia buscarAcademia() {
        AcademiaController academiaController = new AcademiaController();
        ArrayList<Academia> academias = academiaController.listarAcademias();
        for (int i = 0; i < academias.size(); i++) {
            System.out.printf("%d - nome: %s | id: %d\n", (i + 1), academias.get(i).getNome(), academias.get(i).getId());
        }
        int caso = 0;
        do {
            try {
                caso = LER.nextInt();
            } catch (Exception e) {
                System.out.println("NUMERO INVALIDO!");
            }
        } while (caso < 1 || caso > academias.size());
        return academias.get((caso - 1));
    }

    public static void cadastrarAcademia() {
        AcademiaController academiaController = new AcademiaController();
        String nome = lerCampoObrigatorio("Nome da academia:");
        limparTela();
        String endereco = lerCampoObrigatorio("endereço da academia:");
        limparTela();
        String horarioDeFuncionamento = lerCampoObrigatorio("horário de funcionamento da academia:");
        limparTela();
        Academia academia = new Academia(nome, endereco, horarioDeFuncionamento, null, null, null);
        academiaController.InserirAcademia(academia);
        System.out.println("Academia cadastrada com sucesso! O id da academia é: " + academia.getId());
    }

    public static String lerCampoObrigatorio(String mensagem) {
        String valor = "";
        do {
            System.out.print(mensagem);
            valor = LER.nextLine();
            if (valor.isBlank()) {
                System.out.println("Campo obrigatório! Digite novamente.");
            }
        } while (valor.isBlank());
        return valor;
    }

    public static void limparTela() {
        for (int i = 0; i < 40; ++i) {
            System.out.println();
        }
        System.out.print("\033\143");
    }

    public static void listarAcademias() {
        limparTela();
        AcademiaController academiaController = new AcademiaController();
        ArrayList<Academia> academias = academiaController.listarAcademias();
        for (int i = 0; i < academias.size(); i++) {
            System.out.printf("%d - id: %d | nome: %s | endereco: %s | horario de funcionamento: %s\n", (i + 1), academias.get(i).getId(), academias.get(i).getNome(), academias.get(i).getEndereco(), academias.get(i).getHorarioDeFuncionamento());
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarExercicios() {
        limparTela();
        ExercicioController exercicioController = new ExercicioController();
        ArrayList<Exercicio> exercicios = exercicioController.listarExercicios();
        Exercicio ex;
        for (int i = 0; i < exercicios.size(); i++) {
            ex = exercicios.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | Alvo: %s | Dificuldade: %s%n",
                    i + 1,
                    ex.getId(),
                    ex.getNome(),
                    ex.getConjuntoMuscularAlvo(),
                    ex.getNivelDedificuldade()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarExercicios(Area area) {
        limparTela();
        ExercicioController exercicioController = new ExercicioController();
        ArrayList<Exercicio> exercicios = exercicioController.listarExercicios(area);
        Exercicio ex;
        for (int i = 0; i < exercicios.size(); i++) {
            ex = exercicios.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | Alvo: %s | Dificuldade: %s%n",
                    i + 1,
                    ex.getId(),
                    ex.getNome(),
                    ex.getConjuntoMuscularAlvo(),
                    ex.getNivelDedificuldade()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarFuncionarios() {
        limparTela();
        FuncionarioController funcionarioController = new FuncionarioController();
        ArrayList<Funcionario> funcionarios = funcionarioController.listarFuncionarios();
        Funcionario f;
        for (int i = 0; i < funcionarios.size(); i++) {
            f = funcionarios.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | CPF: %s | RG: %s | Email: %s | Tel: %s | Nasc: %s | Área: %s | Salário: %s | Necessidade Especial: %s\n",
                    (i + 1),
                    f.getId(),
                    f.getNome(),
                    f.getCpf(),
                    f.getRg(),
                    f.getEmail(),
                    f.getTelefone(),
                    f.getDataDeNascimento(),
                    f.getAreaAtuacao(),
                    f.getSalario(),
                    f.getNecessidadeEspecial()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarAvaliacaoFisicas(Aluno aluno) {
        limparTela();
        AvaliacaoFisicaController avaliacaoFisicaController = new AvaliacaoFisicaController();
        ArrayList<AvaliacaoFisica> avaliacaoFisicas = avaliacaoFisicaController.listarAvaliacaoFisicas(aluno);
        AvaliacaoFisica av;
        for (int i = 0; i < avaliacaoFisicas.size(); i++) {
            av = avaliacaoFisicas.get(i);
            System.out.printf(
                    "%d - ID: %d | Altura: %s | Peso: %s | Gord%%: %s | Wells: %s | BraçoE: %s | BraçoD: %s | PernaE: %s | PernaD: %s | Cintura: %s | Abdômen: %s | Busto: %s | Pescoço: %s%n",
                    i + 1,
                    av.getId(),
                    av.getAltura(),
                    av.getPeso(),
                    av.getGorduraCorporal(),
                    av.getBancoDeWells(),
                    av.getBracoEsquerdo(),
                    av.getBracoDireito(),
                    av.getPernaEsquerda(),
                    av.getPernaDireito(),
                    av.getCintura(),
                    av.getAbdomen(),
                    av.getBusto(),
                    av.getPescoco()
            );
        }
        LER.nextLine();
        LER.nextLine();
    }

    public static void listarAdvertencias(Aluno aluno) {
        limparTela();
        AdvertenciaController advertenciaController = new AdvertenciaController();
        ArrayList<Advertencia> advertencias = advertenciaController.listarAdvertencias(aluno);
        Advertencia adv;
        for (int i = 0; i < advertencias.size(); i++) {
            adv = advertencias.get(i);
            System.out.printf(
                    "%d - ID: %d | Motivo: %s | Penalidade: %s | Data: %s%n",
                    (i + 1),
                    adv.getId(),
                    adv.getMotivo(),
                    adv.getPenalidade(),
                    adv.getData()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarAlunos() {
        limparTela();
        AlunoController alunoController = new AlunoController();
        ArrayList<Aluno> alunos = alunoController.listarAlunos();
        Aluno aluno;
        for (int i = 0; i < alunos.size(); i++) {
            aluno = alunos.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | CPF: %s | RG: %s | Email: %s | Telefone: %s | Nascimento: %s | Necessidade Especial: %s | Objetivo: %s\n",
                    (i + 1),
                    aluno.getId(),
                    aluno.getNome(),
                    aluno.getCpf(),
                    aluno.getRg(),
                    aluno.getEmail(),
                    aluno.getTelefone(),
                    aluno.getDataDeNascimento(),
                    aluno.getNecessidadeEspecial(),
                    aluno.getObjetivo()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarAreas(Academia academia) {
        limparTela();
        AreaController areaController = new AreaController();
        ArrayList<Area> areas = areaController.listarAreas(academia);
        Area a;
        for (int i = 0; i < areas.size(); i++) {
            a = areas.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s\n",
                    (i + 1),
                    a.getId(),
                    a.getNome()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarAreas() {
        limparTela();
        AreaController areaController = new AreaController();
        ArrayList<Area> areas = areaController.listarAreas();
        Area a;
        for (int i = 0; i < areas.size(); i++) {
            a = areas.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s\n",
                    (i + 1),
                    a.getId(),
                    a.getNome()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarFuncionarios(Academia academia) {
        limparTela();
        FuncionarioController funcionarioController = new FuncionarioController();
        ArrayList<Funcionario> funcionarios = funcionarioController.listarFuncionarios(academia);
        Funcionario f;
        for (int i = 0; i < funcionarios.size(); i++) {
            f = funcionarios.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | CPF: %s | RG: %s | Email: %s | Tel: %s | Nasc: %s | Área: %s | Salário: %s | Necessidade Especial: %s\n",
                    (i + 1),
                    f.getId(),
                    f.getNome(),
                    f.getCpf(),
                    f.getRg(),
                    f.getEmail(),
                    f.getTelefone(),
                    f.getDataDeNascimento(),
                    f.getAreaAtuacao(),
                    f.getSalario(),
                    f.getNecessidadeEspecial()
            );
        }
        LER.nextLine();
        LER.nextLine();
        limparTela();
    }

    public static void listarAlunos(Academia academia) {
        limparTela();
        AlunoController alunoController = new AlunoController();
        ArrayList<Aluno> alunos = alunoController.listarAlunos(academia);
        Aluno aluno;
        for (int i = 0; i < alunos.size(); i++) {
            aluno = alunos.get(i);
            System.out.printf(
                    "%d - ID: %d | Nome: %s | CPF: %s | RG: %s | Email: %s | Telefone: %s | Nascimento: %s | Necessidade Especial: %s | Objetivo: %s\n",
                    (i + 1),
                    aluno.getId(),
                    aluno.getNome(),
                    aluno.getCpf(),
                    aluno.getRg(),
                    aluno.getEmail(),
                    aluno.getTelefone(),
                    aluno.getDataDeNascimento(),
                    aluno.getNecessidadeEspecial(),
                    aluno.getObjetivo()
            );
        }
        LER.nextLine();
        limparTela();
    }
}
