package sanguine.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements the interface AIPlayer to get a new AIPlayer.
 * Called at the start of one of the controllers.
 */
public abstract class AbstractAiPlayer implements PlayerActions {
  private final ReadOnlySanguineModel model;
  private List<Card> drawnCards;

  /**
   * Initializes an instance of Player1. Reads the model given.
   *
   * @param model a ReadOnly version of the current game,
   *              so that the AI can't change anything.
   */
  public AbstractAiPlayer(ReadOnlySanguineModel model) {
    this.model = model;
    if (PlayerColor.RED.equals(model.getPlayer())) {
      drawnCards = model.getRedDrawnCards();
    } else if (PlayerColor.BLUE.equals(model.getPlayer())) {
      drawnCards = model.getBlueDrawnCards();
    }
  }

  @Override
  public Humanity getHumanity() {
    return Humanity.AI;
  }

  @Override
  public String[] strategyDecider() {
    return new String[0];
  }

  /**
   * Plays the topmost, leftmost move possible.
   *
   * @return the entire move in String format, to be split up later.
   */
  protected String strategyOne() {
    for (Card card : drawnCards) {
      for (int i = 0; i < model.getBoard().size(); i++) {
        for (int j = 0; j < model.getBoard().get(i).size(); j++) {
          if (model.isMoveLegal(card.getName(), i, j)) {
            return "place " + card.getName() + " " + i + " " + j;
          }
        }
      }
    }
    return "pass";
  }

  /**
   * Plays the first move that will add enough points to win over a row.
   *
   * @return the entire move in String format, to be split up later.
   */
  protected String strategyTwo() {
    for (Card card : drawnCards) {
      for (int i = 0; i < model.getBoard().size(); i++) {
        for (int j = 0; j < model.getBoard().get(i).size(); j++) {
          if (model.isMoveLegal(card.getName(), i, j)) {
            if (model.getPlayer().equals(PlayerColor.RED)) {
              if (model.getRedPoints().get(i) < model.getBluePoints().get(i)) {
                if (model.getRedPoints().get(i) + card.getValue() > model.getBluePoints().get(i)) {
                  System.out.println("Strategy 2");
                  return "place " + card.getName() + " " + i + " " + j;
                }
              }
            } else {
              if (model.getRedPoints().get(i) > model.getBluePoints().get(i)) {
                if (model.getBluePoints().get(i) + card.getValue() > model.getRedPoints().get(i)) {
                  System.out.println("Strategy 2");
                  return "place " + card.getName() + " " + i + " " + j;
                }
              }
            }
          }
        }
      }
    }
    System.out.println("Strategy 1");
    return strategyOne();
  }

  /**
   * Plays the move that will change the most influence in the board
   * from your opponent's color to your color.
   *
   * @return the entire move in String format, to be split up later.
   */
  protected String strategyThree() {
    int max = 0;
    String best = "";
    for (Card card : drawnCards) {
      for (int i = 0; i < model.getBoard().size(); i++) {
        for (int j = 0; j < model.getBoard().get(i).size(); j++) {
          if (model.isMoveLegal(card.getName(), i, j)) {
            card.cardPlace(i, j);
            int influence = 0;
            for (int x = 0; x < model.getBoard().size(); x++) {
              for (int y = 0; y < model.getBoard().get(x).size(); y++) {
                if (card.hasInfluence(x, y)) {
                  if (model.getBoard().get(x).get(y).getPlayerColor() != null
                          && !model.getBoard().get(x).get(y).getPlayerColor().equals(
                          model.getPlayer())) {
                    influence++;
                  }
                }
              }
            }
            if (influence > max) {
              max = influence;
              best = "place " + card.getName() + " " + i + " " + j;
            }
          }
        }
      }
    }
    if (max > 0) {
      return best;
    }
    return "pass";
  }

  /**
   * Looks through all rows to find the closest one in points that you are still winning.
   * Finds a move that will take all of your opponent's influence from that row,
   * thus stopping them from stealing the row from you.
   *
   * @return the entire move in String format, to be split up later.
   */
  protected String strategyFour() {
    int min = Integer.MAX_VALUE;
    int index = -1;
    for (int i = 0; i < model.getBoard().size(); i++) {
      if (model.getRedPoints().get(i) > model.getBluePoints().get(i)) {
        if (model.getPlayer().equals(PlayerColor.RED)) {
          for (Cell cell : model.getBoard().get(i)) {
            if (!cell.hasCard() && cell.getPlayerColor() != null
                    && cell.getPlayerColor().equals(model.getPlayer())) {
              if (model.getRedPoints().get(i) - model.getBluePoints().get(i) < min) {
                min = model.getRedPoints().get(i) - model.getBluePoints().get(i);
                index = i;
              }
            }
          }
        }
      } else {
        if (model.getPlayer().equals(PlayerColor.BLUE)) {
          for (Cell cell : model.getBoard().get(i)) {
            if (!cell.hasCard() && cell.getPlayerColor() != null
                    && cell.getPlayerColor().equals(model.getPlayer())) {
              if (model.getBluePoints().get(i) - model.getRedPoints().get(i) < min) {
                min = model.getBluePoints().get(i) - model.getRedPoints().get(i);
                index = i;
              }
            }
          }
        }
      }
    }
    if (index == -1) {
      return "pass";
    }
    List<Integer> oppo = new ArrayList<Integer>();
    int cellIndex = -1;
    for (Cell cell : model.getBoard().get(index)) {
      cellIndex++;
      if (!cell.hasCard() && cell.getPlayerColor() != null
              && !cell.getPlayerColor().equals(model.getPlayer())) {
        oppo.add(cellIndex);
      }
    }
    int influenceTracker = 0;
    for (Card card : drawnCards) {
      for (int i = 0; i < oppo.size(); i++) {
        if (card.hasInfluence(index, oppo.get(i))) {
          influenceTracker++;
        }
      }
      if (influenceTracker == oppo.size()) {
        int cellNumber = -1;
        for (Cell cell : model.getBoard().get(index)) {
          cellNumber++;
          if (model.isMoveLegal(card.getName(), index, cellNumber)) {
            return "place " + card.getName() + " " + index + " " + cellNumber;
          }
        }
      }
    }
    return "pass";
  }

  protected List<Card> getDrawnCards() {
    return drawnCards;
  }
}
