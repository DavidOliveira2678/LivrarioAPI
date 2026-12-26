package br.com.livrarioapi.service;

import br.com.livrarioapi.dto.AutorResponseDTO;
import br.com.livrarioapi.entity.Autor;
import br.com.livrarioapi.exception.CadastrarAutorException;
import br.com.livrarioapi.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CadastrarAutorService {

    private final AutorRepository autorRepository;

    public CadastrarAutorService(AutorRepository autorRepository){
        this.autorRepository = autorRepository;
    }

    public AutorResponseDTO cadastrarAutor(String nomeAutor){
        if(nomeAutor.isBlank()) throw new CadastrarAutorException("Campo de nome vazio");

        Autor autorCadastrado = autorRepository.save(Autor.builder()
                .nome(nomeAutor)
                .livros(new ArrayList<>())
                .build());

        return new AutorResponseDTO(
                autorCadastrado.getId(),
                autorCadastrado.getNome(),
                List.of()
        );

    }

}
