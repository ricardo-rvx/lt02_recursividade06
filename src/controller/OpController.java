package controller;

public class OpController {
	public OpController() {
		super();
	}
	public int[] invVetor(int[]vetor, int tamanho, int i) {
		if(i == (tamanho/2)+1) {
			return vetor;
		}else {
			int aux=vetor[i];
			vetor[i] = vetor[tamanho-i];
			vetor[tamanho-i] = aux;
			return invVetor(vetor, tamanho, i+1);
		}
	}
}
