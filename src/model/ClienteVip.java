package model;

public class ClienteVip{
    private String nome;
    private String email;
    private double nivelFidelidade;

    public ClienteVip(String nome, String email, double nivelFidelidade) {
        this.nome = nome;
        this.email = email;
        this.nivelFidelidade = nivelFidelidade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public double getNivelFidelidade() { return nivelFidelidade; }
}
