package bowling;

import java.util.LinkedHashMap;
import java.util.Map;

public class PartieMultiJoueurs implements IPartieMultiJoueurs{
    private Map<String, PartieMonoJoueur> parties;
    private String[] nomJoueurs;
    private int indexJoueur;

    public PartieMultiJoueurs() {
        this.parties = null;
        this.nomJoueurs = null;
        this.indexJoueur = 0;
    }


    @Override
    public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
        if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
            throw new IllegalArgumentException("Il faut au moins un joueur");
        }

        this.nomJoueurs = nomsDesJoueurs;
        this.indexJoueur = 0;
        this.parties = new LinkedHashMap<>();

        for (String nom : nomsDesJoueurs) {
            parties.put(nom, new PartieMonoJoueur());
        }

        return message();
    }

    @Override
    public String enregistreLancer(int quilles) {
        if (parties == null) {
            throw new IllegalStateException("La partie n'est pas démarrée");
        }
        String joueur = nomJoueurs[indexJoueur];
        PartieMonoJoueur partieJoueur = parties.get(joueur);
        boolean rejouer = partieJoueur.enregistreLancer(quilles);
        if (tousLesJoueursOntFini()) {
            return "Partie terminée";
        }
        if (!rejouer) {
            indexJoueur = (indexJoueur + 1) % nomJoueurs.length;
        }
        return message();
    }

    @Override
    public int scorePour(String nomDuJoueur) {
        if (parties == null || !parties.containsKey(nomDuJoueur)) {
            throw new IllegalArgumentException("Joueur inconnu");
        }
        return parties.get(nomDuJoueur).score();
    }

    public boolean tousLesJoueursOntFini() {
        for (PartieMonoJoueur partie : parties.values()) {
        if (!partie.estTerminee()) {
            return false;
            }
        }
        return true;
    }

    public String message() {
        String playerName = nomJoueurs[indexJoueur];
        PartieMonoJoueur p = parties.get(playerName);
        return "Prochain tir : joueur " + playerName +
                ", tour n° " + p.numeroTourCourant() +
                ", boule n° " + p.numeroProchainLancer();
    }

    public boolean estTerminee() {
        for (PartieMonoJoueur p : parties.values()) {
            if (!p.estTerminee()) {
                return false;
            }
        }
        return true;
    }
    
}
