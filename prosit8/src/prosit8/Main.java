package prosit8;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();


        societe.ajouterEmploye(new Employe(1, "Ali", "Ben Salah", "IT", 3));
        societe.ajouterEmploye(new Employe(2, "Sami", "Trabelsi", "RH", 2));
        societe.ajouterEmploye(new Employe(3, "Noura", "Ayari", "IT", 1));
        societe.ajouterEmploye(new Employe(4, "Leila", "Mansour", "Finance", 4));

        System.out.println("📋 Liste des employés :");
        societe.displayEmploye();

        System.out.println("\n🔍 Recherche par nom (Ali) : " + societe.rechercherEmploye("Ali"));

        System.out.println("\n📂 Employés du département IT :");
        for (Employe e : societe.rechercherParDepartement("IT")) {
            System.out.println(e);
        }

        System.out.println("\n📊 Tri par ID :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n📊 Tri par département, grade, nom :");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();
    }
}
