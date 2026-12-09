package vezbe8;

import java.util.HashMap;
import java.util.Scanner;

public class test_videogame {
	public static void main(String[] args) {
		HashMap<String, videogame> games = new HashMap<String, videogame>();
		games.put("G001", new videogame("GTA VI", "Action", 99.99, 100));
		games.put("G002", new videogame("Baldurs Gate 3", "RPG", 69.99, 50));
		games.put("G003", new videogame("Europa Universalis IV", "Strategy", 49.99, 70));
		games.put("G004", new videogame("Elden Ring", "RPG", 59.99, 30));
		games.put("G005", new videogame("Call of Duty MW", "Action", 65.99, 50));
		
		//search(games);
		//getMostExpensive(games);
	}
	
	public static void search(HashMap<String, videogame> games) {
		Scanner sc = new Scanner(System.in);
		String userInput = sc.next();
		if(games.containsKey(userInput)) {
			videogame found = games.get(userInput);
			System.out.println(String.format("Game name: %s, game genre: %s", found.getTitle(), found.getGenre()));
			
		}else {
			System.out.println(String.format("Game with a code %s was not found", userInput));
			
		}
		sc.close();
		
	}
	
	public static void getMostExpensive(HashMap<String, videogame> games) {
		videogame mostExpensiveGame = new videogame();
		for(videogame g:games.values()) {
			if(g.getPrice() > mostExpensiveGame.getPrice())
				mostExpensiveGame = g;
			
		}
		System.out.println(String.format("The most expensive game is: %s", mostExpensiveGame.getTitle()));
		
	}
	

}
