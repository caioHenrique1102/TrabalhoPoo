package Main;

import Model.Acessorio;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {

  static void main() {
    boolean loop = true;
    Scanner scanner = new Scanner(System.in);
    Acessorio teclado = new Acessorio("Teclado Mecânico", 50, 10, 100);
    Acessorio mouse   = new Acessorio("Mouse Sem Fio", 120, 20, 200);
    Acessorio headset = new Acessorio("Headset Gamer", 30, 5, 50);
    Acessorio monitor = new Acessorio("Monitor 24 polegadas", 15, 5, 30);
    Acessorio webcam  = new Acessorio("Webcam Full HD", 45, 10, 80);
    Acessorio[] itens = new Acessorio[5];
    itens[0] = teclado;
    itens[1] = mouse;
    itens[2] = headset;
    itens[3] = monitor;
    itens[4] = webcam;

    try {
    while (loop){
      System.out.println("Digite 0 para Teclado: \n"
      +"Digite 1 para Mouse: \n"
      +"Digite 2 para Headset: \n"
      +"Digite 3 para Monitor: \n"
      +"Digite 4 para Webcam: \n"
      +"Digite 5 para sair: \n");
      int escolha  = scanner.nextInt();
      scanner.nextLine();

      switch(escolha){
        case 0:
          itens[0].venda();
          System.out.println("Quantidade em estoque: " + itens[0].getQuantidade());
          itens[0].reposicaoEstoque();
          break;
        case 1:
          itens[1].venda();
          System.out.println("Quantidade em estoque: " + itens[1].getQuantidade());
          itens[1].reposicaoEstoque();
          break;
        case 2:
          itens[2].venda();
          System.out.println("Quantidade em estoque: " + itens[2].getQuantidade());
          itens[2].reposicaoEstoque();
          break;
        case 3:
          itens[3].venda();
          System.out.println("Quantidade em estoque: " + itens[3].getQuantidade());
          itens[3].reposicaoEstoque();
          break;
        case 4:
          itens[4].venda();
          System.out.println("Quantidade em estoque: " + itens[4].getQuantidade());
          itens[4].reposicaoEstoque();
          break;
        case 5:
         loop = false;
          break;
      }
    }

    }catch (InputMismatchException e){
      System.out.println("A escolha vai apenas até o número 5!!!");
    }

  }

}
