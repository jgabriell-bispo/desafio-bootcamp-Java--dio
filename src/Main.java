import desafio.bootcamp.dominio.Bootcamp;
import desafio.bootcamp.dominio.Curso;
import desafio.bootcamp.dominio.Dev;

public class Main {
    public static void main(String[] args) {
        Curso c1 = new Curso("Curso introdutório de Java", 20);
        Curso c2 = new Curso("Curso introdutório de Python", 15);
        Curso c3 = new Curso("Curso introdutório de JavaScritp", 20);
        Curso c4 = new Curso("Curso introdutório de git/gitHub", 5);

        Bootcamp b1 = new Bootcamp("Primeiro projeto utilizando Java");
        b1.setDescricao("Aqui o dev dará os primeiros passos para a sua primeira aplicação funcional.");
        b1.getConteudos().add(c1);
        b1.getConteudos().add(c4);
        Dev dev1 = new Dev("João", 15);

        dev1.incricaoConteudos(b1);
        System.out.println(dev1);

        dev1.progredir();
        System.out.println(dev1);

        dev1.incricaoConteudos(c2);
        System.out.println(dev1);

//        System.out.println("Digite seu nome de usuario:");
//        String nome = sc.next();
//        System.out.println("Digite sua idade");
//        int idade = sc.nextInt();
//
//        System.out.println("Me diga de qual ");

    }
}