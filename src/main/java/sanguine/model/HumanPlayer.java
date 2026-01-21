package sanguine.model;

/**
 * Implements the playerActions interface to create a human player.
 */
public class HumanPlayer implements PlayerActions {
  Humanity humanity;

  /**
   * Constructs a human player. The only real use is to tell the model the player is human through
   * getHumanity(). The clickHandler PlayerController does the rest.
   */
  public HumanPlayer() {
    humanity = Humanity.HUMAN;
  }

  @Override
  public String[] strategyDecider() {
    return new String[0];
  }

  @Override
  public Humanity getHumanity() {
    return humanity;
  }
}
