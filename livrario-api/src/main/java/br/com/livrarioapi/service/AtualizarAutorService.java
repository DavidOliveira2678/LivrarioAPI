package br.com.livrarioapi.service;

import br.com.livrarioapi.dto.AutorRequestDTO;
import br.com.livrarioapi.dto.AutorResponseDTO;
import br.com.livrarioapi.entity.Autor;
import br.com.livrarioapi.exception.AtualizarAutorException;
import br.com.livrarioapi.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AtualizarAutorService {

    private final AutorRepository autorRepository;

    public AtualizarAutorService(AutorRepository autorRepository){
        this.autorRepository = autorRepository;
    }

    public AutorResponseDTO atualizarNomeAutor(Long id, String novoNome) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new AtualizarAutorException("Não foi possível atualizar o autor de ID " + id));

        autor.setNome(novoNome);

        Autor autorAtualizado = autorRepository.save(autor);

        return new AutorResponseDTO(autorAtualizado.getId(), autorAtualizado.getNome(), List.of());
    }

}
