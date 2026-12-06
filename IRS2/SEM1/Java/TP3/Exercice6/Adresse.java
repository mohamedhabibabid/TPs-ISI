public record Adresse(String numero, String rue, String codePostal, String ville) {
    @Override public String toString() { return numero + " " + rue + ", " + codePostal + " " + ville; }
}
