package dto;

import java.io.Serializable;

public class MultiplicadorResponseDTO implements Serializable { // Nome da Classe Corrigido

    private static final long serialVersionUID = 1L;

    private long produto;
    private String status = "SUCESSO";

    // Construtor Vazio
    public MultiplicadorResponseDTO() {}

    // Construtor para o resultado
    public MultiplicadorResponseDTO(long produto) {
        this.produto = produto;
    }

    // Construtor para status (útil para tratamento de erros)
    public MultiplicadorResponseDTO(long produto, String status) {
        this.produto = produto;
        this.status = status;
    }

    // Getters e Setters
    public long getProduto() {
        return produto;
    }

    public void setProduto(long produto) {
        this.produto = produto;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}