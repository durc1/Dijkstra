package com.mycompany.dijkstra;

import javax.swing.*;

public class Dijkstra {
    public static void main(String args[]) {

        // Matriz de distâncias fixa
        int [][]D = { 
            { 0, 100, 15, 0, 0, 0}, 
            {100, 0, 40, 180, 200, 0}, 
            { 15, 40, 0, 45, 90, 0}, 
            { 0, 180, 45, 0, 0, 101},
            { 0, 200, 90, 0, 0, 120},
            { 0, 0, 0, 101, 120, 0}
        };

        int N = 6; // número de cidades
        int Origem = 0; // cidade de origem

        int[] DA = new int[N];       // Distância acumulada
        int[] Ant = new int[N];      // Antecessores
        boolean[] ExpA = new boolean[N]; // Já processados

        // Inicializar vetores
        for(int i = 0; i < N; i++) {
            DA[i] = Integer.MAX_VALUE;
            Ant[i] = -1;
            ExpA[i] = false;
        }
        DA[Origem] = 0;

        // Algoritmo de Dijkstra
        for(int count = 0; count < N; count++) {
            int Min = Integer.MAX_VALUE;
            int C = -1;

            // Escolher cidade não processada com menor DA
            for(int i = 0; i < N; i++) {
                if(!ExpA[i] && DA[i] < Min) {
                    Min = DA[i];
                    C = i;
                }
            }

            if(C == -1) break; // nenhuma cidade restante
            ExpA[C] = true;

            // Atualizar distâncias dos vizinhos
            for(int i = 0; i < N; i++) {
                if(D[C][i] != 0 && !ExpA[i]) {
                    int NovaDA = DA[C] + D[C][i];
                    if(NovaDA < DA[i]) {
                        DA[i] = NovaDA;
                        Ant[i] = C;
                    }
                }
            }
        }

        // Mostrar resultados
        String resultado = "Cidade\tDistância\tCaminho\n";
        for(int i = 0; i < N; i++) {
            resultado += i + "\t" + DA[i] + "\t\t";

            // Reconstruir caminho
            int j = i;
            String caminho = i + "";
            while(Ant[j] != -1) {
                caminho = Ant[j] + " -> " + caminho;
                j = Ant[j];
            }
            resultado += caminho + "\n";
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}