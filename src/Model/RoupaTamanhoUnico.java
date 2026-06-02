package Model;

import Exception.QuantidadeInvalidaException;

public class RoupaTamanhoUnico extends Peca implements Item {

  public RoupaTamanhoUnico(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
    super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
  }

  @Override
  public void venda() {
    if (getQuantidade() >= 1) {
      int venda = getQuantidade() - 1;
      setQuantidade(venda);
      System.out.println("Venda bem sucedida!!!");
    } else {
      throw new QuantidadeInvalidaException("Quantidade insuficiente!! ");
    }

  }
}
