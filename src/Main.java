import br.com.treinando.poo.dominio.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição curso Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JS");
        curso2.setDescricao("Descrição curso JS");
        curso2.setCargaHoraria(4);



        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de Java");
        mentoria.setDescricao("Descrição mentoria Java");
        mentoria.setData(LocalDate.now());

        /*System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria);*/

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição");
        bootcamp.getCoteudos().add(curso1);
        bootcamp.getCoteudos().add(curso2);
        bootcamp.getCoteudos().add(mentoria);

        Dev devInaldo = new Dev();
        devInaldo.setNome("Inaldo");
        devInaldo.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos Inaldo: " + devInaldo.getConteudosInscritos());
        devInaldo.progredir();
        System.out.println("===================================================");
        System.out.println("Conteúdos inscritos Inaldo: " + devInaldo.getConteudosInscritos());
        System.out.println("Conteúdos concluidos Inaldo: " + devInaldo.getConteudosConcluidos());
        System.out.println("XP: " + devInaldo.calcularTotalXp());

        System.out.println("===================================================");

        Dev devQuinho = new Dev();
        devQuinho.setNome("Luciano");
        devQuinho.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos Luciano: " + devQuinho.getConteudosInscritos());
        devQuinho.progredir();
        devQuinho.progredir();
        devQuinho.progredir();
        System.out.println("==============================");
        System.out.println("Conteúdos inscritos Luciano: " + devQuinho.getConteudosInscritos());
        System.out.println("Conteúdos concluídos Luciano: " + devQuinho.getConteudosConcluidos());
        System.out.println("XP: " + devQuinho.calcularTotalXp());

    }
}
