package model;

public class Cursos {
    private Long ID_curso;
    private String nom_curso;
    private Long categoria;

    public Cursos(String nom_curso, Long categoria) {
        this.nom_curso = nom_curso;
        this.categoria = categoria;
    }

    public Cursos(Long ID_curso, String nom_curso, Long categoria) {
        this.ID_curso = ID_curso;
        this.nom_curso = nom_curso;
        this.categoria = categoria;
    }

    public Long getID_curso() { return ID_curso; }

    public String getNom_curso() { return nom_curso; }

    public Long getCategoria() { return categoria; }
}