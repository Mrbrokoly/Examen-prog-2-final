package Gestion_Note;

public class Etudiant extends Person{
    private String Groupe ;
    private Tuteurs tuteurs;

    public Etudiant(int id, String email, String numero_tel, String nom, String prenom, String date_naissance, String groupe, Tuteurs tuteurs) {
        super(id, email, numero_tel, nom, prenom, date_naissance);
        Groupe = groupe;
        this.tuteurs = tuteurs;
    }

    public String getGroupe() {
        return Groupe;
    }

    public void setGroupe(String groupe) {
        Groupe = groupe;
    }

    public Tuteurs getTuteurs() {
        return tuteurs;
    }

    public void setTuteurs(Tuteurs tuteurs) {
        this.tuteurs = tuteurs;
    }
}
