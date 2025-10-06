package org.example;


import lombok.Getter;
import lombok.ToString;

@Getter
@ToString

public abstract class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String email;

    public Utilisateur(int id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public abstract String afficherInfo();
}
