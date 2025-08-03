package Exe1;
// Implemente uma classe chamada Livro com os seguintes 
// atributos: título, autor e ISBN. Crie também um método exibirDados() 
// para imprimir essas informações. 

public class Livro{
    String titulo;
    String autor;
    int isbn;

    public Livro(String titulo, String autor, int isbn){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public void exibirDados(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
    }

    public static void main(String[] args){
        Livro livro1 = new Livro("Sapboy","enrique", 00000000);
        livro1.exibirDados();
    }
}
