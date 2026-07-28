package br.com.ambidextrous.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class Cliente {

    private String nome;
    private String email;
    private String telefone;

}
