package sanguine.model;

/**
 * Interface for a card that is implemented in BasicCard.
 */
public interface Card {

  /**
   * Returns the name of the card as a String.
   *
   * @return name of card.
   */
  String getName();

  /**
   * Returns the value of the card as an int.
   *
   * @return value of card.
   */
  int getValue();

  /**
   * Returns the cost of the card as an int.
   *
   * @return cost of card.
   */
  int getCost();

  /**
   * Returns a new influence grid translated for blue cards.
   *
   * @return A grid of booleans to represent a new influence grid.
   */
  boolean[][] toBlue();

  /**
   * Returns the color of the player that owns the card.
   *
   * @return color of card.
   */
  PlayerColor getColor();

  /**
   * Returns influence grid of card as booleans.
   *
   * @return Influence grid of card.
   */
  boolean[][] getInfluence();

  /**
   * Checks if card has influence at given place in board.
   *
   * @param row The row of the cell you want to find influence at.
   * @param col The column of the cell you want to find influence at.
   * @return a boolean if the card has influence or not.
   */
  boolean hasInfluence(int row, int col);

  /**
   * When a card is placed, this method stores the coordinates of the card's cell on the board.
   *
   * @param row The row of the cell on the board. Stored as cellRow.
   * @param col The column of the cell on the board. Stored as cellCol.
   */
  void cardPlace(int row, int col);

  /**
   * Turns entire card into a String representation.
   * Starts with one line holding name, value, and cost.
   * Then has 5 lines storing the entire influence grid as collection of letters,
   * rather than booleans.
   *
   * @return Card a 6-line long String.
   */
  String toString();

  /**
   * Turns card into just a name and a value to be displayed on the board when placed.
   *
   * @return A string containing the name and value.
   */
  String toBoardString();
}
