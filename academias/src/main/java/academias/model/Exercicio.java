package academias.model;

public class Exercicio {

    private int id;
    private String nome;
    private String conjuntoMuscularAlvo;
    private String nivelDeDificuldade;

    public Exercicio(String nome, String conjuntoMuscularAlvo, String nivelDeDificuldade) {
        this.nome = nome;
        this.conjuntoMuscularAlvo = conjuntoMuscularAlvo;
        this.nivelDeDificuldade = nivelDeDificuldade;
    }

    public String getNivelDedificuldade() {
        return nivelDeDificuldade;
    }

    public void setNivelDeDificuldade(String nivelDedificuldade) {
        this.nivelDeDificuldade = nivelDedificuldade;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getConjuntoMuscularAlvo() {
        return conjuntoMuscularAlvo;
    }

    public void setConjuntoMuscularAlvo(String conjuntoMuscularAlvo) {
        this.conjuntoMuscularAlvo = conjuntoMuscularAlvo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
