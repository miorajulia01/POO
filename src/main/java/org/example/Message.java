package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.List;



@AllArgsConstructor
@Getter

public class Message {
    private String texte;
    private Instant dateCreation;
    private boolean isConfidential;
}


