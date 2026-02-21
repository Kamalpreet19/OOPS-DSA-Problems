import java.util.Random;
public class DeckOfCards {
        public static void main(String[] args) {

            String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
            String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                    "Jack", "Queen", "King", "Ace"};

            String[] deck = new String[52];
            int index = 0;

            for (int i = 0; i < suits.length; i++) {
                for (int j = 0; j < ranks.length; j++) {
                    deck[index] = ranks[j] + " of " + suits[i];
                    index++;
                }
            }

            shuffleDeck(deck);

            String[][] players = new String[4][9];

            int cardIndex = 0;

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 9; j++) {
                    players[i][j] = deck[cardIndex];
                    cardIndex++;
                }
            }

            for (int i = 0; i < 4; i++) {
                System.out.println("Player " + (i + 1) + " Cards:");
                for (int j = 0; j < 9; j++) {
                    System.out.println(players[i][j]);
                }
                System.out.println();
            }
        }

        public static void shuffleDeck(String[] deck) {
            Random random = new Random();

            for (int i = 0; i < deck.length; i++) {
                int randomIndex = random.nextInt(deck.length);

                String temp = deck[i];
                deck[i] = deck[randomIndex];
                deck[randomIndex] = temp;
            }
        }
    }

