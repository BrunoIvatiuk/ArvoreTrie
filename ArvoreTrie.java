public class ArvoreTrie {
    private Node raiz;

    public ArvoreTrie() {
        this.raiz = new Node();
    }

    public void inserir(String string) {
        Node atual = this.raiz;
        int tamanho_string = string.length();

        for (int i = 0; i < tamanho_string; i++) {
            int indice_caracter = string.charAt(i) - 'a';
            if (atual.getFilho(indice_caracter) == null)
                atual.setFilho((string.charAt(i) - 'a'), new Node());
            atual = atual.getFilho(indice_caracter);
        }

        atual.setLetraFinal(true);
    }

    public boolean buscar(String string) {
        Node atual = this.raiz;
        int tamanho_string = string.length();

        for (int i = 0; i < tamanho_string; i++) {
            int indice_caracter = string.charAt(i) - 'a';
            if (atual.getFilho(indice_caracter) == null)
                return false;
            atual = atual.getFilho(indice_caracter);
        }

        return atual.getLetraFinal();
    }

    public boolean remover(String string) {
        Node atual = this.raiz;
        int tamanho_string = string.length() + 1;
        Node nodes_percorridos[] = new Node[tamanho_string];
        boolean palavra_existe = false;

        for (int i = 0; i < tamanho_string; i++) {
            if (atual == null)
                return false;
            
            nodes_percorridos[i] = atual;
            if (i == (tamanho_string - 1) && atual.getLetraFinal()) {
                palavra_existe = true;
                atual.setLetraFinal(false);
            }
            if (i < tamanho_string - 1) 
                atual = atual.getFilho(string.charAt(i) - 'a');
        }

        boolean tem_filhos = false;
        if (palavra_existe) {
            for (int i = (tamanho_string - 1); i > 0; i--) {
                if (nodes_percorridos[i].getLetraFinal())
                    break;
    
                tem_filhos = false;
    
                for (int j = 0; j < 26; j++) {
                    if (nodes_percorridos[i].getFilho(j) != null) {
                        tem_filhos = true;
                        break;
                    }
                }
    
                if (!tem_filhos)
                    nodes_percorridos[i-1].setFilho((string.charAt(i-1) - 'a'), null);
                    
            }
            return true;

        }
        return false;
    }
}
