package com.sena.recolecciondatos.repository;

import com.sena.recolecciondatos.model.Usuario;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    private final List<Usuario> lista = new ArrayList<>();

    public void guardar(Usuario usuario) { lista.add(usuario); }
    public List<Usuario> listar() { return lista; }
}
