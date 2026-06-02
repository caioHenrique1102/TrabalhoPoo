package Model;
import Exception.QuantidadeInvalidaException;
import java.util.Scanner;

public class Acessorio extends Peca implements Item {

  public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
    super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
  }

  @Override
  public void venda() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite a quantidadade a ser vendida: ");
    int quantidadeVenda = scanner.nextInt();
    scanner.nextLine();
    if (getQuantidade() >= quantidadeVenda) {
      int venda = getQuantidade() - quantidadeVenda;
      setQuantidade(venda);
      System.out.println("Venda bem sucedida!!!");
    }else {
      throw new QuantidadeInvalidaException("Quantidade insuficiente!! ");
    }
  }
}
