package com.PI.safenanny.Entities;

public enum DocumentType {

    // Diplômes
    BAC,
    BAC_STSS,
    LICENCE,
    MASTER,
    SUPERIEUR,

    // Formations Médicales
    AIDE_SOIGNANTE,
    INFIRMIERE,
    AUXILIAIRE_PUERICULTURE,

    // Secourisme
    PSC1,
    BAFA,
    PREMIERS_SECOURS,
    SECOURISME,

    // Autres documents importants
    CASIER_JUDICIAIRE,
    CNI,
    ATTESTATION_EXPERIENCE,
    CERTIFICAT_LANGUE,
    AUTRE;

    // Méthode utilitaire pour recherche flexible
    public static DocumentType fromString(String text) {
        if (text == null) return null;
        for (DocumentType type : DocumentType.values()) {
            if (type.name().equalsIgnoreCase(text) ||
                    type.name().replace("_", "").equalsIgnoreCase(text.replace("_", ""))) {
                return type;
            }
        }
        return AUTRE;
    }
}
