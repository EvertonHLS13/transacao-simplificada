package com.javanauta.transacao_simplificada.service;

import com.javanauta.transacao_simplificada.infrastructure.entity.Usuario;
import com.javanauta.transacao_simplificada.infrastructure.exceptions.UserNotFound;
import com.javanauta.transacao_simplificada.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;


    public Usuario buscarUsuarioPorId(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new UserNotFound("Usuário não encontrado"));
    }

}
