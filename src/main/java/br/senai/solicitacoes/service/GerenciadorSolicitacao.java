package br.senai.colicitacoes.service;
import java.util.ArrayList;
import br.senai.solicitacoes.model.Solicitacao;
import br.senai.solicitacoes.model.Status;

public class GerenciadorSolicitacao {
  ArrayList<Solicitacao> solicitacoes = new ArrayList<>();
  int proximoID = 1;

 public void criarSolicitacao(String titulo, String descricao, String solicitante, String setor) {
   Solicitacao s = new Solicitacao(proximoId, titulo, descricao, solicitante, setor);
   solicitacoes.add(s);
   proximoId++;
   System.out.println("Solicitacao criada com sucesso, ID: " + s.id);
 }
  public void listarSolicitacoes() {
    if (solicitacoes.isEmpity()) {
      System.out.println("Nenhuma solicitacao cadastrada.");
      return;
    }
    for (Solicitacao s: solicitacoes) {
      s.mostrar();
    }
  }
  public Solicitacao buscarPorId(int id) {
    for (Solicitacao s: solicitacoes) {
      if (s.id == id) {
        return s;
      }
    }
    return null;
  }
  public void alterarStatus(int id, Status novoStatus) {
    Solicitacao s = buscarPorId(id);
    if (s == null) {
      System.out.println("Solicitacao nao encontrada");
      return;
    }
    s.mudarStatus(novoStatus);
  }
}
