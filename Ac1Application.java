package com.example.ac1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.Diretor;
import com.example.ac1.models.Filme;
import com.example.ac1.repositories.DirecaoRepository;
import com.example.ac1.repositories.FilmeRepository;

@SpringBootApplication
public class Ac1Application {
	@Bean
	public CommandLineRunner init(
			@Autowired DirecaoRepository direcaoRepository,
			@Autowired FilmeRepository filmeRepository) {
		return args -> {
			System.out.println("*** INSERINDO CATEGORIA ***");
			
			Diretor d1 = new Diretor(null, "Quentin Tarantino");
			Diretor d2 = new Diretor(null, "Christopher Nolan");
			d1 = direcaoRepository.save(d1);
			d2 = direcaoRepository.save(d2);


			System.out.println("\n*** INSERINDO FILMES ***");
			filmeRepository.save(new Filme(null, "Pulp Fiction", 154, d1));
			filmeRepository.save(new Filme(null, "Pulp Fiction", 164, d1));
			filmeRepository.save(new Filme(null, "Batman: O cavaleiro das trevas", 152, d2));
			filmeRepository.save(new Filme(null, "A Origem", 148, d2));

			System.out.println("\n*** BUSCANDO DIRETOR COM FILMES ***");

        Diretor diretor = direcaoRepository.buscarDiretorComFilmes(1L);

        System.out.println("Diretor: " + diretor.getNome());

        diretor.getFilmes().forEach(f ->
                System.out.println("Filme: " + f.getTitulo())
		);

		System.out.println("\n*** FILMES MAIORES DO QUE 2 HORAS E MEIA ***");

		List<Filme> filmesMaiores = filmeRepository.findByDuracaoGreaterThan(150);
			filmesMaiores.forEach(f ->
    			System.out.println(f.getTitulo() + " - " + f.getDuracao())
		);

		System.out.println("\n*** FILMES MENORES DO QUE 2 HORAS E MEIA ***");

		List<Filme> filmesMenores = filmeRepository.findByDuracaoLessThanEqual(150);
			filmesMenores.forEach(f ->
    			System.out.println(f.getTitulo() + " - " + f.getDuracao())
		);

		List<Diretor> diretores = direcaoRepository.findByNomeLike("Q%");
			System.out.println("\n*** FILMES QUE COMEÇAM COM 'Q' ***");
			diretores.stream().map(Diretor::getNome)
					.forEach(System.out::println);
    };
}
	public static void main(String[] args) {
		SpringApplication.run(Ac1Application.class, args);
	}

}
