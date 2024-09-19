package com.reserva.notebook.repository;

import com.reserva.notebook.model.M_Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface R_Usuario extends JpaRepository<M_Usuario, Long> {
    @Query(value = "select * from usuario where matricula = :matricula" +
            " and senha = :senha and ativa = true limit 1", nativeQuery = true)
    M_Usuario verificaLogin(@Param("matricula") Long matricula,
                            @Param("senha") String senha);
}
