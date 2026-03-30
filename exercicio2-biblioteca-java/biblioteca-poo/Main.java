
public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Java", "Autor", 2);
        Aluno aluno = new Aluno("Gustavo");

        livro.emprestar();
        Emprestimo e = new Emprestimo(livro, aluno);

        System.out.println("Livro emprestado para " + aluno.nome);
    }
}
