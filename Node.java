public class Node {
    private boolean letra_final;
    private Node[] filhos;

    public Node() {
        this.letra_final = false;
        this.filhos = new Node[26];
    }



    public boolean getLetraFinal() {
        return this.letra_final;
    }
    
    public void setLetraFinal(boolean letra_final) {
        this.letra_final = letra_final;
    }



    public Node getFilho(int indice) {
        if (indice >= 0 && indice < 26)
            return this.filhos[indice];
        return null;
    }

    public void setFilho(int indice, Node no) {
        if (indice >= 0 && indice < 26)
            filhos[indice] = no;
    }
}