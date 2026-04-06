package org.example.quicksortanimacao;

import java.util.Random;

public class Vetor {
    private final int TF = 100;
    private int TL = 10;
    private int[] vet = new int[TF];

    public Vetor() {
    }

    public void gerarVetor()
    {
        Random gerador = new Random();
        for(int i = 0; i < TF; i++) {
            vet[i] = gerador.nextInt(TF);
        }
    }

    private int buscaExaustiva(int num)
    {
        int i = 0;
        while (i < TL && vet[i] != num)
            i++;
        if (i < TL)
            return 1;
        return -1;
    }

    public void exibir()
    {
        for (int i = 0; i < TL; i++)
        {
            System.out.printf("%d ", vet[i]);
        }
        System.out.printf("\n");
    }


    public int getIndice(int pos){
        return vet[pos];
    }



    //gets e sets
    public int getNum (int pos)
    {
        return vet[pos];
    }
    public void setNum (int pos, int num)
    {
        vet[pos] = num;
    }

    public int getTL() {
        return TL;
    }

    public void setTL(int TL) {
        this.TL = TL;
    }
}
