package fonction;

public class Position {

    private final int x; //colonne
    private final int y; // ligne

    public int getX(){ // getter pour récupérer la coordonnée de départ x
        return x;
    }

    public int getY(){ // getter pour récupérer la coordonnée de départ y
        return y ;
    }

    public Position(int x, int y) { // position de départ
        this.x = x;
        this.y = y;
    }

    public Position(Position depart, int dx, int dy) { // position d'arrivée
        this.x = depart.getX() + dx ;
        this.y = depart.getY() + dy ; 
    }

    //-------------------------------------------------------- IAG -------------------------------------------------------- //

    public String toCoordonnee() {
    String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    int n = x;
    String lettre = "";

    while (n > 0) {
        n -= 1;
        lettre = alphabet.charAt(n % 26) + lettre;
        n /= 26;
    }

    return lettre + (y + 1);
    }

    public Position(String coordonnee) {
    String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // Séparer lettre(s) et chiffre(s)
    String lettres = coordonnee.replaceAll("[^A-Z]", "");
    String chiffres = coordonnee.replaceAll("[^0-9]", "");

    int col = 0;
    int c = lettres.length() - 1;

    for (int i = 0; i < lettres.length(); i++) {
        int valeur = alphabet.indexOf(lettres.charAt(i)) + 1;
        col += valeur * Math.pow(26, c);
        c--;
    }

    this.x = col - 1;
    this.y = Integer.parseInt(chiffres) - 1;
    
    }

    @Override
    public String toString(){
    return "(" + x + "," + y + ")";
    }

}