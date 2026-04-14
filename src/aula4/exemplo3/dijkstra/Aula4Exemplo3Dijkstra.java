/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula4.exemplo3.dijkstra;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula4Exemplo3Dijkstra {

    public static void main(String[] args) {

        int[][] D = {
          //   0    1    2    3    4    5
            {  0, 100,  15,   0,   0,   0},//0
            {100,   0,  40, 180, 200,   0},//1
            { 15,  40,   0,  45,  90,   0},//2
            {  0, 180,  45,   0,   0, 101},//3
            {  0, 200,  90,   0,   0, 120},//4
            {  0,   0,   0, 101, 120,   0} //5
        };

        int[] DA = new int[100];
        int[] Ant = new int[100];
        boolean[] ExpA = new boolean[100];

        int N, Origem, Destino, i, C, NovaDA, Min;
        N = 6;

        Origem = Integer.parseInt(JOptionPane.showInputDialog("Digite a cidade de origem"));
        Destino = Integer.parseInt(JOptionPane.showInputDialog("Digite a cidade de destino"));

        for (i = 0; i < N; i++) {
            ExpA[i] = false;
            DA[i] = 10000;
        }

        C = Origem;
        DA[C] = 0;

        while ((C != Destino) && (C != -1)) {

            for (i = 0; i < N; i++) {
                if ((D[C][i] != 0) && (!ExpA[i])) {
                    NovaDA = DA[C] + D[C][i];
                    if (NovaDA < DA[i]) {
                        DA[i] = NovaDA;
                        Ant[i] = C;
                    }
                }
            }

            ExpA[C] = true;

            Min = 10000;
            C = -1;

            for (i = 0; i < N; i++) {
                if ((!ExpA[i]) && (DA[i] < Min)) {
                    Min = DA[i];
                    C = i;
                }
            }
        }

        if (C == Destino) {
            String saida = "Caminho mais curto de " + Origem + " ate o destino " + Destino + "\n";
            saida = saida + Destino + "\n";

            while (C != Origem) {
                C = Ant[C];
                saida = saida + C + "\n";
            }

            JOptionPane.showMessageDialog(null, saida);
        } else {
            JOptionPane.showMessageDialog(null, "Nao existe caminho entre as cidades");
        }
    }
}