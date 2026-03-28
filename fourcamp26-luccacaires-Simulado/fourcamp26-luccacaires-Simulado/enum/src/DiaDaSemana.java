public enum DiaDaSemana {
    Segunda,
    Terca,
    Quarta,
    Quinta,
    Sexta,
    Sabado,
    Domingo;

    public String getDisplay(){
        switch (this){
            case Segunda:
                return "Hoje é segunda, primeiro dia da semana";
            case Terca:
                return "Hoje é terça, dia de estudar";
            case Quarta:
                return "Hoje é quarta, dia de prova";
            case Quinta:
                return "Hoje é quinta, dia de happy hour";
            case Sexta:
                return "Hoje é sexta, dia de praia";
            case Sabado:
                return "Hoje é sabado, dia de praiou!!!!";
            case Domingo:
                return "Hoje é domingo, quase segunda";
            default:
                return "";
        }
    }
}