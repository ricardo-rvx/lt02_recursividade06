package view;

import java.util.Arrays;
import java.util.Scanner;

import controller.OpController;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OpController op = new OpController();
		int [] vetor1 = {1,2,3,4,5,6,7,8,9,10};
		int [] vetor2 = {0,1,2,3,4,5,6,7,8,9,10};
		int i=0;
		System.out.println(Arrays.toString(op.invVetor(vetor1, 9, i)));
		System.out.println(Arrays.toString(op.invVetor(vetor2, 10, i)));
		
	}
}
