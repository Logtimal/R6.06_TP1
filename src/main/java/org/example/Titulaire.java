package org.example;

/**
 * Représente le titulaire d'un compte bancaire.
 * Une fois créé, un titulaire est immuable.
 */
public class Titulaire {
    private final String nom;
    private final String prenom;
    private final String adresse;

    /**
     * Construit un titulaire avec nom, prénom et adresse.
     *
     * @param nom     le nom du titulaire
     * @param prenom  le prénom du titulaire
     * @param adresse l'adresse du titulaire
     * @throws IllegalArgumentException si un des paramètres est null ou vide
     */
    public Titulaire(String nom, String prenom, String adresse) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être null ou vide");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom ne peut pas être null ou vide");
        }
        if (adresse == null || adresse.trim().isEmpty()) {
            throw new IllegalArgumentException("L'adresse ne peut pas être null ou vide");
        }
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " - " + adresse;
    }
}

