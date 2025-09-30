import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class MainNota {

    public static void main(String[] args) {
        Set<Aluno> estrutura= new TreeSet<>();//inicializamos o set
        estrutura.add(new Aluno("Henrique",6.5,7));
        estrutura.add(new Aluno("Pedro",7.5,8));
        estrutura.add(new Aluno("Vitor",8.5,9));
        //percorrer para mostrar nome e média
        for(Aluno iterador:estrutura){
            System.out.println("Nome:"+ iterador.getNome());
            System.out.println("Média:"+ iterador.media());
        }
        System.out.println("separa");

        for(Aluno iterador:estrutura){
            System.out.println("Nome:"+ iterador.getNome());
            iterador.media2();
        }
        for(Aluno iterador:estrutura){
            System.out.println("Nome:"+ iterador.getNome());
            System.out.println("Média:" + (iterador.getNota() +iterador.getNota2())/2);
        }

        //mostre a média
        //adicione alunos no set e me mostre a média. mostrando nome e média
    }
}
