package sanguine.model;

/**
 * Initializes a card using the Card interface.
 * Holds the name, value, cost, influence grid (using true for a square of influence
 * and false for squares where the card does not have influence),
 * and the color of the player that owns it.
 * It also holds the row and column of the board that the card has been placed in,
 * in order to calculate influence later on.
 */
public class BasicCard implements Card {
  private final String name;
  private final int value;
  private final int cost;
  private final boolean[][] influence;
  private final PlayerColor playerColor;

  private int cellRow;
  private int cellCol;

  /**
   * Public constructor for a card. Constructed in the DeckBuilder class.
   *
   * @param name        holds the name of a card.
   * @param cost        holds the cost of a card (how many pawns it needs to be placed).
   * @param value       holds the value of a card (how many points it gives).
   * @param influence   holds the influence grid as booleans as described above.
   * @param playerColor holds the color of the player who owns the card.
   */
  public BasicCard(String name, int cost, int value, boolean[][] influence,
                   PlayerColor playerColor) {
    // Makes sure inputs are all valid and usable.
    if (cost < 0 || value < 0 || name == null) {
      throw new IllegalArgumentException("Invalid arguments for card creation.");
    }
    if (influence == null || influence.length != 5 || influence[0].length != 5) {
      throw new IllegalArgumentException("Invalid influence grid given.");
    }

    //Passes in inputs into the attributes of the class.
    this.name = name;
    this.value = value;
    this.cost = cost;
    this.playerColor = playerColor;
    this.influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        this.influence[i][j] = influence[i][j];
      }
    }

  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public int getValue() {
    return value;
  }

  @Override
  public int getCost() {
    return cost;
  }

  @Override
  public boolean[][] getInfluence() {
    return influence;
  }

  @Override
  public PlayerColor getColor() {
    return playerColor;
  }

  @Override
  public boolean hasInfluence(int row, int col) {
    //The middle of the influence grid will always be (2, 2).
    //CellRow and cellCol hold the current location of the card on the larger board.
    //In subtracting 2 from the cell values, we get an int that will bring the given row
    // and col to its equivalent on the influence grid in relation to the card.
    //EX: if we need to find if the card has influence on (3,1) and the cell value is (3,2),
    // r and c will equal -1 and 0.
    // Adding those to row and col will get you (2,1), which is directly above (2,2)
    // on the influence grid, giving the correct relational value.
    int r = 2 - cellRow;
    int c = 2 - cellCol;
    if (row + r < 0 || col + c < 0 || row + r > 4 || col + c > 4) {
      return false;
    }
    return influence[row + r][col + c];
  }

  @Override
  public void cardPlace(int row, int col) {
    cellRow = row;
    cellCol = col;
  }

  @Override
  public String toString() {
    StringBuilder cardState = new StringBuilder();
    // First line is always the name, cost, and value.
    cardState.append(name + " " + cost + " " + value + "\n");
    // Turns boolean influence grid back into String grid.
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        if (i == 2 && j == 2) {
          cardState.append("C");
        } else {
          if (influence[i][j]) {
            cardState.append("I");
          } else {
            cardState.append("X");
          }
        }
      }
      if (i < 4) {
        cardState.append("\n");
      }
    }
    return cardState.toString();
  }

  @Override
  public String toBoardString() {
    return name + " " + value;
  }

  @Override
  public boolean[][] toBlue() {
    // Cleverly titled inbluence grid holds the influence of the blue version of the card.
    boolean[][] inbluence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        inbluence[i][j] = false;
      }
    }
    // Translates influence grid across the y-axis to make the "inbluence" grid
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        if (influence[i][j]) {
          inbluence[i][(j - 4) * (-1)] = true;
        }
      }
    }
    return inbluence;
  }

}
