package Gestion_Note;

import java.time.Instant;
import java.time.LocalDate;

public class Examen {
    private int id_examen;
    private String titre;
    private matiere matiere_examen;
    private Instant ;
    private int coefficient;





    public Examen(int id_examen, String titre, matiere matiere_examen, Instant date_examen, int coefficient) {
        this.id_examen = id_examen;
        this.titre = titre;
        this.matiere_examen = matiere_examen;
        Date_examen = date_examen;
        this.coefficient = coefficient;
    }

    public int getId_examen() {
        return id_examen;
    }

    public void setId_examen(int id_examen) {
        this.id_examen = id_examen;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public matiere getMatiere_examen() {
        return matiere_examen;
    }

    public void setMatiere_examen(matiere matiere_examen) {
        this.matiere_examen = matiere_examen;
    }

    public Instant getDate_examen() {
        return Date_examen;
    }

    public void setDate_examen(Instant date_examen) {
        Date_examen = date_examen;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }
    public double getGradeExamen(Examen examen ,Etudiant etudiant Instant   {

    }
}


