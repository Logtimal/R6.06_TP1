import org.example.Compte;
import org.example.Titulaire;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CompteTest {

    private Titulaire titulaire;
    private Compte compte;

    @BeforeEach
    void setUp() {
        titulaire = new Titulaire("Dupont", "Jean", "12 rue de la Paix, 75000 Paris");
        compte = new Compte(1001, titulaire);
    }

    @AfterEach
    void tearDown() {
        compte = null;
        titulaire = null;
    }

    @Test
    @DisplayName("Test création compte avec constructeur minimal")
    void testCreationCompteMinimal() {
        // given / when
        Compte c = new Compte(1001, titulaire);

        // then
        assertEquals(1001, c.getNumeroCompte());
        assertEquals(titulaire, c.getTitulaire());
        assertEquals(0.0, c.getSolde(), 0.001);
        assertEquals(800.0, c.getDecouvertMaximalAutorise(), 0.001);
        assertEquals(1000.0, c.getDebitMaximalAutorise(), 0.001);
    }

    @Test
    @DisplayName("Test création compte avec solde initial")
    void testCreationCompteAvecSoldeInitial() {
        // given / when
        Compte c = new Compte(1002, titulaire, 1500.0);

        // then
        assertEquals(1002, c.getNumeroCompte());
        assertEquals(1500.0, c.getSolde(), 0.001);
        assertEquals(800.0, c.getDecouvertMaximalAutorise(), 0.001);
        assertEquals(1000.0, c.getDebitMaximalAutorise(), 0.001);
    }

    @Test
    @DisplayName("Test création compte avec tous les paramètres")
    void testCreationCompteComplet() {
        // given / when
        Compte c = new Compte(1003, titulaire, 2000.0, 1500.0, 2000.0);

        // then
        assertEquals(1003, c.getNumeroCompte());
        assertEquals(2000.0, c.getSolde(), 0.001);
        assertEquals(1500.0, c.getDecouvertMaximalAutorise(), 0.001);
        assertEquals(2000.0, c.getDebitMaximalAutorise(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -100})
    @DisplayName("Test création compte avec numéro négatif")
    void testCreationCompteNumeroNegatif(int numeroInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Compte(numeroInvalide, titulaire)
        );
    }

    @Test
    @DisplayName("Test création compte avec titulaire null")
    void testCreationCompteTitulaireNull() {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Compte(1001, null)
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    @DisplayName("Test création compte avec découvert maximal négatif")
    void testCreationCompteDecouvertNegatif(double decouvertInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Compte(1001, titulaire, 0.0, decouvertInvalide, 1000.0)
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    @DisplayName("Test création compte avec débit maximal négatif")
    void testCreationCompteDebitMaximalNegatif(double debitInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                new Compte(1001, titulaire, 0.0, 800.0, debitInvalide)
        );
    }

    @Test
    @DisplayName("Test getters basiques du compte")
    void testGettersBasiques() {
        // given / when / then
        assertEquals(1001, compte.getNumeroCompte());
        assertEquals(titulaire, compte.getTitulaire());
        assertEquals(0.0, compte.getSolde(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, 100.0",
            "500.0, 500.0",
            "1000.0, 1000.0",
            "0.01, 0.01"
    })
    @DisplayName("Test créditer le compte")
    void testCrediter(double montant, double soldeAttendu) {
        // given / when
        compte.crediter(montant);

        // then
        assertEquals(soldeAttendu, compte.getSolde(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.0})
    @DisplayName("Test créditer avec montant invalide")
    void testCrediterMontantInvalide(double montantInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.crediter(montantInvalide)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, -100.0",
            "500.0, -500.0",
            "800.0, -800.0"
    })
    @DisplayName("Test débiter le compte")
    void testDebiter(double montant, double soldeAttendu) {
        // given / when
        compte.debiter(montant);

        // then
        assertEquals(soldeAttendu, compte.getSolde(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.0})
    @DisplayName("Test débiter avec montant invalide")
    void testDebiterMontantInvalide(double montantInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.debiter(montantInvalide)
        );
    }

    @Test
    @DisplayName("Test débiter au-delà du débit maximal autorisé")
    void testDebiterAuDelaDebitMaximal() {
        // given
        double montantTropGrand = 1001.0;

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.debiter(montantTropGrand)
        );
    }

    @Test
    @DisplayName("Test débiter au-delà du découvert maximal autorisé")
    void testDebiterAuDelaDecouvertMaximal() {
        // given
        double montantTropGrand = 801.0;

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.debiter(montantTropGrand)
        );
    }

    @Test
    @DisplayName("Test débiter exactement le découvert maximal autorisé")
    void testDebiterExactementDecouvertMaximal() {
        // given / when
        compte.debiter(800.0);

        // then
        assertEquals(-800.0, compte.getSolde(), 0.001);
    }

    @Test
    @DisplayName("Test compte n'est pas à découvert initialement")
    void testCompteNonDecouvert() {
        // given / when / then
        assertFalse(compte.estADecouvert());
        assertEquals(0.0, compte.getDecouvert(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, 100.0",
            "500.0, 500.0",
            "800.0, 800.0"
    })
    @DisplayName("Test compte à découvert")
    void testCompteDecouvert(double montantDebite, double decouvertAttendu) {
        // given / when
        compte.debiter(montantDebite);

        // then
        assertTrue(compte.estADecouvert());
        assertEquals(decouvertAttendu, compte.getDecouvert(), 0.001);
    }

    @Test
    @DisplayName("Test montant débit autorisé avec solde positif")
    void testMontantDebitAutoriseSoldePositif() {
        // given
        compte.crediter(500.0);

        // when
        double montantAutorise = compte.getMontantDebitAutorise();

        // then
        assertEquals(1000.0, montantAutorise, 0.001);
    }

    @Test
    @DisplayName("Test montant débit autorisé avec solde à zéro")
    void testMontantDebitAutoriseSoldeZero() {
        // given / when
        double montantAutorise = compte.getMontantDebitAutorise();

        // then
        assertEquals(800.0, montantAutorise, 0.001);
    }

    @Test
    @DisplayName("Test montant débit autorisé avec solde négatif")
    void testMontantDebitAutoriseSoldeNegatif() {
        // given
        compte.debiter(500.0);

        // when
        double montantAutorise = compte.getMontantDebitAutorise();

        // then
        assertEquals(300.0, montantAutorise, 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "1200.0, 1200.0",
            "1500.0, 1500.0",
            "2000.0, 2000.0"
    })
    @DisplayName("Test modification découvert maximal autorisé")
    void testModificationDecouvertMaximalAutorise(double nouveauDecouvert, double attendu) {
        // given / when
        compte.setDecouvertMaximalAutorise(nouveauDecouvert);

        // then
        assertEquals(attendu, compte.getDecouvertMaximalAutorise(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    @DisplayName("Test modification découvert maximal avec valeur négative")
    void testModificationDecouvertMaximalNegatif(double decouvertInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.setDecouvertMaximalAutorise(decouvertInvalide)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "1500.0, 1500.0",
            "2000.0, 2000.0",
            "5000.0, 5000.0"
    })
    @DisplayName("Test modification débit maximal autorisé")
    void testModificationDebitMaximalAutorise(double nouveauDebit, double attendu) {
        // given / when
        compte.setDebitMaximalAutorise(nouveauDebit);

        // then
        assertEquals(attendu, compte.getDebitMaximalAutorise(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    @DisplayName("Test modification débit maximal avec valeur négative")
    void testModificationDebitMaximalNegatif(double debitInvalide) {
        // given / when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.setDebitMaximalAutorise(debitInvalide)
        );
    }

    @Test
    @DisplayName("Test virement valide entre deux comptes")
    void testVirementValide() {
        // given
        Titulaire titulaire2 = new Titulaire("Martin", "Sophie", "5 avenue des Champs");
        Compte compteBeneficiaire = new Compte(1002, titulaire2, 500.0);
        compte.crediter(1000.0);

        // when
        compte.virement(300.0, compteBeneficiaire);

        // then
        assertEquals(700.0, compte.getSolde(), 0.001);
        assertEquals(800.0, compteBeneficiaire.getSolde(), 0.001);
    }

    @Test
    @DisplayName("Test virement avec bénéficiaire null")
    void testVirementBeneficiaireNull() {
        // given
        compte.crediter(1000.0);

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.virement(300.0, null)
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.0})
    @DisplayName("Test virement avec montant invalide")
    void testVirementMontantInvalide(double montantInvalide) {
        // given
        Titulaire titulaire2 = new Titulaire("Martin", "Sophie", "5 avenue des Champs");
        Compte compteBeneficiaire = new Compte(1002, titulaire2);
        compte.crediter(1000.0);

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.virement(montantInvalide, compteBeneficiaire)
        );
    }

    @Test
    @DisplayName("Test virement dépassant le découvert maximal")
    void testVirementDepassantDecouvert() {
        // given
        Titulaire titulaire2 = new Titulaire("Martin", "Sophie", "5 avenue des Champs");
        Compte compteBeneficiaire = new Compte(1002, titulaire2);

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.virement(900.0, compteBeneficiaire)
        );
    }

    @Test
    @DisplayName("Test virement dépassant le débit maximal")
    void testVirementDepassantDebitMaximal() {
        // given
        Titulaire titulaire2 = new Titulaire("Martin", "Sophie", "5 avenue des Champs");
        Compte compteBeneficiaire = new Compte(1002, titulaire2);
        compte.crediter(5000.0);

        // when / then
        assertThrows(IllegalArgumentException.class, () ->
                compte.virement(1500.0, compteBeneficiaire)
        );
    }

    @Test
    @DisplayName("Test toString du compte")
    void testToString() {
        // given / when
        String result = compte.toString();

        // then
        assertNotNull(result);
        assertTrue(result.contains("1001"));
        assertTrue(result.contains("0"));
    }

    @Test
    @DisplayName("Test constantes par défaut")
    void testConstantesParDefaut() {
        // given / when / then
        assertEquals(800.0, Compte.DECOUVERT_MAXIMAL_AUTORISE_PAR_DEFAUT, 0.001);
        assertEquals(1000.0, Compte.DEBIT_MAXIMAL_AUTORISE_PAR_DEFAUT, 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "1000.0, 500.0, 500.0",
            "2000.0, 1000.0, 1000.0",
            "500.0, 300.0, 200.0"
    })
    @DisplayName("Test scénario complet crédit-débit")
    void testScenarioCompletCreditDebit(double montantCredit, double montantDebit, double soldeAttendu) {
        // given / when
        compte.crediter(montantCredit);
        compte.debiter(montantDebit);

        // then
        assertEquals(soldeAttendu, compte.getSolde(), 0.001);
    }

    @Test
    @DisplayName("Test scénario complet avec virement et découvert")
    void testScenarioCompletAvecDecouvert() {
        // given
        Titulaire titulaire2 = new Titulaire("Martin", "Sophie", "5 avenue des Champs");
        Compte compte2 = new Compte(1002, titulaire2, 1000.0);

        // when
        compte.crediter(500.0);
        compte.debiter(700.0);
        compte2.virement(300.0, compte);

        // then
        assertTrue(compte2.estADecouvert());
        assertFalse(compte.estADecouvert());
        assertEquals(100.0, compte.getSolde(), 0.001);
        assertEquals(-300.0, compte2.getSolde(), 0.001);
    }
}

