package com.example.foro_api.service;

import com.example.foro.dto.TopicoRequest;
import com.example.foro.dto.TopicoResponse;
import com.example.foro.exception.ResourceNotFoundException;
import com.example.foro.model.Topico;
import com.example.foro.repository.TopicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public List<TopicoResponse> listarTodos() {
        return topicoRepository.findAll()
                .stream()
                .map(TopicoResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public TopicoResponse obtenerPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado con id: " + id));
        return TopicoResponse.fromEntity(topico);
    }

    public TopicoResponse crear(TopicoRequest request) {
        Topico topico = Topico.builder()
                .titulo(request.getTitulo())
                .mensaje(request.getMensaje())
                .autor(request.getAutor())
                .fechaCreacion(request.getFechaCreacion())
                .build();

        topicoRepository.save(topico);
        return TopicoResponse.fromEntity(topico);
    }

    public TopicoResponse actualizar(Long id, TopicoRequest request) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado con id: " + id));

        topico.setTitulo(request.getTitulo());
        topico.setMensaje(request.getMensaje());
        topico.setAutor(request.getAutor());
        topico.setFechaCreacion(request.getFechaCreacion());

        topicoRepository.save(topico);
        return TopicoResponse.fromEntity(topico);
    }

    public void eliminar(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tópico no encontrado con id: " + id);
        }
        topicoRepository.deleteById(id);
    }
}