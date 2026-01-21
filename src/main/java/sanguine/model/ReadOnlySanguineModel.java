package sanguine.model;

import java.util.List;

/**
 * Interface for a SanguineModel that is implemented in BasicSanguine.
 * Only holds methods that read the model, not the ones to edit it.
 */
public interface ReadOnlySanguineModel {

  /**
   * returns the current player's color.
   *
   * @return the current player's color.
   */
  PlayerColor getPlayer();

  /**
   * Returns the entire board in play.
   *
   * @return a board as a grid made up of Cells.
   */
  List<List<Cell>> getBoard();

  /**
   * returns the hand of blue player.
   *
   * @return a hand of cards for blue player.
   */
  List<Card> getBlueDrawnCards();

  /**
   * returns the hand of red player.
   *
   * @return a hand of cards for red player.
   */
  List<Card> getRedDrawnCards();

  /**
   * Checks whether the game has ended or not.
   *
   * @return a boolean if the game is over or not.
   */
  boolean isGameOver();

  /**
   * Returns the points of red in each row of the board as a list of integers.
   *
   * @return A list of the points of red in each row.
   */
  List<Integer> getRedPoints();

  /**
   * Returns the points of blue in each row of the board as a list of integers.
   *
   * @return A list of the points of blue in each row.
   */
  List<Integer> getBluePoints();

  /**
   * Calculates the points of each player and returns them.
   *
   * @return a List containing the total points of each player.
   */
  List<Integer> currentPoints();

  /**
   * Makes sure a move can be made.
   *
   * @return whether a move is legal.
   */
  boolean isMoveLegal(String name, int row, int col);

}
