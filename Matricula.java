public class Matricula {

    private String nomeAluno;
    private String nomeDisciplina;
    private double primeiraNota;
    private double segundaNota;
    private double terceiraNota;

    public Matricula(String nomeAluno, String nomeDisciplina) {
        this.nomeAluno = nomeAluno;
        this.nomeDisciplina = nomeDisciplina;
        this.primeiraNota = 0.0;
        this.segundaNota = 0.0;
        this.terceiraNota = 0.0;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public void setNomeDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public double getPrimeiraNota() {
        return primeiraNota;
    }

    public void setPrimeiraNota(double primeiraNota) {
        this.primeiraNota = validarNota(primeiraNota);
    }

    public double getSegundaNota() {
        return segundaNota;
    }

    public void setSegundaNota(double segundaNota) {
        this.segundaNota = validarNota(segundaNota);
    }

    public double getTerceiraNota() {
        return terceiraNota;
    }

    public void setTerceiraNota(double terceiraNota) {
        this.terceiraNota = validarNota(terceiraNota);
    }

    private double validarNota(double nota) {
        if (nota < 0) {
            return 0.0;
        } else if (nota > 10) {
            return 10.0;
        } else {
            return nota;
        }
    }

    public double calcularMediaSimples() {
        return (primeiraNota + segundaNota + terceiraNota) / 3;
    }

    public double calcularMediaComPesos(double peso1, double peso2, double peso3) {
        double somaPesos = peso1 + peso2 + peso3;
        if (somaPesos == 0) {
            return 0.0;
        }
        double soma = (primeiraNota * peso1) + (segundaNota * peso2) + (terceiraNota * peso3);
        return soma / somaPesos;
    }

    public void imprimirDadosMatricula() {
        double mediaFinal = calcularMediaSimples();
        System.out.println("Nome do Aluno: " + nomeAluno);
        System.out.println("Nome da Disciplina: " + nomeDisciplina);
        System.out.printf("Média Final: %.2f%n", mediaFinal);
    }
}
