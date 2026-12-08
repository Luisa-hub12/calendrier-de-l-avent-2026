public class bissextile {
    public static boolean estBissextile(int annee) {
        if (annee % 400 == 0) return true;
        if (annee % 100 == 0) return false;
        return annee % 4 == 0;
    }
}
