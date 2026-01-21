package sanguine.model;

/**
 * Represents an AI that only performs strategy three.
 */
public class Strategy3 extends AbstractAiPlayer {
  /**
   * Initializes an instance of Strategy3. It uses strategy 3 and, if that fails, strategy 1.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public Strategy3(ReadOnlySanguineModel model) {
    super(model);
  }

  @Override
  public String[] strategyDecider() {
    if (strategyThree().equals("pass")) {
      return strategyOne().split(" ");
    } else {
      return strategyThree().split(" ");
    }
  }
}
