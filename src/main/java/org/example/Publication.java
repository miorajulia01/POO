package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter

public class Publication {
    private int identifiant;
    private Utilisateur utilisateur;
    private List<Message> messages;

    public String afficherMessages(Utilisateur utilisateur) {
        if (utilisateur.isInscrit == true) {
            return utilisateur.inscrit.afficherInfo();
        }
        else{
            return utilisateur.anonyme.afficherInfo();
        }
    }

    public void ajouterMessage(Message message) {
        messages.add(message);
    }

}


