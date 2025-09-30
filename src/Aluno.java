public class Aluno implements Comparable<Aluno> {
    private String nome;
    private double nota;
    private double nota2;

    public Aluno(String nome, double nota, double nota2) {
        this.nome = nome;
        this.nota = nota;
        this.nota2 = nota2;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
    //calcule a media
    public double media(){
       return (nota+nota2)/2;
    }
    public void media2(){
        System.out.println("Nota do Aluno é:" + (nota+nota2)/2);
    }

    @Override
    public int compareTo(Aluno o) {
        return nome.compareTo(o.nome);
    }
}
