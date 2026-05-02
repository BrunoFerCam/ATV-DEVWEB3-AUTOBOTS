package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.entidades.Usuario.TipoUsuario;
import com.autobots.automanager.repositorios.UsuarioRepositorio;

@Service
public class UsuarioServico {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public List<Usuario> listarTodosUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        return usuarioRepositorio.findById(id);
    }

    public Usuario criarUsuario(Usuario usuario) {
        usuario.setDataCadastro(new Date());
        usuario.setAtivo(true);
        return usuarioRepositorio.save(usuario);
    }

    public Usuario atualizarUsuario(Long id, Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioRepositorio.findById(id);
        if (usuarioExistente.isPresent()) {
            Usuario usuarioAtualizado = usuarioExistente.get();
            usuarioAtualizado.setNome(usuario.getNome());
            usuarioAtualizado.setNomeSocial(usuario.getNomeSocial());
            usuarioAtualizado.setEmail(usuario.getEmail());
            usuarioAtualizado.setSenha(usuario.getSenha());
            usuarioAtualizado.setTelefone(usuario.getTelefone());
            usuarioAtualizado.setDataNascimento(usuario.getDataNascimento());
            usuarioAtualizado.setTipoUsuario(usuario.getTipoUsuario());
            usuarioAtualizado.setEmpresa(usuario.getEmpresa());
            usuarioAtualizado.setEndereco(usuario.getEndereco());
            usuarioAtualizado.setDataAtualizacao(new Date());
            usuarioAtualizado.setAtivo(usuario.isAtivo());
            return usuarioRepositorio.save(usuarioAtualizado);
        }
        return null;
    }

    public boolean deletarUsuario(Long id) {
        Optional<Usuario> usuario = usuarioRepositorio.findById(id);
        if (usuario.isPresent()) {
            usuarioRepositorio.delete(usuario.get());
            return true;
        }
        return false;
    }

    public Optional<Usuario> buscarUsuarioPorEmail(String email) {
        return usuarioRepositorio.findByEmail(email);
    }

    public List<Usuario> buscarUsuariosPorTipo(TipoUsuario tipoUsuario) {
        return usuarioRepositorio.findByTipoUsuario(tipoUsuario);
    }

    public List<Usuario> buscarUsuariosPorEmpresa(Long empresaId) {
        return usuarioRepositorio.findByEmpresaId(empresaId);
    }

    public List<Usuario> buscarUsuariosPorEmpresaETipo(Long empresaId, TipoUsuario tipoUsuario) {
        return usuarioRepositorio.findByEmpresaIdAndTipoUsuario(empresaId, tipoUsuario);
    }

    public boolean existeUsuarioPorEmail(String email) {
        return usuarioRepositorio.existsByEmail(email);
    }
} 