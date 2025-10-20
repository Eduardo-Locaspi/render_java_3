package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.model.Aluno;
import org.acme.repository.AlunoRepository;

import java.sql.SQLException;
@ApplicationScoped
public class AlunoService {

    @Inject
    AlunoRepository alunoRepository;

    public boolean cadastroAluno(Aluno aluno) throws SQLException {
        if (aluno.getNome().isEmpty()){
            return false;
        }
        alunoRepository.inserir(aluno);
        return true;


        //regras de negócio

    }






}
