package jeu;

import fonction.*;
import pieces.*;

public abstract class Plateau {

    protected Grid<Piece> grille;
    protected final int rows;
    protected final int cols;
 
    protected Plateau(int rows, int cols) { // créatino du plateau avec les dimensions voulues
        this.rows = rows;
        this.cols = cols;
        this.grille = new Grid<>(rows, cols);
        conditionsInitiales(); // placement des pièces spécifiques aux échecs
    }

    protected abstract void conditionsInitiales(); // placement d'un jeu d'échec

    protected void ajoute(Piece piece, Position pos) {
        grille.set(pos.getY(), pos.getX(), piece); // placer une piece sur le plateau
    }

    public Piece getPiece(Position pos) {
        return grille.get(pos.getY(), pos.getX()); // récupère une piece sur le plateau
    }

    public boolean estEchec(boolean couleur){
        Position chercheRoi = null ;

        // On cherche la position du roi
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                Piece piece = grille.get(i, j) ; 
                if (piece instanceof Roi && piece.estNoir() == couleur) { // si c'est un roi de la bonne couleur
                    chercheRoi = new Position(j, i); // on a inversé colonne et ligne quelque part -> à modifier
                }
            }
        }

        // On regarde si une pièce adverse peut prendre le roi
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                Piece piece = grille.get(i, j) ; 
                if(piece != null && piece.estNoir() != couleur){ // si il y a une pièce adverse sur la case
                    Position from = new Position(j,i) ;
                    if(piece.isValidMove(from, chercheRoi, piece.estNoir(), this)){
                        return true ; // une piece met le roi en échec
                    }
                }
            }
        }

        return false ; // tout va bien le roi garde sa tête
    }

    public boolean coupExiste(boolean couleur){
        
        // On récupère chaque pièce de l'échiquier pour trouver les pièces couleur
            for(int i = 0; i < 8; i++){
                for(int j = 0; j < 8; j++){
                    Piece piece = grille.get(i, j) ;
                    Position pos = new Position(j, i) ; 
                    
                    if(piece != null){

                        // On vérifie pour chaque positino si on peut déplacer la pièce en question dessus

                        if(piece.estNoir() == couleur){
                            for(int x = 0; x < 8; x++){
                                for(int y = 0; y < 8; y++){

                                    Position to = new Position(x,y) ; 
                                    Piece depart = getPiece(pos); // de quelle pièce on parle
                                    Piece arrive = getPiece(to); // de quelle pièce on parle

                                    // déjà on vérifie que le mouvement est légal
                                    if(piece.isValidMove(pos, to, couleur, this)){

                                        // on bouge la pièce pour être sûre qu'on ne met pas son roi en échec

                                        grille.set(pos.getY(), pos.getX(), null); // la case de départ devient vide
                                        grille.set(to.getY(), to.getX(), depart); // la case d'arrivée accueille la pièce déplacée

                                        if(estEchec(couleur)==false){

                                            grille.set(pos.getY(), pos.getX(), depart); // la piece de départ revient à sa place
                                            grille.set(to.getY(), to.getX(), arrive); // pareil pour la piece mangée
                                            return true ; // il existe au moins un coup légal

                                        }

                                        else{ // si on met son roi en échec

                                            grille.set(pos.getY(), pos.getX(), depart); // la piece de départ revient à sa place
                                            grille.set(to.getY(), to.getX(), arrive); // pareil pour la piece mangée

                                            // on continue à tester les pièces

                                        }

                                    }
                                }
                            }
                        }
                    }
                }
            }

        return false ; // aucun mouvement n'est légal
    }

    public boolean estMat(boolean couleur){

        if(estEchec(couleur) == true && coupExiste(couleur) == false){
            return true ;
        }
        else{
            return false ;
        }
    }

    public boolean estPat(boolean couleur){

        if(estEchec(couleur) == false && coupExiste(couleur) == false){
            return true ;
        }
        else{
            return false ;
        }
    }

    public boolean estPromotion(Position from, Position to, boolean couleur){

        Piece piece = getPiece(to) ; // vu qu'on vérifie APRES avoir joué le coup le pion est déjà sur l'arrivée pas sur la case de départ
        int ligne = to.getY() ; // sur quelle ligne on va

        if(piece instanceof Pion){ // si c'est bien un pion

            if(couleur){
                if(ligne == 0){
                    return true ;
                }
                return false ;
            }
            else{
                if(ligne==7){
                    return true ;
                }
                return false ;
            }
        }

        return false ;
    }

    public void ajouteReine(Position to, boolean couleur){
        Piece piece = new Reine(couleur);
        grille.set(to.getY(), to.getX(), piece);
    }

    public void ajouteFou(Position to, boolean couleur){
        Piece piece = new Fou(couleur);
        grille.set(to.getY(), to.getX(), piece);
    }

    public void ajouteTour(Position to, boolean couleur){
        Piece piece = new Tour(couleur);
        grille.set(to.getY(), to.getX(), piece);
    }

    public void ajouteCavalier(Position to, boolean couleur){
        Piece piece = new Cavalier(couleur);
        grille.set(to.getY(), to.getX(), piece);
    }

    public boolean petitRoque(Position from, boolean couleur){

        Piece roi = getPiece(from);

        Position position_inter1 = new Position(5, from.getY()) ;
        Position position_inter2 = new Position(6, from.getY()) ;
        Position position_tour = new Position(7, from.getY()) ;

        Piece inter1 = getPiece(position_inter1) ;
        Piece inter2 = getPiece(position_inter2) ;
        Piece tour = getPiece(position_tour) ;

        if(!(roi instanceof Roi) || !roi.isFirstMove() || estEchec(couleur)){ // on vérifie les conditions du roi
            return false ;
        }

        if(tour instanceof Tour && !tour.isFirstMove()){ // on vérifie les conditions du tour
            return false ;
        }

        if(inter1 != null || inter2 != null){ // chemin pas libre
            return false ;
        }

        return true ; // petit roque accepté

    }

    public boolean grandRoque(Position from, boolean couleur){

        Piece roi = getPiece(from);

        Position position_inter1 = new Position(3, from.getY()) ;
        Position position_inter2 = new Position(2, from.getY()) ;
        Position position_inter3 = new Position(1, from.getY()) ;
        Position position_tour = new Position(0, from.getY()) ;

        Piece inter1 = getPiece(position_inter1) ;
        Piece inter2 = getPiece(position_inter2) ;
        Piece inter3 = getPiece(position_inter3) ;
        Piece tour = getPiece(position_tour) ;

        if(!(roi instanceof Roi) || !roi.isFirstMove() || estEchec(couleur)){ // on vérifie les conditions du roi
            return false ;
        }

        if(tour instanceof Tour && !tour.isFirstMove()){ // on vérifie les conditions du tour
            return false ;
        }

        if(inter1 != null || inter2 != null || inter3 != null){ // chemin pas libre
            return false ;
        }

        return true ; // grand roque accepté

    }

    public void joue(Position from, Position to, boolean couleur) {
        
        Piece piece = getPiece(from); // de quelle pièce on part
        Piece arrive = getPiece(to); // sur quelle pièce on arrive

        if (piece == null ){ // pas de pièce sélectionnée
            throw new InvalidMoveException("Il n'y a pas de pièce sur la case de départ");
        }
        if (couleur != piece.estNoir() ){ // pas ton tour
            throw new InvalidMoveException("Vous ne pouvez pas déplacer une pièce adverse");
        }

        // On joue le coup

        if(petitRoque(from, couleur) && to.getX() == 6){

            int ligne = from.getY() ;
            Position position_tour = new Position(7, ligne) ;
            Piece tour = getPiece(position_tour) ;

            // déplaeement chelou du roi
            grille.set(ligne, from.getX(), null); // la case de départ devient vide
            grille.set(ligne, 6, piece); // la case d'arrivée accueille la pièce déplacée

            // same pour la tour
            grille.set(ligne, 7, null); // la case de départ devient vide
            grille.set(ligne, 5, tour); // la case d'arrivée accueille la pièce déplacée

            if (estEchec(couleur)){ // son propre roi est mis en échec

                // On annule le coup
                grille.set(ligne, from.getX(), piece); // la case de départ devient vide
                grille.set(ligne, 6, null); // la case d'arrivée accueille la pièce déplacée

                grille.set(ligne, 7, tour); // la case de départ devient vide
                grille.set(ligne, 5, null); // la case d'arrivée accueille la pièce déplacée
                
                throw new InvalidMoveException("Vous ne pouvez pas mettre votre Roi en échec. Entrez un nouveau coup.");

            }

            piece.setMoved(); // ce n'est plus le premier mouvement de la pièce
            tour.setMoved(); // ce n'est plus le premier mouvement de la pièce

            return ;

        }

        if(grandRoque(from, couleur) && to.getX() == 1){

            int ligne = from.getY() ;
            Position position_tour = new Position(0, ligne) ;
            Piece tour = getPiece(position_tour) ;

            // déplaeement chelou du roi
            grille.set(ligne, from.getX(), null); // la case de départ devient vide
            grille.set(ligne, 2, piece); // la case d'arrivée accueille la pièce déplacée

            // same pour la tour
            grille.set(ligne, 0, null); // la case de départ devient vide
            grille.set(ligne, 3, tour); // la case d'arrivée accueille la pièce déplacée

            if (estEchec(couleur)){ // son propre roi est mis en échec

                // On annule le coup
                grille.set(ligne, from.getX(), piece); // la case de départ devient vide
                grille.set(ligne, 2, null); // la case d'arrivée accueille la pièce déplacée

                grille.set(ligne, 0, tour); // la case de départ devient vide
                grille.set(ligne, 3, null); // la case d'arrivée accueille la pièce déplacée
                
                throw new InvalidMoveException("Vous ne pouvez pas mettre votre Roi en échec. Entrez un nouveau coup.");

            }

            piece.setMoved(); // ce n'est plus le premier mouvement de la pièce
            tour.setMoved(); // ce n'est plus le premier mouvement de la pièce

            return ;

        }

        if (!(piece.isValidMove(from, to, couleur, this))){ // mouvement incorrect
            throw new InvalidMoveException("Ce mouvement n'est pas possible"); // on le met après les roques parce que sinon détecte mouvement illégal
        }

        else{

            grille.set(from.getY(), from.getX(), null); // la case de départ devient vide
            grille.set(to.getY(), to.getX(), piece); // la case d'arrivée accueille la pièce déplacée

            // Mais il faut être sûre que ça ne mette pas son roi en échec avant de le valider définitivement

            if (estEchec(couleur)){ // son propre roi est mis en échec

                // On annule le coup
                grille.set(from.getY(), from.getX(), piece); // la piece de départ revient à sa place
                grille.set(to.getY(), to.getX(), arrive); // pareil pour la piece mangée
                throw new InvalidMoveException("Vous ne pouvez pas mettre votre Roi en échec. Entrez un nouveau coup.");

            }
            
        }

        piece.setMoved(); // ce n'est plus le premier mouvement de la pièce

    }

    //-------------------------------------------------------- IAG -------------------------------------------------------- //
    
    @Override

    public String toString() {

        StringBuilder sb = new StringBuilder();

        for (int i = rows - 1; i >= 0; i--) {   // 8 → 1
            sb.append((i + 1) + " ");

            for (int j = 0; j < cols; j++) {

                Piece p = grille.get(i, j);

                if (p == null) {
                    sb.append(" . ");
                } 
                
                else {
                    sb.append(String.format("%2s ", p.toString()));
                }
            }

            sb.append("\n");
        }

        sb.append("  ");
        for (int j = 0; j < cols; j++) {
            sb.append(" " + (char) ('A' + j) + " ");
        }

        sb.append("\n");

        return sb.toString();
    }

}