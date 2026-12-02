
package garages;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.PrintStream;
import java.util.*;

 /**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
@RequiredArgsConstructor
@ToString
public class Voiture {

    @Getter
    @NonNull
    private final String immatriculation;

    @ToString.Exclude
    private final List<Stationnement> myStationnements = new LinkedList<>();

    /**
     * Fait rentrer la voiture au garage.
     */
    public void entreAuGarage(Garage g) throws IllegalStateException {

        // Vérifier que la voiture n'est pas déjà dans un garage
        if (estDansUnGarage()) {
            throw new IllegalStateException(
                "La voiture est déjà dans un garage."
            );
        }

        // Créer un nouveau stationnement
        Stationnement s = new Stationnement(this, g);

        // Ajouter le stationnement à la liste
        myStationnements.add(s);
    }

    /**
     * Fait sortir la voiture du garage.
     */
    public void sortDuGarage() throws IllegalStateException {

        // Vérifier que la voiture est dans un garage
        if (!estDansUnGarage()) {
            throw new IllegalStateException(
                "La voiture n'est dans aucun garage."
            );
        }

        // Récupérer le dernier stationnement
        Stationnement dernier =
            myStationnements.get(myStationnements.size() - 1);

        // Terminer le stationnement
        dernier.terminer();
    }

    /**
     * Calcule l'ensemble des garages visités.
     */
    public Set<Garage> garagesVisites() {

        Set<Garage> garages = new LinkedHashSet<>();

        // Parcourir tous les stationnements
        for (Stationnement s : myStationnements) {
            garages.add(s.getGarageVisite());
        }

        return garages;
    }

    /**
     * Détermine si la voiture est actuellement dans un garage.
     */
    public boolean estDansUnGarage() {

        // Aucun stationnement : la voiture n'est pas dans un garage
        if (myStationnements.isEmpty()) {
            return false;
        }

        // Vérifier si le dernier stationnement est toujours en cours
        Stationnement dernier =
            myStationnements.get(myStationnements.size() - 1);

        return dernier.estEnCours();
    }

    /**
     * Imprime les garages visités et leurs stationnements.
     */
    public void imprimeStationnements(PrintStream out) {

        // Parcourir les garages visités
        for (Garage garage : garagesVisites()) {

            // Afficher le garage
            out.println(garage + ":");

            // Afficher les stationnements associés à ce garage
            for (Stationnement s : myStationnements) {

                if (s.getGarageVisite().equals(garage)) {
                    out.println("\t\t" + s);
                }
            }
        }
    }
}
