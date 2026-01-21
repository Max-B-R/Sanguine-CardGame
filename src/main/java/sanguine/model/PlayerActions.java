package sanguine.model;

/**
 * Interface for an AI PlayerColor that is implemented in Player1.
 */
public interface PlayerActions {

  /**
   * Returns the move for an AI player based on the strategy given.
   *
   * @return A move as a String list.
   */
  String[] strategyDecider();

  /**
   * Returns if player is human or not.
   *
   * @return if player is human or not.
   */
  Humanity getHumanity();

}
