package pieces;
import fonction.*;
import jeu.*;

public class Pion extends Piece {

    public Pion(boolean noir) {
        super(noir);
    }

    @Override
    public boolean isValidMove(Position from, Position to, boolean couleur, Plateau plateau) {

        int from_x = from.getX();
        int from_y = from.getY();
        int to_x = to.getX();
        int to_y = to.getY();
        int dx = Math.abs(from_x - to_x) ;
        int dy = to_y - from_y ; 
        Piece p_arrivee = plateau.getPiece(to);
        int direction = 1 ;

        if(this.estNoir()){ // direction du déplacement suivant la couleur du pion
            direction = -1 ;
        } 

        //----------------------------------------------------------------------------------------

        if(from.getX() == to.getX() && from.getY() == to.getY()){ // statique
            return false;
        }

        //----------------------------------------------------------------------------------------

        // Déplacement correct suivant les règles ?

        // Avance de 1

        if( dx==0 && dy==direction){
            if(p_arrivee == null){ // case libre
                return true; 
            }
        }

        // Avance de 2

        if(dx==0 && dy==2*direction){
            if(!isFirstMove()){ // ne peut avancer de 2 cases que si c'est son premier mouvement
                return false;
            }
            Position p_inter = new Position(from_x, from_y + direction) ; // le chemin est libre 
            if(plateau.getPiece(p_inter) != null){
                return false ;
            }
            if(p_arrivee == null){ // case libre
                return true; 
            }
        }

        // Mange en diagonale

        if(dx==1 && dy==direction){
            if(p_arrivee != null && p_arrivee.estNoir() != this.estNoir()){ // case occupée par la couleur adverse
                return true; 
            }
        }

        //----------------------------------------------------------------------------------------

        return false ; // le mouvement est invalide
    }

}