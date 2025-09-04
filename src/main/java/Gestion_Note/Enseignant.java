package Gestion_Note;

public class Enseignant extends Person{
    private String Specialiter;

    public Enseignant(int id, String email, String numero_tel, String nom, String prenom, String date_naissance, String specialiter) {
        super(id, email, numero_tel, nom, prenom, date_naissance);
        Specialiter = specialiter;
    }

    public String getSpecialiter() {
        return Specialiter;
    }

    public void setSpecialiter(String specialiter) {
        Specialiter = specialiter;
    }
}
