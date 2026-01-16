
public class Main {

    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria(1.0);

        System.out.println("Elementos:");
        arvore.imprimirEmOrdem();
        System.out.println("Altura inicial: " + arvore.getAltura());

        arvore.inserirNumero(5.0);
        arvore.inserirNumero(3.5);
        arvore.inserirNumero(7.5);
        arvore.inserirNumero(15.0);
        arvore.inserirNumero(32.7);
        arvore.inserirNumero(-1.0);

        System.out.println("\nElementos:");
        arvore.imprimirEmOrdem();
        System.out.println("Altura final: " + arvore.getAltura());
    }

}