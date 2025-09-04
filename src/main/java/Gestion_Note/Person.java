package Gestion_Note;

public class Person {
    private int id;
    private String email ;
    private String numero_tel;
    private String nom;
    private String prenom;
    private String Date_naissance;


    public Person(int id, String email, String numero_tel, String nom, String prenom, String date_naissance) {
        this.id = id;
        this.email = email;
        this.numero_tel = numero_tel;
        this.nom = nom;
        this.prenom = prenom;
        Date_naissance = date_naissance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumero_tel() {
        return numero_tel;
    }

    public void setNumero_tel(String numero_tel) {
        this.numero_tel = numero_tel;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getDate_naissance() {
        return Date_naissance;
    }

    public void setDate_naissance(String date_naissance) {
        Date_naissance = date_naissance;
    }
}
