package com.biblioteca.service.ValidacaoSevice.Email;


import com.biblioteca.dto.CadastroRequest;
import com.biblioteca.dto.LoginRequest;
import lombok.NonNull;


public  interface ValidaEmail {


    boolean METODO_VALIDA_EMAIL(CadastroRequest cadastro);
    boolean METODO_VALIDA_ATUALIZACAO_EMAIL(LoginRequest Login);

    boolean METODO_VALIDA_EMAIL();
}
