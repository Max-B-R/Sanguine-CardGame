package sanguine.model;

import java.util.List;

/**
 * Interface for a SanguineModel that is implemented in BasicSanguine.
 */
public interface SanguineModel extends ReadOnlySanguineModel {

  /**
   * Switches to the opposite color player after a turn is done.
   */
  void switchPlayer();

  /**
   * Passes turn to next player.
   */
  void pass();

  /**
   * Creates a board to be used for play.
   *
   * @param l Desired length of the board.
   * @param h Desired height of the board.
   * @return a board in the form of a grid of Cells.
   */
  List<List<Cell>> createBoard(int l, int h);

  /**
   * Places a card in the desired place if
   * possible and returns whether the card was placed or not.
   *
   * @param name name of the card to be placed.
   * @param row  Row of the board card should be placed in.
   * @param col  Column of the board card should be placed in.
   * @return whether the card was placed or not.
   */
  boolean placeCard(String name, int row, int col);

  /**
   * Sets the influence around a newly placed card based on said card's influence grid.
   * Either adds a pawn or changes the color of a cell.
   *
   * @param row  Row of the card's cell on the board.
   * @param col  Column of the card's cell on the board.
   * @param card Card that was placed.
   */
  void setInfluence(int row, int col, Card card);
}
