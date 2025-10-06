import org.example.*;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

public class Test {
    private Utilisateur utilisateur;
    private Insrit insrit;
    private Anonyme anonyme;
    private Publication publication;
    private Message message;
    private List<Message> messages;


    @BeforeEach
    public void setUp() {
        this.utilisateur = new Utilisateur(1, "Rakotondrabe", "Jean", "jeanrakotondrabe@gmail.com");
        this.insrit = new Insrit(2, "Vololona", "Patricia", "patricia.vololona@gmail.com", true);
        this.anonyme = new Anonyme(3, "Rabenja", "Solo", "solo.rabenja@gmail.com", "123456789");
        this.messages = new ArrayList<Message>();
        this.publication = new Publication(1, utilisateur, "generation Z");
    }
}
