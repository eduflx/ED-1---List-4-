public class Question4 {

    static void main(String[] args){
        int [] numeros = {10,20,30,40,50};

        //Imprime vetor original
        System.out.println("Vetor original: ");
        imprimirVetor(numeros);

        //Inverte vetor
        inverterList(numeros);

        //Imprime vetor invertido
        System.out.println("Vetor invertido: ");
        imprimirVetor(numeros);
    }

    public static void inverterList(int [] numeros) {

        int inicio = 0, fim = numeros.length - 1;
        while (inicio < fim){
            int temp = numeros[inicio];
            numeros[inicio] = numeros[fim];
            numeros[fim] = temp;
            inicio ++;
            fim --;
        }
    }

    public static void imprimirVetor(int [] numeros) {
        for(int numero:numeros){
            System.out.println(numero + " ");
        }
    }
}
