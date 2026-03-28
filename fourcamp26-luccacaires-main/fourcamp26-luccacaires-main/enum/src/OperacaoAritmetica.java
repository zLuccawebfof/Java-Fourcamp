public enum OperacaoAritmetica {

    Soma {
        public double calcular(double a, double b){
            return a + b;
        }
    },

    Subtracao {
        public double calcular(double a, double b){
            return a - b;
        }
    },

    Multiplicacao {
        public double calcular(double a, double b){
            return a * b;
        }
    },

    Divisao {
        public double calcular(double a, double b){
            return a / b;
        }
    },

    Resto {
        public double calcular(double a, double b){
            return a % b;
        }
    };

    public abstract double calcular(double a, double b);
}
