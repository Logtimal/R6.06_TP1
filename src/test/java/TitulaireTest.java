import org.example.Titulaire;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TitulaireTest {

    private Titulaire titulaire;

    @BeforeEach
    void setUp() {
        titulaire = new Titulaire("Dupont", "Jean", "12 rue de la Paix, 75000 Paris");
    }

    @Test
    @DisplayName("Test création d'un titulaire valide")
    void testCreationTitulaireValide() {
        // given / when
        Titulaire t = new Titulaire("Martin", "Sophie", "5 avenue des Champs, 44000 Nantes");

        // then
        assertEquals("Martin", t.getNom());
        assertEquals("Sophie", t.getPrenom());
        assertEquals("5 avenue des Champs, 44000 Nantes", t.getAdresse());
    }

    @Test
    @DisplayName("Test getters du titulaire")
    void testGetters() {
        // given / when / then
        assertEquals("Dupont", titulaire.getNom());
        assertEquals("Jean", titulaire.getPrenom());
        assertEquals("12 rue de la Paix, 75000 Paris", titulaire.getAdresse());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    @DisplayName("Test création avec nom invalide")
    void testCreationAvecNomInvalide(String nomInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Titulaire(nomInvalide, "Jean", "12 rue de la Paix")
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    @DisplayName("Test création avec prénom invalide")
    void testCreationAvecPrenomInvalide(String prenomInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Titulaire("Dupont", prenomInvalide, "12 rue de la Paix")
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    @DisplayName("Test création avec adresse invalide")
    void testCreationAvecAdresseInvalide(String adresseInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Titulaire("Dupont", "Jean", adresseInvalide)
        );
    }

    @Test
    @DisplayName("Test toString du titulaire")
    void testToString() {
        // given / when
        String result = titulaire.toString();

        // then
        assertTrue(result.contains("Jean"));
        assertTrue(result.contains("Dupont"));
        assertTrue(result.contains("12 rue de la Paix, 75000 Paris"));
    }

    @ParameterizedTest
    @CsvSource({
            "Dupont, Jean, 12 rue de la Paix",
            "Martin, Sophie, 5 avenue des Champs",
            "Bernard, Paul, 1 place de la République",
            "Durand, Marie, 10 boulevard Victor Hugo"
    })
    @DisplayName("Test création de plusieurs titulaires valides")
    void testCreationPlusieursTitulaires(String nom, String prenom, String adresse) {
        // given / when
        Titulaire t = new Titulaire(nom, prenom, adresse);

        // then
        assertNotNull(t);
        assertEquals(nom, t.getNom());
        assertEquals(prenom, t.getPrenom());
        assertEquals(adresse, t.getAdresse());
    }
}

