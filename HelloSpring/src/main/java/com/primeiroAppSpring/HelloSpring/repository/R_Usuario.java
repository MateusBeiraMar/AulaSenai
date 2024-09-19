package com.primeiroAppSpring.HelloSpring.repository;

import com.primeiroAppSpring.HelloSpring.model.M_Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface R_Usuario extends JpaRepository<M_Usuario, Long> {
    @Query(value = "select * from usuario where" +
            " username = :username and password = :password", nativeQuery = true)
    M_Usuario getusuarioByUsuarioESenha(@Param("username") String usuario, @Param("password") String senha);




}
