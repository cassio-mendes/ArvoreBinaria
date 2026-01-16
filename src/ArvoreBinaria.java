
public class ArvoreBinaria {

    private Double raiz;
    private ArvoreBinaria galhoEsquerda, galhoDireita;
    private int altura;

    public ArvoreBinaria() {
        this.raiz = null;
        this.galhoEsquerda = null;
        this.galhoDireita = null;
        this.altura = 0;
    }

    public ArvoreBinaria(Double raiz) {
        this.raiz = raiz;
        this.galhoEsquerda = new ArvoreBinaria();
        this.galhoDireita = new ArvoreBinaria();
        this.altura = 1;
    }

    public void inserirNumero(Double numero) {
        if(numero.equals(this.raiz)) { //Número já existente na árvore
            System.out.println("ERRO!! " + numero + " já existe na árvore!!");
            return;
        }

        if(this.raiz == null) { //Galho vazio
            this.raiz = numero;
            this.galhoEsquerda = new ArvoreBinaria();
            this.galhoDireita = new ArvoreBinaria();

        } else if(numero < this.raiz) { //Esquerda
            if(this.galhoEsquerda.raiz == null)
                this.galhoEsquerda = new ArvoreBinaria(numero);
            else
                this.galhoEsquerda.inserirNumero(numero);

        } else { //(numero > this.raiz) ---> Direita
            if(this.galhoDireita.raiz == null)
                this.galhoDireita = new ArvoreBinaria(numero);
            else
                this.galhoDireita.inserirNumero(numero);
        }

        //A altura da árvore é 1 + a maior altura entre os galhos da direita e da esquerda
        this.altura = 1 + Math.max(this.calcularAltura(this.galhoEsquerda), this.calcularAltura(this.galhoDireita));
    }

    public int calcularAltura(ArvoreBinaria galho) {
        //Se o galho é uma folha, retorna altura 0, senão, retorna a altura do galho
        return (galho == null || galho.raiz == null) ? 0 : galho.altura;
    }

    public int getAltura() {
        return this.altura;
    }

    public void imprimirEmOrdem() {
        if (this.raiz == null) //Se o galho atual está vazio
            return;

        //Busca toda a árvore da esquerda
        this.galhoEsquerda.imprimirEmOrdem();

        System.out.println(this.raiz);

        //Busca toda a árvore da direita
        this.galhoDireita.imprimirEmOrdem();
    }

}
