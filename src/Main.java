import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    List<Carro> lista = new ArrayList<>();//criação da lista com nome lista
    List<Integer> listainteiro=new ArrayList<>();//lista de tipo inteiro
    //adição de elemento na lista de objeto
    lista.add(new Carro("Palio","fire"));
    lista.add(new Carro("onix","LT"));
    lista.add(new Carro("206","active"));
        //adição de elemento na lista de inteiro
    listainteiro.add(1);
    listainteiro.add(3);
    listainteiro.add(2);
    listainteiro.add(2);
    System.out.println(listainteiro);
    //percorrer lista pelo indice (get)
        //Carro c = new Carro("206","active");
        for(int i=0; i < lista.size();i++){ //0 1
            System.out.print("Nome:" + lista.get(i).getNome() +" ");
            System.out.print("Modelo:" + lista.get(i).getModelo()+ "\n");
        }
        System.out.println("Execução 2");
        //percorrer lista simplificado segunda forma de fazer a mesma coisa
        for (Carro iterador: lista){//abstraimos o get que
            //iterador será o indice da estrutura
            System.out.print("Nome:" + iterador.getNome()+" ");
            System.out.print("Modelo:" + iterador.getModelo()+ "\n");
        }
        int a = 0;
        //percorrer lista de Inteiro
        for(int i=0; i < listainteiro.size();i++){ //
            System.out.print("valor Posição" + i + ": " + listainteiro.get(i) +" \n");
        }
        Collections.sort(listainteiro);
        Collections.sort(lista);//ordena o objeto criado
        //percorro novamente a lista
        System.out.println("Ordenada");

        for (Carro iterador: lista){//abstraimos o get que
            //iterador será o indice da estrutura
            System.out.print("Nome:" + iterador.getNome()+" ");
            System.out.print("Modelo:" + iterador.getModelo()+ "\n");
        }

        //percorrer lista de Inteiro
        for(int i=0; i < listainteiro.size();i++){ //
            System.out.print("valor Posição" + i + ": " + listainteiro.get(i) +" \n");
        }


    }
}