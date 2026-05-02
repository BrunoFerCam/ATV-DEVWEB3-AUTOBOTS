package com.autobots.automanager.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.entidades.Usuario.TipoUsuario;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    
    Optional<Usuario> findByEmail(String email);
    
    List<Usuario> findByTipoUsuario(TipoUsuario tipoUsuario);
    
    List<Usuario> findByEmpresaId(Long empresaId);
    
    List<Usuario> findByEmpresaIdAndTipoUsuario(Long empresaId, TipoUsuario tipoUsuario);
    
    boolean existsByEmail(String email);
} 