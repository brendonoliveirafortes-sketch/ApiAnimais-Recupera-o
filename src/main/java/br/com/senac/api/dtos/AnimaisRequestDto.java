package br.com.senac.api.dtos;

public class AnimaisRequestDto {
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private Long animais_id;

    public Long getAnimais_id() {
        return animais_id;
    }

    public void setAnimais_id(Long animais_id) {
        this.animais_id = animais_id;
    }
}
