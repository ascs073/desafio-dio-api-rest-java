package com.dio.api.service;

import com.dio.api.exception.NotFoundException;
import com.dio.api.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public UsuarioService() {
        usuarios.add(new Usuario(counter.incrementAndGet(), "Ana Silva", "ana@email.com", "123456"));
        usuarios.add(new Usuario(counter.incrementAndGet(), "Bruno Costa", "bruno@email.com", "123456"));
    }

    public List<Usuario> listar() {
        return Collections.unmodifiableList(usuarios);
    }

    public Usuario buscarPorId(Long id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
    }

    public Usuario criar(Usuario usuario) {
        usuario.setId(counter.incrementAndGet());
        usuarios.add(usuario);
        return usuario;
    }

    public Usuario atualizar(Long id, Usuario novo) {
        Usuario existente = buscarPorId(id);
        existente.setNome(novo.getNome());
        existente.setEmail(novo.getEmail());
        existente.setSenha(novo.getSenha());
        return existente;
    }

    public void deletar(Long id) {
        boolean removido = usuarios.removeIf(u -> u.getId().equals(id));
        if (!removido) {
            throw new NotFoundException("Usuário não encontrado");
        }
    }
}
