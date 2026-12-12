package ecole;

public class Main {
    public static void main(String[] args){
        Etudiant e1=new Etudiant("Amiri","Chaima","Chaimaar@gmail.com","E01");
        e1.ajouterNote(15);
        e1.ajouterNote(12);
        Etudiant e2=new Etudiant("Ben Messaoud","Asma","AsmabenMessaoud@gmail.com","E02");
        e2.ajouterNote(16);
        e2.ajouterNote(15);
        Enseignant p1=new Enseignant("Fathallah","Karim","karim.Fathallah@gaiml.con","Java",3);
        Enseignant p2=new Enseignant("Hajji","Amel","amel.hajji@gmail.com","Bases de donnes",3);
        Personne[] personnes={e1,e2,p1,p2};
        for (int i=0;i<personnes.length;i++){
            System.out.println(("____________________"));
            personnes[i].afficherInfos();
        }

    }
}
