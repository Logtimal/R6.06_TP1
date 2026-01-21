package org.example;

/**
 * Représente un compte bancaire avec ses opérations de crédit, débit et virement.
 * Un compte est identifié par un numéro unique, associé à un titulaire,
 * et possède un solde qui peut être positif, nul ou négatif dans la limite du découvert autorisé.
 */
public class Compte {
    public static final double DECOUVERT_MAXIMAL_AUTORISE_PAR_DEFAUT = 800.0;
    public static final double DEBIT_MAXIMAL_AUTORISE_PAR_DEFAUT = 1000.0;

    private final int numeroCompte;
    private final Titulaire titulaire;
    private double solde;
    private double decouvertMaximalAutorise;
    private double debitMaximalAutorise;

    /**
     * Construit un compte avec le numéro et le titulaire spécifiés.
     * Le solde initial est 0, le découvert maximal autorisé est 800€, le débit maximal autorisé est 1000€.
     *
     * @param numeroCompte le numéro unique du compte (doit être positif)
     * @param titulaire    le titulaire du compte
     * @throws IllegalArgumentException si le numéro de compte est négatif ou si le titulaire est null
     */
    public Compte(int numeroCompte, Titulaire titulaire) {
        this(numeroCompte, titulaire, 0.0, DECOUVERT_MAXIMAL_AUTORISE_PAR_DEFAUT, DEBIT_MAXIMAL_AUTORISE_PAR_DEFAUT);
    }

    /**
     * Construit un compte avec le numéro, le titulaire et le solde initial spécifiés.
     * Le découvert maximal autorisé est 800€, le débit maximal autorisé est 1000€.
     *
     * @param numeroCompte le numéro unique du compte (doit être positif)
     * @param titulaire    le titulaire du compte
     * @param soldeInitial le solde initial du compte
     * @throws IllegalArgumentException si le numéro de compte est négatif ou si le titulaire est null
     */
    public Compte(int numeroCompte, Titulaire titulaire, double soldeInitial) {
        this(numeroCompte, titulaire, soldeInitial, DECOUVERT_MAXIMAL_AUTORISE_PAR_DEFAUT, DEBIT_MAXIMAL_AUTORISE_PAR_DEFAUT);
    }

    /**
     * Construit un compte avec tous les paramètres spécifiés.
     *
     * @param numeroCompte            le numéro unique du compte (doit être positif)
     * @param titulaire               le titulaire du compte
     * @param soldeInitial            le solde initial du compte
     * @param decouvertMaximalAutorise le découvert maximal autorisé (doit être positif)
     * @param debitMaximalAutorise     le débit maximal autorisé (doit être positif)
     * @throws IllegalArgumentException si un paramètre est invalide
     */
    public Compte(int numeroCompte, Titulaire titulaire, double soldeInitial,
                  double decouvertMaximalAutorise, double debitMaximalAutorise) {
        if (numeroCompte < 0) {
            throw new IllegalArgumentException("Le numéro de compte doit être positif");
        }
        if (titulaire == null) {
            throw new IllegalArgumentException("Le titulaire ne peut pas être null");
        }
        if (decouvertMaximalAutorise < 0) {
            throw new IllegalArgumentException("Le découvert maximal autorisé doit être positif");
        }
        if (debitMaximalAutorise < 0) {
            throw new IllegalArgumentException("Le débit maximal autorisé doit être positif");
        }

        this.numeroCompte = numeroCompte;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.decouvertMaximalAutorise = decouvertMaximalAutorise;
        this.debitMaximalAutorise = debitMaximalAutorise;
    }

    /**
     * Retourne le numéro du compte.
     *
     * @return le numéro du compte
     */
    public int getNumeroCompte() {
        return numeroCompte;
    }

    /**
     * Retourne le titulaire du compte.
     *
     * @return le titulaire du compte
     */
    public Titulaire getTitulaire() {
        return titulaire;
    }

    /**
     * Retourne le solde actuel du compte.
     *
     * @return le solde du compte en euros
     */
    public double getSolde() {
        return solde;
    }

    /**
     * Retourne le découvert maximal autorisé pour ce compte.
     *
     * @return le découvert maximal autorisé en euros
     */
    public double getDecouvertMaximalAutorise() {
        return decouvertMaximalAutorise;
    }

    /**
     * Modifie le découvert maximal autorisé pour ce compte.
     *
     * @param decouvertMaximalAutorise le nouveau découvert maximal autorisé (doit être positif)
     * @throws IllegalArgumentException si le découvert maximal autorisé est négatif
     */
    public void setDecouvertMaximalAutorise(double decouvertMaximalAutorise) {
        if (decouvertMaximalAutorise < 0) {
            throw new IllegalArgumentException("Le découvert maximal autorisé doit être positif");
        }
        this.decouvertMaximalAutorise = decouvertMaximalAutorise;
    }

    /**
     * Retourne le débit maximal autorisé pour ce compte.
     *
     * @return le débit maximal autorisé en euros
     */
    public double getDebitMaximalAutorise() {
        return debitMaximalAutorise;
    }

    /**
     * Modifie le débit maximal autorisé pour ce compte.
     *
     * @param debitMaximalAutorise le nouveau débit maximal autorisé (doit être positif)
     * @throws IllegalArgumentException si le débit maximal autorisé est négatif
     */
    public void setDebitMaximalAutorise(double debitMaximalAutorise) {
        if (debitMaximalAutorise < 0) {
            throw new IllegalArgumentException("Le débit maximal autorisé doit être positif");
        }
        this.debitMaximalAutorise = debitMaximalAutorise;
    }

    /**
     * Retourne le montant du découvert actuel.
     * Le découvert est 0 si le solde est positif ou nul, sinon c'est la valeur absolue du solde.
     *
     * @return le montant du découvert en euros
     */
    public double getDecouvert() {
        return solde < 0 ? Math.abs(solde) : 0.0;
    }

    /**
     * Indique si le compte est à découvert.
     *
     * @return true si le solde est négatif, false sinon
     */
    public boolean estADecouvert() {
        return solde < 0;
    }

    /**
     * Calcule le montant maximal de débit autorisé actuellement.
     * Ce montant dépend du solde actuel et du débit maximal autorisé,
     * tout en respectant la limite du découvert maximal autorisé.
     *
     * @return le montant maximal de débit autorisé en euros
     */
    public double getMontantDebitAutorise() {
        double limiteDecouvert = solde + decouvertMaximalAutorise;
        return Math.min(debitMaximalAutorise, limiteDecouvert);
    }

    /**
     * Crédite le compte du montant spécifié.
     *
     * @param montant le montant à créditer (doit être strictement positif)
     * @throws IllegalArgumentException si le montant est négatif ou nul
     */
    public void crediter(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant à créditer doit être strictement positif");
        }
        solde += montant;
    }

    /**
     * Débite le compte du montant spécifié.
     * Le montant ne doit pas dépasser le débit maximal autorisé.
     * Le solde résultant ne doit pas être inférieur à -decouvertMaximalAutorise.
     *
     * @param montant le montant à débiter (doit être strictement positif)
     * @throws IllegalArgumentException si le montant est invalide, dépasse le débit maximal autorisé
     *                                  ou si le solde résultant dépasserait le découvert maximal autorisé
     */
    public void debiter(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant à débiter doit être strictement positif");
        }
        if (montant > debitMaximalAutorise) {
            throw new IllegalArgumentException("Le montant à débiter dépasse le débit maximal autorisé");
        }
        double nouveauSolde = solde - montant;
        if (nouveauSolde < -decouvertMaximalAutorise) {
            throw new IllegalArgumentException("Solde insuffisant : le découvert maximal autorisé serait dépassé");
        }
        solde = nouveauSolde;
    }

    /**
     * Effectue un virement depuis ce compte vers le compte bénéficiaire.
     * Ce compte est débité et le compte bénéficiaire est crédité du même montant.
     *
     * @param montant      le montant à virer (doit être strictement positif)
     * @param beneficiaire le compte bénéficiaire du virement
     * @throws IllegalArgumentException si le montant est invalide, si le bénéficiaire est null,
     *                                  ou si les conditions de débit ne sont pas respectées
     */
    public void virement(double montant, Compte beneficiaire) {
        if (beneficiaire == null) {
            throw new IllegalArgumentException("Le compte bénéficiaire ne peut pas être null");
        }
        debiter(montant);
        beneficiaire.crediter(montant);
    }

    @Override
    public String toString() {
        return "Compte n°" + numeroCompte +
                " | Titulaire: " + titulaire +
                " | Solde: " + String.format("%.2f", solde) + "€" +
                " | Découvert: " + (estADecouvert() ? String.format("%.2f", getDecouvert()) + "€" : "non");
    }
}

