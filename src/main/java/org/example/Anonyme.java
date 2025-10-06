package org.example;

import lombok.Getter;

@Getter

public class Anonyme extends Utilisateur{
    private String identifiant;

    public Anonyme(int id, String nom, String prenom, String email, String identifiant) {
        super(id, nom, prenom, email);
        this.identifiant = identifiant;
    }

    @Override
    public String afficherInfo() {
        return "Anonyme{" +
                "identifiant='" + identifiant + '\'' +
                '}';
    }
}
