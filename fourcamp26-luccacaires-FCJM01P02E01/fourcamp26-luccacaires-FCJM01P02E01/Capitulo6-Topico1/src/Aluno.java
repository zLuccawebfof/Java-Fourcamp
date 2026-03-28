public class Aluno {
    String nome;
    String sobrenome;

    public Aluno(String nome, String sobrenome){
        this.nome = nome;
        this.sobrenome = sobrenome;
    }

    @Override
    public String toString() {
        return "Aluno:" + nome + " " + sobrenome;
    }
}
