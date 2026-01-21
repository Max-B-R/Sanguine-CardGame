package sanguine.model;

/**
 * Represents an AI that only performs strategy four.
 */
public class Strategy4 extends AbstractAiPlayer {
  /**
   * Initializes an instance of Strategy4. It uses strategy 4 and, if that fails, strategy 1.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public Strategy4(ReadOnlySanguineModel model) {
    super(model);
  }

  @Override
  public String[] strategyDecider() {
    if (strategyFour().equals("pass")) {
      return strategyOne().split(" ");
    } else {
      return strategyFour().split(" ");
    }
  }
}
