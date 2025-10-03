package linuxtips.demo.day10;

import java.util.ArrayList;

public class ArrayListCollections {
    /**
     * Comportamento de arrays list:
     * 
     * -fornece array dinamico em java
     * -pode ser mais lento que o array padrao
     * -aumenta 50% quanto estiver cheio
     * -quando aumento o tamanho faz copia do array atual para um novo array com mesmo tamanho
     */
    
    public static void main(String[] args)
    {
        ArrayList<Integer> meuArrayList = new ArrayList<>();
        for(int i = 1; i <= 10; i++){
            meuArrayList.add(i);
            System.out.println(meuArrayList);
        }
        //para remover um index:
        meuArrayList.remove(1);
        System.out.println(meuArrayList);

        //para pegar(get) um item especifico do array: 
        int numeroEspecificoDoMeuArray = meuArrayList.get(3);
        System.out.println(numeroEspecificoDoMeuArray);

        //para verificar se o array esta vazio: 
        boolean meuArrayEstaVazio = meuArrayList.isEmpty();
        System.out.println(meuArrayEstaVazio);

        //procurar por um conteudo especifico:

        boolean possuoNumeroTalNoMeuArray = meuArrayList.contains(10);
        System.out.println(possuoNumeroTalNoMeuArray);
        
        //para clonar um array: 
        //Lembrando que o clone/copia retorna um Object (tipo void*), sendo assim, diferente dos outros exemplos, 
        //irei utilizar um construtor de copia, similar ao cpp
        //ou seja, criacao de um novo objeto com mesmo conteudo mas independente 

        ArrayList<Integer> arrayListClonado = new ArrayList<>(meuArrayList);
        System.out.println(arrayListClonado);

        //para retornar o index da primeira ocorrencia de um char ou String: 

        int primeiraOcorrenciaDeQualquerCoisa = meuArrayList.indexOf(9);
        System.out.println(primeiraOcorrenciaDeQualquerCoisa);
        
        //caso retorne -1 é pq não encontrou
        int semPrimeiraOcorrenciaDeQualquerCoisa = meuArrayList.indexOf(100);
        System.out.println(semPrimeiraOcorrenciaDeQualquerCoisa);
    }


}
