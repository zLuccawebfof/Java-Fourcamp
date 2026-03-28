public class Pet {
    String nomePet;
    int idade;
    String nomeTutor;
    boolean tomouVacina;

    public Pet(String nomedopet, int idade, String nomeTutor, boolean tomouVacina){
        this.nomePet = nomedopet;
        this.idade = idade;
        this.nomeTutor = nomeTutor;
        this.tomouVacina = tomouVacina;
    }

    @Override
    public String toString() {
        return "Nome do pet: " + nomePet + "\nidade: " + idade + "\nNome do tutor: " + nomeTutor + "\nTomou vacina: " + tomouVacina;
    }
}
