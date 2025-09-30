import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Conjunto {

    public static void main(String[] args) {
        Set<Integer> conjunto = new HashSet<>();//criação do nosso conjunto ou set
        //não existe índice
        conjunto.add(1);
        conjunto.add(5);
        conjunto.add(3);
        conjunto.add(15);
        conjunto.add(4);
        conjunto.add(4);
        conjunto.add(4);
        conjunto.remove(3);//valor que quer retirar
        //alteração
        conjunto.remove(4);
        conjunto.add(20);
        System.out.println(conjunto);
        for (Integer iterador:conjunto){
            System.out.println(iterador);
        }
        Set<Carro> conjuntoOjeto = new HashSet<>();
       Carro c = new Carro("repetido","cdee");
        conjuntoOjeto.add(new Carro("abc","cde"));
        conjuntoOjeto.add(new Carro("cbc","gfdde"));
        conjuntoOjeto.add(new Carro("bbc","cfsdade"));
        conjuntoOjeto.add(c);//mesma posição de memória
        conjuntoOjeto.add(c);//mesma posição de memória
        conjuntoOjeto.add(c);//mesma posição de memória
        conjuntoOjeto.add(c);//mesma posição de memória
        //ordena é necessário implementar a interface Comparable<Carro>
        for (Carro iterador:conjuntoOjeto){//anda do inicio ao fim da minha Coleção
            System.out.print("Nome:" + iterador.getNome()+" ");
            System.out.print("Modelo:" + iterador.getModelo()+ "\n");
        }
   }
}
