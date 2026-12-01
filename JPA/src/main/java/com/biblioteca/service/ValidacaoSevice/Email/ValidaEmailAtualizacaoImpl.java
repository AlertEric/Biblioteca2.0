package com.biblioteca.service.ValidacaoSevice.Email;

import com.biblioteca.dto.CadastroRequest;
import com.biblioteca.dto.LoginRequest;

public abstract class ValidaEmailAtualizacaoImpl implements ValidaEmail {


    @Override
    public boolean METODO_VALIDA_EMAIL(CadastroRequest cadastro) {
        return false;
    }

    @Override
    public boolean METODO_VALIDA_ATUALIZACAO_EMAIL(LoginRequest Login) {
        return false;
    }
}
