package pieces;
import fonction.*;
import jeu.*;

public class Reine extends Piece {

    public Reine(boolean noir) {
        super(noir);
    }

    @Override

    // On suppose que les Position ont bien été renseignées de manière correcte
    // et que la pièce sélectionnée au départ est bien une Reine de la couleur du joueur actuel

    public boolean isValidMove(Position from, Position to, boolean couleur, Plateau plateau) {
        
        Piece fou = new Fou(couleur) ; // on crée un fou pour tester ses déplacements
        Piece tour = new Tour(couleur) ; // pareil avec la tour

        if(fou.isValidMove(from, to, couleur, plateau)==true || tour.isValidMove(from, to, couleur, plateau)==true ){ 
            return true ; // si au moins 1 des 2 peut se déplacer alors la reine aussi
        }

        return false ; // si aucun des deux ne peut se déplacer alors la reine non plus
    }

}