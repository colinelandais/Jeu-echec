package pieces;
import fonction.*;
import jeu.*;

public abstract class Piece {

    protected final boolean noir;

    protected Piece(boolean noir) {
        this.noir = noir;
    }

    protected boolean firstMove = true; 

    public boolean isFirstMove() { // indique que la pièce n'a pas déjà bougé
        return firstMove;
    }

    public void setMoved() { // indique que la pièce a déjà bougé
        firstMove = false;
    }

    public boolean estNoir() { // indique la couleur de la pièce
        return noir;
    }

    public abstract boolean isValidMove(Position from, Position to, boolean couleur, Plateau plateau);

    // Chachou (à comprendre)
    @Override
    public String toString() {
        String nom = getClass().getSimpleName().substring(0, 2);

        if (noir) {
            return nom.toUpperCase();   // noms en majuscule pour les pièces noires
        } 
        
        else {
        return nom.toLowerCase();   // noms en minuscule pour les pièces blanches
        }
    }

}