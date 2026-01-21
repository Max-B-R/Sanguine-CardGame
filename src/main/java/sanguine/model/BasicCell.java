package sanguine.model;

/**
 * Initializes a cell using the Cell interface.
 * Holds the amount of pawns on the cell, a card that's been placed on the cell if there is one,
 * and the color of the player that owns the cell if there is one.
 */
public class BasicCell implements Cell {

  private int pawns;
  private PlayerColor playerColor;
  private Card placedCard;

  /**
   * Public Constructor for a cell. Cells are created
   * in createBoard() method in BasicSanguine class.
   * Sets all values to null or 0 at the start.
   */
  public BasicCell() {
    playerColor = null;
    placedCard = null;
    pawns = 0;
  }

  @Override
  public boolean hasCard() {
    return placedCard != null;
  }

  @Override
  public Card getCard() {
    return placedCard;
  }

  @Override
  public int getPawns() {
    return pawns;
  }

  @Override
  public PlayerColor getPlayerColor() {
    return playerColor;
  }

  @Override
  public void addPawns(int pawns) {
    //Checks for invalid inputs.
    if (pawns < 0) {
      throw new IllegalArgumentException("Cannot have negative pawns.");
    }
    //Can only hold up to 3 pawns.
    if (this.pawns + pawns > 3) {
      this.pawns = 3;
    } else {
      this.pawns += pawns;
    }
    if (placedCard != null) {
      this.pawns = 0;
    }
  }

  @Override
  public void setPlayerColor(PlayerColor color) {
    if (placedCard == null) {
      this.playerColor = color;
    }
  }

  @Override
  public void placeCard(Card card) {
    //Checks for invalid inputs.
    if (card == null) {
      throw new IllegalArgumentException("Invalid card.");
    }
    if (placedCard != null) {
      throw new IllegalStateException("Already a card placed.");
    }
    if (card.getColor() == playerColor) {
      placedCard = card;
    }
    pawns = 0;
  }

  @Override
  public String toString() {
    if (hasCard()) {
      //If card is placed, returns first letter of the color of the card.
      if (playerColor == PlayerColor.RED) {
        return "R";
      } else {
        return "B";
      }
    } else {
      //If no cards in cell, returns amount of pawns or "_" with no pawns.
      if (pawns != 0) {
        return Integer.toString(pawns);
      } else {
        return "_";
      }
    }
  }
}
