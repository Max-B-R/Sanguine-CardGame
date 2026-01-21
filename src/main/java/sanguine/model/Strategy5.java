package sanguine.model;

import java.util.Arrays;

/**
 * Represents an AI that only performs strategy five.
 */
public class Strategy5 extends AbstractAiPlayer {
  private final ReadOnlySanguineModel model;

  /**
   * Initializes an instance of Strategy5. It combines all 4 of the previous strategies.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public Strategy5(ReadOnlySanguineModel model) {
    super(model);
    this.model = model;

  }

  /**
   * Combines all four strategies to decide what move to play based on the board at the time.
   *
   * @return the entire move in String[] format.
   */
  @Override
  public String[] strategyDecider() {
    //Always starts with strategy 4.
    // If opponent's influence is equal to or
    // more than half the remaining board, goes to strat 3.
    // If both strategies don't work, returns strat 2.
    // If strat 2 passes, use strat 1.

    if (!strategyFour().equals("pass")) {
      System.out.println("Strategy 4");
      System.out.println(strategyFour());
      return strategyFour().split(" ");
    }
    int oppoInfluence = 0;
    int empty = 0;
    for (int i = 0; i < model.getBoard().size(); i++) {
      for (Cell cell : model.getBoard().get(i)) {
        if (!cell.hasCard() && cell.getPlayerColor() != null) {
          empty++;
          if (!cell.getPlayerColor().equals(model.getPlayer())) {
            oppoInfluence++;
          }
        }
      }
    }
    if (oppoInfluence > empty / 2) {
      if (!strategyThree().equals("pass")) {
        System.out.println("Strategy 3");
        return strategyThree().split(" ");
      }
    }
    String[] move = strategyTwo().split(" ");
    System.out.println(Arrays.toString(move));
    return move;
  }
}
