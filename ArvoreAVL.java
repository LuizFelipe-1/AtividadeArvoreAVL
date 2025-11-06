import java.util.Arrays;

class No {
    int chave;
    int altura;
    No esquerda;
    No direita;

    No(int chave) {
        this.chave = chave;
        this.altura = 1;
    }
}

public class ArvoreAVL {
    No raiz;

    private int altura(No n) {
        if (n == null) {
            return 0;
        }
        return n.altura;
    }

    private void atualizarAltura(No n) {
        if (n != null) {
            n.altura = 1 + Math.max(altura(n.esquerda), altura(n.direita));
        }
    }

    private int obterFatorBalanceamento(No n) {
        if (n == null) {
            return 0;
        }
        return altura(n.esquerda) - altura(n.direita);
    }

    private No rotacaoDireita(No z) {
        System.out.println("...Executando Rotação à Direita em " + z.chave);
        No y = z.esquerda;
        No T3 = y.direita;

        y.direita = z;
        z.esquerda = T3;

        atualizarAltura(z);
        atualizarAltura(y);

        return y;
    }

    private No rotacaoEsquerda(No z) {
        System.out.println("...Executando Rotação à Esquerda em " + z.chave);
        No y = z.direita;
        No T2 = y.esquerda;

        y.esquerda = z;
        z.direita = T2;

        atualizarAltura(z);
        atualizarAltura(y);

        return y;
    }

    public void inserir(int chave) {
        System.out.println("\n--- Inserindo " + chave + " ---");
        raiz = inserirRecursivo(raiz, chave);
    }

    private No inserirRecursivo(No no, int chave) {
        if (no == null) {
            return new No(chave);
        }

        if (chave < no.chave) {
            no.esquerda = inserirRecursivo(no.esquerda, chave);
        } else if (chave > no.chave) {
            no.direita = inserirRecursivo(no.direita, chave);
        } else {
            return no;
        }

        atualizarAltura(no);

        int balanceamento = obterFatorBalanceamento(no);

        if (balanceamento > 1 && chave < no.esquerda.chave) {
            System.out.println("...Detectado Desbalanceamento: Caso EE (Rotação à Direita)");
            return rotacaoDireita(no);
        }

        if (balanceamento < -1 && chave > no.direita.chave) {
            System.out.println("...Detectado Desbalanceamento: Caso DD (Rotação à Esquerda)");
            return rotacaoEsquerda(no);
        }

        if (balanceamento > 1 && chave > no.esquerda.chave) {
            System.out.println("...Detectado Desbalanceamento: Caso ED (Rotação Dupla)");
            no.esquerda = rotacaoEsquerda(no.esquerda);
            return rotacaoDireita(no);
        }

        if (balanceamento < -1 && chave < no.direita.chave) {
            System.out.println("...Detectado Desbalanceamento: Caso DE (Rotação Dupla)");
            no.direita = rotacaoDireita(no.direita);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    private void imprimirEstruturaArvore(No no, String indentacao, boolean ultimo) {
        if (no != null) {
            System.out.print(indentacao);
            if (ultimo) {
                System.out.print("R----");
                indentacao += "     ";
            } else {
                System.out.print("L----");
                indentacao += "|    ";
            }
            int fb = obterFatorBalanceamento(no);
            System.out.println(no.chave + "(FB=" + fb + ")");
            imprimirEstruturaArvore(no.esquerda, indentacao, false);
            imprimirEstruturaArvore(no.direita, indentacao, true);
        }
    }

    public void imprimirArvore() {
        System.out.println("\n--- Estrutura da Árvore Atual ---");
        if (raiz == null) {
            System.out.println("Árvore vazia.");
            return;
        }
        imprimirEstruturaArvore(raiz, "", true);
    }
}
