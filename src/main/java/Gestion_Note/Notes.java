package Gestion_Note;

import java.time.LocalDate;

public class Notes {
        private Examen examen;
        private float valeur;
        private String historique_valeur;
        private LocalDate date_changement_motif;

        public Notes(Examen examen, float valeur, String historique_valeur, LocalDate date_changement_motif) {
            this.examen = examen;
            this.valeur = 0;
            this.historique_valeur = historique_valeur;
            this.date_changement_motif = date_changement_motif;
        }

        public Examen getExamen() {
            return examen;
        }

        public void setExamen(Examen examen) {
            this.examen = examen;
        }

        public float getValeur() {
            return valeur;
        }

        public void setValeur(float valeur) {
            this.valeur = valeur;
        }

        public String getHistorique_valeur_changer() {
            return historique_valeur;
        }

        public void setHistorique_valeur_changer(String historique_valeur_changer) {
            historique_valeur = historique_valeur;
        }

        public LocalDate getDate_changement_motif() {
            return date_changement_motif;
        }

        public void setDate_changement_motif(LocalDate date_changement_motif) {
            this.date_changement_motif = date_changement_motif;
        }


    }




