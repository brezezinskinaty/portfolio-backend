package br.edu.ifpr.bsi.portfoliohabilidades.repositories;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> { }
