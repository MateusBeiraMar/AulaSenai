// ESSE VAI EM dados.repoEstado

package br.org.fiep.senai.dados;

import br.org.fiep.senai.modelo.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoEstado extends JpaRepository<Estado, String> {
}
