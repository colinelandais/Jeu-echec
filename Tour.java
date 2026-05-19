package pieces;
import fonction.*;
import jeu.*;

public class Tour extends Piece {

    public Tour(boolean noir) {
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
        if (from_x != to_x && from_y != to_y){
            return false ; // mouvement illegal car pas en ligne
        }

        //----------------------------------------------------------------------------------------

        // Le chemin est libre ?
        if (from_x == to_x){ // pour les déplacements verticaux

            if (from_y < to_y){ // vers le haut
                for (int i = 1; i < (to_y - from_y) ; i++) {
                    Position p_inter = new Position(from_x, from_y+i) ; // déplacement
                    if (plateau.getPiece(p_inter) != null){ // il y a une pièce sur le chemin
                        return false ;
                    }
                }
            }

            if (from_y > to_y){ // vers le bas
                for (int i = 1; i < (from_y - to_y); i++) {
                    Position p_inter = new Position(from_x, from_y-i) ; // déplacement
                    if (plateau.getPiece(p_inter) != null){ // il y a une pièce sur le chemin
                        return false ;
                    }
                }
            } 
        }

        //----------------------------------------------------------------------------------------

        // Le chemin est libre ?
        if (from_y == to_y){ // pour les déplacements horizontaux

            if (from_x < to_x){ // vers la droite
                for (int i = 1; i < (to_x - from_x) ; i++) {
                    Position p_inter = new Position(from_x+i, from_y) ; // déplacement
                    if (plateau.getPiece(p_inter) != null){ // il y a une pièce sur le chemin
                        return false ;
                    }
                }
            }

            if (from_x > to_x){ // vers la gauche
                for (int i = 1; i < (from_x - to_x); i++) {
                    Position p_inter = new Position(from_x-i, from_y) ; // déplacement
                    if (plateau.getPiece(p_inter) != null){ // il y a une pièce sur le chemin
                        return false ;
                    }
                }
            } 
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