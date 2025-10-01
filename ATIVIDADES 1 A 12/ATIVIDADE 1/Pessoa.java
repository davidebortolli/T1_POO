import java.time.LocalDate;

public class Pessoa {
    private String nome;
    private int anoNascimento;
    private String profissao;

    public Pessoa(String nome, int anoNascimento, String profissao) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.profissao = profissao;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getAnoNascimento() { return anoNascimento; }
    public void setAnoNascimento(int anoNascimento) { this.anoNascimento = anoNascimento; }

    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = profissao; }

    public int getIdade() {
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - anoNascimento;
    }

    public int contarAnosBissextosVividos() {
        int anoAtual = LocalDate.now().getYear();
        int count = 0;
        for (int ano = anoNascimento; ano <= anoAtual; ano++) {
            if (isAnoBissexto(ano)) count++;
        }
        return count;
    }

    private boolean isAnoBissexto(int ano) {
        if (ano % 400 == 0) return true;
        if (ano % 100 == 0) return false;
        return ano % 4 == 0;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s\nNascimento: %d (idade: %d)\nProfissão: %s\nAnos bissextos vividos: %d",
                nome, anoNascimento, getIdade(), profissao, contarAnosBissextosVividos());
    }
}
