package com.listatelefonica.mapper;

import com.listatelefonica.dto.ContatoRequestDTO;
import com.listatelefonica.dto.ContatoResponseDTO;
import com.listatelefonica.model.Contato;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ContatoMapper {

    public ContatoResponseDTO toResponseDTO(Contato contato) {
        return new ContatoResponseDTO(
                contato.getId(),
                contato.getNome(),
                contato.getTelefone()
        );
    }

    public Contato toEntity(ContatoRequestDTO requestDTO) {
        return new Contato(
                requestDTO.getNome(),
                requestDTO.getTelefone()
        );
    }

    public List<ContatoResponseDTO> toResponseDTOList(List<Contato> contatos) {
        return contatos.stream()
                .map(this::toResponseDTO) // Reutiliza o método de conversão individual
                .collect(Collectors.toList());
    }
}
