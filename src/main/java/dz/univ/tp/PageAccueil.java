package dz.univ.tp;

/** Construit le titre affiché par index.jsp. */
public class PageAccueil {

    public String titre(int version) {
        if (version < 1) {
            throw new IllegalArgumentException("La version doit être >= 1");
        }
        return "Application Web CI - Version " + version;
    }
}
