package sanguine.model;

/**
 * Interface for a cell that is implemented in BasicCell.
 */
public interface Cell {

  /**
   * return whether a cell has a card placed on it or not.
   *
   * @return Boolean for if a card is on the cell.
   */
  boolean hasCard();

  /**
   * Returns card if there is one. If not, returns null.
   *
   * @return The card on the cell.
   */
  Card getCard();

  /**
   * returns number of pawns on a cell.
   *
   * @return number of pawns on cell.
   */
  int getPawns();

  /**
   * returns the color of the player who currently owns the cell.
   *
   * @return color of cell.
   */
  PlayerColor getPlayerColor();

  /**
   * Adds pawns to the cell.
   * Called every time a new card is placed.
   *
   * @param pawns amount of pawns to add to cell.
   *              (Currently, will only ever be 1,
   *              but is scalable for the future).
   */
  void addPawns(int pawns);

  /**
   * Sets the color of the cell as the given color.
   *
   * @param color The color the cell will be set as.
   */
  void setPlayerColor(PlayerColor color);

  /**
   * Places the given card on the cell.
   *
   * @param card Given card to place down.
   */
  void placeCard(Card card);

  /**
   * Turns cell into a String with a size of 1.
   *
   * @return String representation of cell.
   */
  String toString();
}
