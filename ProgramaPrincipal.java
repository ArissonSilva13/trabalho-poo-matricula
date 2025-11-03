public class ProgramaPrincipal {
    public static void main(String[] args) {
        Matricula matricula1 = new Matricula("Arisson Rodrigues", "Programação Orientada a Objetos");
        matricula1.setPrimeiraNota(8.5);
        matricula1.setSegundaNota(7.0);
        matricula1.setTerceiraNota(9.0);

        System.out.println("====== DADOS DA MATRÍCULA ======");
        matricula1.imprimirDadosMatricula();

        double mediaPonderada = matricula1.calcularMediaComPesos(2, 3, 5);
        System.out.printf("Média ponderada (pesos 2, 3, 5): %.2f%n", mediaPonderada);

        Matricula matricula2 = new Matricula("Maria Souza", "Matemática");
        matricula2.setPrimeiraNota(-3);
        matricula2.setSegundaNota(11);
        matricula2.setTerceiraNota(5.5);

        System.out.println("\n====== TESTE DE VALIDAÇÃO DE NOTAS ======");
        matricula2.imprimirDadosMatricula();

        System.out.println("\nExecução finalizada com sucesso!");
    }
}
