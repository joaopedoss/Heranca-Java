package main;

import model.RelogioAmericano;
import model.RelogioBrasileiro;

public class Program {

	public static void main(String[] args) {
		 RelogioBrasileiro br = new RelogioBrasileiro();
	        br.setHora(18);
	        br.setMinuto(45);
	        br.setSegundo(12);

	        System.out.println("Brasileiro: " + br.getHorario());

	        RelogioAmericano us = new RelogioAmericano();
	        us.atualizarHorario(br); 

	        System.out.println("Americano: " + us.getHorario());
	}

}
