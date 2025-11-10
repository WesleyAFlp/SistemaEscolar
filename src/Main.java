public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno ("João", 18, "Desenvolvimento de Sistemas");
        aluno1.matricular();
        aluno1.cadastrarNotas(5.6, 8.8);
        aluno1.calcularMedia();
        aluno1.exibirInformacoes();
        if (aluno1.getNota1() > 0 || aluno1.getNota2() > 0 || aluno1.getMedia() > 0){
            System.out.println("Nota 1: " + aluno1.getNota1());
            System.out.println("Nota 2: " + aluno1.getNota2());
            System.out.println("Média: " + aluno1.getMedia());
        }
        aluno1.cancelarMatricula();
        aluno1.cadastrarNotas(5.6, 8.8);
        aluno1.calcularMedia();
        aluno1.exibirInformacoes();
    }
}