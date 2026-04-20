
public class game {
	import java.util.Random;
	    public static void main(String[] args) {

	        // Players
	        String player1 = "Player 1";
	        String player2 = "Player 2";

	        // Game state variables
	        char player1Symbol;
	        char player2Symbol;
	        String currentPlayer;
	        char currentSymbol;

	        // Random toss (0 or 1)
	        Random rand = new Random();
	        int toss = rand.nextInt(2);

	        // Conditional logic for assignment
	        if (toss == 0) {
	            currentPlayer = player1;
	            player1Symbol = 'X';
	            player2Symbol = 'O';
	        } else {
	            currentPlayer = player2;
	            player2Symbol = 'X';
	            player1Symbol = 'O';
	        }

	        // Set current symbol
	        currentSymbol = 'X';

	        // Output results
	        System.out.println("=== Game Start ===");
	        System.out.println("Toss Result: " + (toss == 0 ? player1 + " starts" : player2 + " starts"));
	        System.out.println(player1 + " Symbol: " + player1Symbol);
	        System.out.println(player2 + " Symbol: " + player2Symbol);
	        System.out.println("Current Player: " + currentPlayer + " (" + currentSymbol + ")");
	    }
	}

}
