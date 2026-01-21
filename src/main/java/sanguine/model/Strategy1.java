package sanguine.model;

/**
 * Represents an AI that only performs strategy one.
 */
public class Strategy1 extends AbstractAiPlayer {

  /**
   * Initializes an instance of Strategy1. Decides to use strategy 1.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public Strategy1(ReadOnlySanguineModel model) {
    super(model);
  }

  @Override
  public String[] strategyDecider() {
    return strategyOne().split(" ");
  }

}
