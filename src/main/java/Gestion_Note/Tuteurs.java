package Gestion_Note;

public class Tuteurs extends Person{
    private  String Lien_etudiant;

    public Tuteurs(int id, String email, String numero_tel, String nom, String prenom, String date_naissance, String lien_etudiant) {
        super(id, email, numero_tel, nom, prenom, date_naissance);
        this.Lien_etudiant = lien_etudiant;
    }
}
