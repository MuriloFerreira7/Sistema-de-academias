package academias.model;
public class Pessoa {
    
    private int id;
    private String nome;
    private String cpf;
    private String rg;
    private String email;
    private String telefone;
    private String dataDeNascimento;
    private String necessidadeEspecial;

    public Pessoa(String nome, String cpf, String rg, String email, String telefone, String dataDeNascimento, String necessidadeEspecial) {
        this.nome = nome;
        this.cpf = cpf;
        this.rg = rg;
        this.email = email;
        this.telefone = telefone;
        this.dataDeNascimento = dataDeNascimento;
        this.necessidadeEspecial = necessidadeEspecial;
    }

    public void validar() {
        if (this.nome == null || this.nome.isBlank() ) {
            throw new IllegalArgumentException("Nome não pode ser em branco!");
        }

        if (this.cpf == null || this.cpf.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser em branco!");
        }

        if (this.rg == null || this.rg.isBlank()) {
            throw new IllegalArgumentException("RG não pode ser em branco!");
        }

        if (this.telefone == null || this.telefone.isBlank()) {
            throw new IllegalArgumentException("Telefone não pode ser em branco!");
        }

        if(this.dataDeNascimento == null || this.dataDeNascimento.isBlank()) {
            throw new IllegalArgumentException("data de nascimento não pode ser em branco!");
        }
    }
    
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getRg() {
        return rg;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(String dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public String getNecessidadeEspecial() {
        return necessidadeEspecial;
    }

    public void setNecessidadeEspecial(String necessidadeEspecial) {
        this.necessidadeEspecial = necessidadeEspecial;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
}
