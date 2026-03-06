package model;

public class ClientComum {
    private String nome;
    private String email;

    public ClientComum(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}
