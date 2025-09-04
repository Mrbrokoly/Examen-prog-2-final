package Gestion_Note;

public class matiere {
    private int id;
    private label Label;
    private int credits;
    private Enseignant enseignant_ducours;

    public matiere(int id, label label, int credits, Enseignant enseignant_ducours) {
        this.id = id;
        Label = label;
        this.credits = credits;
        this.enseignant_ducours = enseignant_ducours;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public label getLabel() {
        return Label;
    }

    public void setLabel(label label) {
        Label = label;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Enseignant getEnseignant_ducours() {
        return enseignant_ducours;
    }

    public void setEnseignant_ducours(Enseignant enseignant_ducours) {
        this.enseignant_ducours = enseignant_ducours;
    }
}
