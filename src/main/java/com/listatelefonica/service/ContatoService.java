package com.listatelefonica.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.listatelefonica.dto.ContatoRequestDTO;
import com.listatelefonica.dto.ContatoResponseDTO;
import com.listatelefonica.exception.InvalidRequestException;
import com.listatelefonica.exception.ResourceNotFoundException;
import com.listatelefonica.mapper.ContatoMapper;
import com.listatelefonica.model.Contato;
import com.listatelefonica.repository.ContatoRepository;
import jakarta.transaction.Transactional;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;
    private final ContatoMapper contatoMapper;

    @Autowired
    public ContatoService(ContatoRepository contatoRepository, ContatoMapper contatoMapper) {
        this.contatoRepository = contatoRepository;
        this.contatoMapper = contatoMapper;
    }

    public List<ContatoResponseDTO> findAll() {
        List<Contato> contatos = contatoRepository.findAll();
        return contatoMapper.toResponseDTOList(contatos);
    }

    public ContatoResponseDTO findById(Long id) {
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado com o id: " + id));
        return contatoMapper.toResponseDTO(contato);
    }

    @Transactional
    public ContatoResponseDTO create(ContatoRequestDTO contatoRequestDTO) {
        validateContatoRequest(contatoRequestDTO);
        Contato contato = contatoMapper.toEntity(contatoRequestDTO);
        Contato savedContato = contatoRepository.save(contato);
        return contatoMapper.toResponseDTO(savedContato);
    }

    @Transactional
    public ContatoResponseDTO update(Long id, ContatoRequestDTO contatoRequestDTO) {
        validateContatoRequest(contatoRequestDTO);
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado com o id: " + id));

        contato.setNome(contatoRequestDTO.getNome());
        contato.setTelefone(contatoRequestDTO.getTelefone());

        Contato updatedContato = contatoRepository.save(contato);
        return contatoMapper.toResponseDTO(updatedContato);
    }

    @Transactional
    public void delete(Long id) {
        if (!contatoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contato não encontrado com o id: " + id);
        }
        contatoRepository.deleteById(id);
    }

    private void validateContatoRequest(ContatoRequestDTO dto) {
        if (dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new InvalidRequestException("O nome do contato é obrigatório.");
        }
        if (dto.getNome().trim().length() < 2) {
            throw new InvalidRequestException("O nome do contato deve ter no mínimo 2 caracteres.");
        }
        if (dto.getTelefone() == null || dto.getTelefone().trim().isEmpty()) {
            throw new InvalidRequestException("O telefone do contato é obrigatório.");
        }
    }
}
