public class Carro implements Comparable<Carro>{
    //2 variáveis de classe
    private String nome;
    private String modelo;

    public Carro(String nome, String modelo) { //construtor
        this.nome = nome;
        this.modelo = modelo;
    }
    //get e o set de nome e modelo
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public int compareTo(Carro o) {
        //implementar essa classe dado que é parte do implements Comparable
        return nome.compareTo(o.nome);
    }

}
