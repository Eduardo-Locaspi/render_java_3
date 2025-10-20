package org.acme.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.model.Aluno;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@ApplicationScoped
public class AlunoRepository { //equivalente ao DAO
    //Responsavel pela comucação com a base
 @Inject  //
    DataSource dataSource;//gerenciado pelo Quarkus com as
    // informações que passei no application.properties
    //identico ao que fazem no DAO das aulas anteriores

    public void inserir (Aluno aluno) throws SQLException { //preparedStatement
        String sql = "Insert into alunos (nome,email) values (?,?)";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getEmail());
            ps.executeUpdate();
        }
        catch (SQLException e){ //lança exceção
            throw new SQLException();
        }
    }
}
