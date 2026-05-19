import fonction.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import jeu.*;

public class JeuEchec {

    public static void main(String[] args) {

        Echiquier e = new Echiquier(); // on crée un nouveau plateau
        Scanner sc = new Scanner(System.in);

        boolean tourNoir = false ; // les blancs commencent

        System.out.println("");
        System.out.println(e); // affichage de l'échiquier
        System.out.println("");
        System.out.println("Pour jouer un coup, renseignez les coordonnées comme suit : A2 A4");
        System.out.println("Vous pouvez quitter la partie en tapant : quitter");
        System.out.println("Vous pouvez visualiser une partie déjà sauvegardée en tapant : sauvegarde");
        System.out.println("");

        while(true){ // on reste dans la boucle tant que la partie n'est pas finie

            if(!tourNoir){
                System.out.print("Prochain coup Blanc : ");
                System.out.println("");
            }
            else{
                System.out.print("Prochain coup Noir : ");
                System.out.println("");
            }

            String entree = sc.nextLine() ; // on récupère la commande du joueur
            String[] coups = entree.split(" ") ; // on sépare lettre et chiffre pour convertir

            if(entree.equalsIgnoreCase("quitter")){ // on distingue pas majuscule/minuscule
                System.out.println("Vous avez quitté la partie.");
                System.out.println("");
                break ; // on sort de la boucle donc fin de la partie
            }

            //-------------------- Aucune idée de comment j'ai réussi à le faire fonctionner mais il est là ------------------------// 

            if(entree.equalsIgnoreCase("sauvegarde")){

                System.out.println("Quelle partie voulez-vous visualiser : pat, mat ou roque ?") ;

                String quoi = sc.nextLine() ; // on récupère la commande du joueur

                String partie = quoi + ".txt" ;

                try (BufferedReader br = new BufferedReader(new FileReader(partie))) {

                    String line;

                    while ((line = br.readLine()) != null) {
                        
                        String[] coup = line.split(",") ;

                        for(int i=0;i<coup.length;i++){

                            String[] a_jouer = coup[i].split(" ") ;
                            
                            Position from = new Position(a_jouer[0]) ;
                            Position to = new Position(a_jouer[1]) ;

                            e.joue(from, to, tourNoir);

                            System.out.println("Coup numéro " + (i+1) +  " : " + coup[i]);
                            System.out.println("");
                            System.out.println(e); // affichage de l'échiquier
                            System.out.println("");

                            tourNoir = !tourNoir ;
                        }

                    }
                    
                } catch (IOException exc) {
                    exc.printStackTrace();
                }

                break ;
            }

            //-----------------------------------------------------------------------------------------------------------------//

            if (coups.length != 2 || coups[0].length() != 2 || coups[1].length() != 2){  // si il y a plus de 2 coordonnées renseignées
                System.out.println("Veuillez rentrer les positions comme dans cet exemple : A2 A3") ;
                System.out.println("");
                continue ; // on reprend au début de la boucle donc on ne change pas de joueur
            }

            try{

                Position from = new Position(coups[0]) ;
                Position to = new Position(coups[1]) ;
                
                e.joue(from, to, tourNoir);

                if(e.estPromotion(from, to, tourNoir)){

                    while (true) { // on met une boucle au cas où le joueur sait pas écrire

                        System.out.print("Votre pion va être promu ! Veuillez rentrer la pièce par laquelle vous voulez le remplacer : reine, fou, tour, cavalier.");
                        String promo = sc.nextLine() ;

                        if(promo.equalsIgnoreCase("reine")){
                            e.ajouteReine(to, tourNoir);
                            break ;
                        }

                        else if(promo.equalsIgnoreCase("fou")){
                            e.ajouteFou(to, tourNoir);
                            break ;
                        }

                        else if(promo.equalsIgnoreCase("tour")){
                            e.ajouteTour(to, tourNoir);
                            break ;
                        }

                        else if(promo.equalsIgnoreCase("cavalier")){
                            e.ajouteCavalier(to, tourNoir);
                            break ;
                        }

                        else{
                            System.out.println("Veuillez rentrer une pièce parmi cette liste : reine, fou, tour, cavalier") ;
                            System.out.println("");
                        }
                    
                    }
                    
                }

                if(e.estMat(!tourNoir)){ // on teste le mat avant l'échec sinon on affiche "échec" + "mat"

                    if(tourNoir){

                        System.out.println("Échec et mat ! Les noirs ont gagné la partie !") ;
                        System.out.println("");
                        System.out.println("");
                        System.out.println(e); // affichage de l'échiquier
                        System.out.println("");
                        break ; 

                    }

                    else{

                        System.out.println("Échec et mat ! Les blancs ont gagné la partie !") ;
                        System.out.println("");
                        System.out.println("");
                        System.out.println(e); // affichage de l'échiquier
                        System.out.println("");
                        break ;

                    }

                }

                if(e.estPat(!tourNoir)){

                    System.out.println("Pat ! Aucun coup légal n'est possible, match nul !") ;
                    System.out.println("");
                    System.out.println("");
                    System.out.println(e); // affichage de l'échiquier
                    System.out.println("");
                    break ;

                }

                if(e.estEchec(!tourNoir)){

                    if(tourNoir){
                        System.out.println("Le Roi blanc est en échec !") ;
                        System.out.println("");
                    }

                    else{
                        System.out.println("Le Roi noir est en échec !") ;
                        System.out.println("");
                    }

                }

                tourNoir = !tourNoir ; // change de joueur

                System.out.println("");
                System.out.println(e); // affichage de l'échiquier
                System.out.println("");

            }

            catch (InvalidMoveException ex){
                System.out.println(ex.getMessage());
            }
            catch (Exception ex){
                ex.printStackTrace();
            }

        }
    }
}