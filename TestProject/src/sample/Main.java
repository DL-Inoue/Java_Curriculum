package sample;

import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

//		入力例："パソコン、冷蔵庫、扇風機、洗濯機、加湿器、テレビ、ディスプレイ、その他";
		
		Scanner scn = new Scanner(System.in);
		
		String userInput = scn.nextLine();

		String[] shoplist = userInput.split("、");
		int tvstock = -1;
		
		for (String value : shoplist) {
			
			Random rnd = new Random();
			int stock = rnd.nextInt(12);
			
			
			switch (value) {

			case "パソコン":
			case "冷蔵庫":
			case "扇風機":
			case "洗濯機":
			case "加湿器":
				
				System.out.println( value 
						+ "の残り台数は"
						+ stock
						+ "台です。" );	
				
				break;
				
			case "テレビ":
			case "ディスプレイ":
				
				int output = ( tvstock == -1 ?
						11 - stock :
						tvstock );
				
				System.out.println( value 
						+ "の残り台数は" 
						+ output 
						+ "台です。");
				
				tvstock = stock;
				
				break;
								
			default:
				
				System.out.println("該当なし");
			}

		}
	}

}
