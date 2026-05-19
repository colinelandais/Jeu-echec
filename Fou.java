package pieces;
import fonction.*;
import jeu.*;

public class Fou extends Piece {

    public Fou(boolean noir) {
        super(noir);
    }

    @Override
    public boolean isValidMove(Position from, Position to, boolean couleur, Plateau plateau) {

        int from_x = from.getX();
        int from_y = from.getY();
        int to_x = to.getX();
        int to_y = to.getY();

        //----------------------------------------------------------------------------------------

        if(from.getX() == to.getX() && from.getY() == to.getY()){ // statique
            return false;
        }

        //----------------------------------------------------------------------------------------

        // Déplacement correct suivant les règles ?

        int dx = to_x - from_x ;
        int dy = to_y - from_y ;
        int direc_x = Integer.signum(dx) ;
        int direc_y = Integer.signum(dy) ;
        int x = from_x + direc_x ; // pour ne pas vérifier la case de départ sinon mouvement invalide
        int y = from_y + direc_y ; // pour ne pas vérifier la case de départ sinon mouvement invalide

        if (Math.abs(dx) != Math.abs(dy)){
            return false ; // mouvement illegal car pas en diagonal
        }

        //----------------------------------------------------------------------------------------

        // Le chemin est libre ?
        while (x != to_x && y != to_y) { // tant qu'on arrive pas à la case d'arrivée sans la compter
            Position p_inter = new Position(x, y) ; // déplacement
            if (plateau.getPiece(p_inter) != null){ // il y a une pièce sur le chemin
                return false ;
            }
            x += direc_x ;
            y += direc_y ;
        }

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