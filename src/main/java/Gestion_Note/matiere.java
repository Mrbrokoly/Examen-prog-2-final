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
}
