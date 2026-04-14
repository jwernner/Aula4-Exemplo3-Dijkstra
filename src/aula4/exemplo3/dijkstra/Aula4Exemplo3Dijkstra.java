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

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
		//int D[][] = new int[100][100];
		int [][]D = { 
		              {  0, 100,  15,   0,   0,   0}, 
		              {100,   0,  40, 180, 200,   0}, 
		  	    { 15,  40,   0,  45,  90,   0}, 
			    {  0, 180,  45,   0,   0, 101},
			    {  0, 200,  90,   0,   0, 120},
			    {  0,   0,   0, 101, 120,   0}
			   };
		int DA[] = new int[100];
		int Ant[] = new int[100];
		boolean ExpA[] = new boolean[100];
		int N, Origem, Destino, i, j, C, NovaDA, Min;
		N = 6; 
		/* N = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de cidades"));
		for(i=0;i<N;i++) {
		   for(j=0;j<N;j++) {
		      D[i][j] = Integer.parseInt(JOptionPane.showInputDialog(
                  "Digite a distancia da cidade "+i+" até "+j+":"));
		   }
		} */
                		Origem = Integer.parseInt(JOptionPane.showInputDialog("Digite a cidade de origem"));
		Destino = Integer.parseInt(JOptionPane.showInputDialog("Digite a cidade de destino"));
		for(i=0; i<N; i++) {
		ExpA[i] = false;
		DA[i] = 10000;
		}
		C = Origem;
		DA[C] = 0;
		while((C != Destino) && (C!=-1)) {
		for(i=0;i<N;i++) { //Expansao de C	
			if ((D[C][i] != 0)&&(!ExpA[i])){
		NovaDA = DA[C] + D[C][i];
		if (NovaDA < DA[i]){
				DA[i] = NovaDA;
				Ant[i] = C;
			}
			}
		}
		ExpA[C] = true;
		//Determinacao do Proximo C
		Min = 10000;
		C = -1;
		for(i=0;i<N;i++) {
			if( (!ExpA[i]) && (DA[i] < Min)) {
			 Min = DA[i];
			 C = i;
			}			
		 }
		}
		if (C == Destino) {
		     String saida = "Caminho mais curto de " + Origem 
                        + " ate o destino " + Destino + "\n";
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

