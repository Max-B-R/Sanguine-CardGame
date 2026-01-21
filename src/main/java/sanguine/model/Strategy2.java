package sanguine.model;

/**
 * Represents an AI that only performs strategy two.
 */
public class Strategy2 extends AbstractAiPlayer {
  /**
   * Initializes an instance of Strategy 2. Decides to use Strategy 2, and if that fails,
   * Strategy 1.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public Strategy2(ReadOnlySanguineModel model) {
    super(model);
  }

  @Override
  public String[] strategyDecider() {
    return strategyTwo().split(" ");
  }
}
