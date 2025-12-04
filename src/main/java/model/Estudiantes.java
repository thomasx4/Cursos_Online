package model;

public class Estudiantes {
    private Long ID_estudiantes;
    private String nom_curso;
    private String email;

    public Estudiantes(String nom_curso, String email) {
        this.nom_curso = nom_curso;
        this.email = email;
    }

    public Estudiantes(Long ID_estudiantes, String nom_curso, String email) {
        this.ID_estudiantes = ID_estudiantes;
        this.nom_curso = nom_curso;
        this.email = email;
    }

    public Long getID_estudiantes() { return ID_estudiantes; }

    public String getNom_curso() { return nom_curso; }

    public String getEmail() { return email; }
}