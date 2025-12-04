package dto;

import java.io.Serializable;

public class MultiplicadorRequestDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero1;
    private int numero2;


    public MultiplicadorRequestDTO() {}

    public MultiplicadorRequestDTO(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    // Getters e Setters
    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }

    @Override
    public String toString() {
        return numero1 + "," + numero2;
    }
}
