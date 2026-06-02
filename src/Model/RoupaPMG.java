package Model;

import java.util.Scanner;
import Exception.TamanhoPecaInvalidoException;
public class RoupaPMG implements Item {

  private String descricao;
  private int quantidadeP;
  private int quantidadeM;
  private int quantidadeG;
  private int estoqueMinimo;
  private int estoqueMaximo;

  public RoupaPMG(String descricao, int quantidadeP, int quantidadeM, int quantidadeG,
      int estoqueMinimo, int estoqueMaximo) {
    this.descricao = descricao;
    this.quantidadeP = quantidadeP;
    this.quantidadeM = quantidadeM;
    this.quantidadeG = quantidadeG;
    this.estoqueMinimo = estoqueMinimo;
    this.estoqueMaximo = estoqueMaximo;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public int getQuantidadeP() {
    return quantidadeP;
  }

  public void setQuantidadeP(int quantidadeP) {
    this.quantidadeP = quantidadeP;
  }

  public int getQuantidadeM() {
    return quantidadeM;
  }

  public void setQuantidadeM(int quantidadeM) {
    this.quantidadeM = quantidadeM;
  }

  public int getQuantidadeG() {
    return quantidadeG;
  }

  public void setQuantidadeG(int quantidadeG) {
    this.quantidadeG = quantidadeG;
  }

  public int getEstoqueMinimo() {
    return estoqueMinimo;
  }

  public void setEstoqueMinimo(int estoqueMinimo) {
    this.estoqueMinimo = estoqueMinimo;
  }

  public int getEstoqueMaximo() {
    return estoqueMaximo;
  }

  public void setEstoqueMaximo(int estoqueMaximo) {
    this.estoqueMaximo = estoqueMaximo;
  }

  public void venda() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite o tamanho da peça: ");
    String tamanhoPeca = scanner.nextLine();

    if (tamanhoPeca.equalsIgnoreCase("P")) {
      this.quantidadeP = this.quantidadeP - 1;
      System.out.println("Venda bem sucedida!!!");
    } else if (tamanhoPeca.equalsIgnoreCase("M")) {
      this.quantidadeM = this.quantidadeM - 1;
      System.out.println("Venda bem sucedida!!!");
    } else if (tamanhoPeca.equalsIgnoreCase("G")) {
      this.quantidadeG = this.quantidadeG - 1;
      System.out.println("Venda bem sucedida!!!");
    }else{
      throw new TamanhoPecaInvalidoException("Tamanho de peça inválido");
    }
  }

  public void reposicaoEstoqueP(){
    if(quantidadeP < estoqueMinimo){
      this.quantidadeP = estoqueMaximo;
    }
  }
  public void reposicaoEstoqueM(){
    if(quantidadeM < estoqueMinimo){
      this.quantidadeM = estoqueMaximo;
    }
  }
  public void reposicaoEstoqueG(){
    if(quantidadeG < estoqueMinimo){
      this.quantidadeG = estoqueMaximo;
    }
  }
}
