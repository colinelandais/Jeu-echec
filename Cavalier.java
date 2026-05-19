package pieces;
import fonction.*;
import jeu.*;

public class Cavalier extends Piece {

    public Cavalier(boolean noir) {
        super(noir);
    }

    @Override
    public boolean isValidMove(Position from, Position to, boolean couleur, Plateau plateau) {

        int from_x = from.getX();
        int from_y = from.getY();
        int to_x = to.getX();
        int to_y = to.getY();
        int dx = Math.abs(from_x - to_x) ;
        int dy = Math.abs(from_y - to_y) ;

        //----------------------------------------------------------------------------------------

        if(from.getX() == to.getX() && from.getY() == to.getY()){ // statique
            return false;
        }

        //----------------------------------------------------------------------------------------

        // Déplacement correct suivant les règles ?

        if(!((dx == 2 && dy == 1) || (dx == 1 && dy == 2))){
            return false ;
        }

        //----------------------------------------------------------------------------------------

        // Pas besoin de vérifier le chemin puisque le cavalier peut sauter par dessus les pièces, alliées comme ennemies
        
        //----------------------------------------------------------------------------------------

        // Arrivée libre ? occupée ? mangeable ?
        Piece p_arrivee = plateau.getPiece(to);
        if (p_arrivee != null){ // il y a une piece sur la case d'arrivée
            if(p_arrivee.estNoir() == this.estNoir()){ // une piece de la même couleur est présente sur la case d'arrivée
                return false ;
            }
        }

        //----------------------------------------------------------------------------------------

        return true ; // le mouvement est valide
    }
}