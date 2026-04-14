package tp3;

public class ETUDIANT {
    private String Cne;
    private  double Note ;
    public ETUDIANT( String Cne , double Note){
        this .Cne = Cne ;
        this. Note = Note ;
    }
    public void Afficher (){
        System.out.println( "ETUDIANT[ CNE :"+ Cne+"NOTE :"+ Note +"].");
    }
    @Override
    public String toString(){
        return "ETUDIANT[ CNE :"+ Cne+"NOTE :"+ Note +"].";
    }
    public boolean estAdmis (){
        return this.Note>= 12;

    }
    public String getCne() {

        return Cne;
    }
    public double getNote() {

        return Note;
    }
    public void setNote(double Note) {

        this.Note = Note;
    }
    public void setCne(String Cne) {
        this.Cne = Cne;
    }

    public static void main(String[] args){
        ETUDIANT E1 = new ETUDIANT("BBB245157"  , 18.98);
        E1.Afficher();
    }
}
