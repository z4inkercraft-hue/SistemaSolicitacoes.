public class Pessoa{
     String nome;
     String matricula;
     public Pessoa(String nome, String matricula) {
         this.nome = nome;
         this.matricula = matricula;
     }
     public String mostrarDados() {
        return nome + " (Mat.: + matricula +")"/;
     }
}