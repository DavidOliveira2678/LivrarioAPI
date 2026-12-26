package br.com.livrarioapi.dto;

import java.util.List;

public record AutorRequestDTO(String nome, List<LivroResumoDTO> livros) {
}
