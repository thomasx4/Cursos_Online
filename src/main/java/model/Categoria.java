package model;

public class Categoria {
    private long id;
    private String nom_categoria;
    private String email;
    private String estado;

    public Categoria(String nom_categoria, String email, String estado) {
        this.nom_categoria = nom_categoria;
        this.email = email;
        this.estado = estado;
    }

    public Categoria(Long id, String nom_categoria, String email, String estado) {
        this.id = id;
        this.nom_categoria = nom_categoria;
        this.email = email;
        this.estado = estado;
    }

    public Long getId() { return id; }

    public String getNom_categoria() { return nom_categoria; }

    public String getEmail() { return email; }

    public String getEstado() { return estado; }
}