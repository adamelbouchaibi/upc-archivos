package foro;

public class Autor {

    private String nick;
    private int karma;

    public Autor(String nick) {
        // TODO: Implementar (karma empieza a 0)
        this.karma = 0;
        this.nick=nick;
    }

    public String getNick() {
        // TODO: Implementar
        return this.nick;
    }

    public int getKarma() {
        // TODO: Implementar
        return this.karma;
    }

    public void sumarKarma(int puntos) {
        // TODO: Implementar
        this.karma=this.karma+puntos;
    }

    @Override
    public String toString() {
        // TODO: Implementar -> "@" + nick + " (karma: " + karma + ")"
        StringBuilder sb = new StringBuilder();
        
        sb.append("@").append(this.nick).append(" (karma: ").append(this.karma).append("\n");
        return sb.toString();
    }
}
