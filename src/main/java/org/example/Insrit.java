package org.example;

import lombok.Getter;

@Getter

public class Insrit extends Utilisateur{
    private boolean isInscrit;

    public Insrit(int id, String nom, String prenom, String email, boolean isInscrit) {
        super(id, nom, prenom, email);
        this.isInscrit = true;
    }


    @Override
    public String afficherInfo() {
        return "";
    }
}
