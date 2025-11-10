public class Aluno {
    // Atributos da classe
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;
    private double media;

    // Construtor da classe
    public Aluno (String nome, int idade, String curso){
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0; // Nota inicial é 0
        this.nota2 = 0.0; // Nota inicial é 0
    }

    // Métodos getters and setters
    // Nome
    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    // Idade
    public int getIdade(){
        return this.idade;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    // Curso
    public String getCurso(){
        return this.curso;
    }

    public void setCurso(String curso){
        this.curso = curso;
    }

    // Matriculado
    public boolean getMatriculado(){
        return this.matriculado;
    }

    public void setMatriculado(boolean matriculado){
        this.matriculado = matriculado;
    }

    // Nota 1
    public double getNota1(){
        return this.nota1;
    }

    public void setNota1(double nota1){
        this.nota1 = nota1;
    }

    // Nota 2
    public double getNota2(){
        return this.nota2;
    }

    public void setNota2(double nota2){
        this.nota2 = nota2;
    }

    // Média
    public double getMedia(){
        return this.media;
    }

    public void setMedia(){

    }

    // Métodos
    public void matricular(){
        if (matriculado){
            System.out.println("Aluno já matriculado!");
        }else{
            this.matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        }
    }

    public void cancelarMatricula(){
        if(matriculado){
            this.matriculado = false;
            System.out.println("Matrícula cancelada!");
        }else{
            System.out.println("Aluno já está com matrícula inativa!");
        }
    }

    public void verificarMaioridade(){
        if(this.idade >= 18) {
            System.out.println("Aluno maior de idade e pode participar de cursos noturnos.");
        }else {
            System.out.println("Aluno menor de idade e não pode participar de cursos noturnos!");
        }
    }

    public void cadastrarNotas(double nota1, double nota2){
        this.nota1 = nota1;
        this.nota2 = nota2;
        System.out.println("Notas cadastradas!");
    }

    public void calcularMedia(){
        if(nota1 == 0){
            System.out.println("Primeira nota não cadastrada!");
        }else if(nota2 == 0){
            System.out.println("Segunda nota não cadastrada!");
        }else{
            double soma = nota1 + nota2;
            this.media = soma / 2;
        }
        System.out.println("Média: " + this.media);
    }

    public void verificarAprovacao(){
        if (this.media == 0){
            System.out.println("Notas não cadastradas");
        }else if(this.media <= 5.9){
            System.out.println("Reprovado!");
        }else{
            System.out.println("Aprovado!");
        }
    }

    public void exibirInformacoes(){
        System.out.println("Nome: " + this.nome);
        System.out.println("idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        System.out.println("Matriculado: " + (this.matriculado ? "Sim" : "Não"));
    }
}
