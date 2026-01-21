package sanguine.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Builds a deck out of any file with correctly formatted cards.
 * Will always read deck as red cards, to be transformed into blue later.
 */
public abstract class DeckBuilder {

  /**
   * Takes in the path to the deck file in docs and reads through it to create a deck.
   *
   * @param path String holding the path to the deck file in docs.
   * @return A deck with working cards.
   * @throws IOException If path is empty.
   */
  public static List<Card> buildDeck(String path) throws IOException {
    // Checks for invalid input.
    if (path == null) {
      throw new IllegalArgumentException("Path is empty.");
    }
    try {
      //Reads the path to create a scanner that scans each line of the file.
      File config = new File(path);
      Scanner sc = new Scanner(config);
      List<Card> cards = new ArrayList<Card>();
      while (sc.hasNextLine()) {
        //Creates a card and adds it to the deck if it isn't null.
        Card card = buildCard(sc);
        if (card != null) {
          cards.add(card);
        }
      }
      return cards;
    } catch (FileNotFoundException e) {
      throw new FileNotFoundException(e.getMessage());
    }
  }

  /**
   * Builds a card based on where the scanner is in the deck file.
   *
   * @param sc Scanner that scans through the most current card in the file.
   * @return Returns a card read from the scanner.  Will return
   *        null if any card is formatted incorrectly.
   */
  public static Card buildCard(Scanner sc) {
    if (sc.hasNextLine() == false) {
      //File incorrectly formatted.
      return null;
    }
    String[] title = sc.nextLine().split(" ");
    if (title.length != 3) {
      //Does not include name, cost, and value.
      return null;
    }
    boolean[][] influence = new boolean[5][5];
    //Scans through every line of influence grid and turns Strings into booleans.
    for (int i = 0; i < 5; i++) {
      String row = sc.nextLine();
      for (int j = 0; j < 5; j++) {
        switch (row.charAt(j)) {
          case 'X':
            influence[i][j] = false;
            break;

          case 'I':
            influence[i][j] = true;
            break;

          case 'C':
            if (j == 2 && i == 2) {
              influence[i][j] = false;
            } else {
              //Center in wrong place.
              return null;
            }
            break;

          default:
            //Wrong letter put in influence grid.
            return null;
        }
      }
    }
    if (Integer.parseInt(title[1]) > 3 || Integer.parseInt(title[1]) < 0) {
      //Cost too high or low.
      return null;
    }
    //Always starts as Red Card.
    return new BasicCard(title[0], Integer.parseInt(title[1]),
            Integer.parseInt(title[2]), influence, PlayerColor.RED);
  }
}
