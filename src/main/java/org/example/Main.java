package org.example;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Biblioteca biblioteca = new Biblioteca();
    Scanner sc = new Scanner(System.in);

    Autor autor1 = new Autor(1, "Gleidosn Mendes", new Date());
    Autor autor2 = new Autor(2, "Franklim Mendes", new Date());
    Autor autor3 = new Autor(3, "Suelane Mendes", new Date());
    Autor autor4 = new Autor(4, "Suelen Mendes", new Date());

    biblioteca.adicionarAutor(autor1);
    biblioteca.adicionarAutor(autor2);
    biblioteca.adicionarAutor(autor3);
    biblioteca.adicionarAutor(autor4);

    Livro livro1 = new Livro(1, "Código Limpo", autor1);
    Livro livro2 = new Livro(2, "Arquitetura Limpa", autor2);
    Livro livro3 = new Livro(3, "O Codificador Limpo", autor3);
    Livro livro4 = new Livro(4, "Domain Driven Design", autor4);

    biblioteca.adicionarLivro(livro1);
    biblioteca.adicionarLivro(livro2);
    biblioteca.adicionarLivro(livro3);
    biblioteca.adicionarLivro(livro4);

    while (true) {
      System.out.println("Deseja ver os livros disponíveis? (sim/nao)");
      String resposta = sc.nextLine().toLowerCase();

      if (resposta.equals("sim")) {
        List<Livro> livrosDisponiveis = biblioteca.listarLivrosDisponiveis();

        if (livrosDisponiveis.isEmpty()) {
          System.out.println("Não há livros disponíveis no momento.");
        } else {
          System.out.println("Livros disponíveis:");
          for (Livro livro : livrosDisponiveis) {
            System.out.println(livro.getId() + ": " + livro.getTitulo());
          }

          System.out.println("Digite o ID do livro que você deseja emprestar:");
          int idLivro = sc.nextInt();
          sc.nextLine();

          Livro livroSelecionado = biblioteca.buscarLivroPorId(idLivro);

          if (livroSelecionado != null && livroSelecionado.isDisponivel()) {
            System.out.println("Digite seu nome:");
            String nomeUsuario = sc.nextLine();

            biblioteca.emprestarLivro(livroSelecionado, nomeUsuario);
            System.out.println(
                "O livro " + livroSelecionado.getTitulo() + " foi emprestado para " + nomeUsuario);
          } else {
            System.out.println("Livro não encontrado ou não disponível para empréstimo.");
          }
        }
      } else if (resposta.equals("nao")) {
        System.out.println("Obrigado por utilizar o sistema da biblioteca.");
        break;
      } else {
        System.out.println("Resposta inválida. Por favor, responda com 'sim' ou 'não'.");
      }
    }

    sc.close();
  }
}
