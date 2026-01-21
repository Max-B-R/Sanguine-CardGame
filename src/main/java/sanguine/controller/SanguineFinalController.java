package sanguine.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import sanguine.model.BasicCard;
import sanguine.model.BasicSanguine;
import sanguine.model.Card;
import sanguine.model.DeckBuilder;
import sanguine.model.PlayerColor;
import sanguine.model.SanguineModel;

/**
 * Implements a Sanguine controller to create a basic overarching controller that creates
 * two smaller controllers, one for each player.
 */
public class SanguineFinalController implements SanguineController {
  private final String[] args;

  /**
   * Constructs an instance of a SanguineFinalController.
   *
   * @param args the arguments passed into main that are used to start a game.
   */
  public SanguineFinalController(String[] args) {
    this.args = args;
  }

  @Override
  public void playGame() throws IllegalArgumentException, IOException {
    SanguineModel model = readModel(args);
    SanguineController redController = new SanguinePlayerController(
            args[4], PlayerColor.RED, model);
    SanguineController blueController = new SanguinePlayerController(
            args[5], PlayerColor.BLUE, model);
    while (!model.isGameOver()) {
      System.out.println("Red Turn");
      while (model.getPlayer().equals(PlayerColor.RED)) {
        redController.playGame();
      }
      System.out.println("Blue Turn");
      while (model.getPlayer().equals(PlayerColor.BLUE)) {
        blueController.playGame();
      }
    }
  }

  /**
   * Reads the parameters passed into the main class to create a model of the game.
   *
   * @param args arguments passed into main class.
   * @return a Model for the game.
   * @throws IOException if any of the parameters are invalid.
   */
  public SanguineModel readModel(String[] args) throws IOException {
    int gameRows = Integer.parseInt(args[0]);
    int gameCols = Integer.parseInt(args[1]);
    //reads deck name
    String redDeckName = args[2];
    String blueDeckName = args[3];
    List<Card> redDeck = new ArrayList<>();
    List<Card> blueDeck = new ArrayList<>();
    List<Card> tempDeck = new ArrayList<>();
    String path = "docs" + File.separator + redDeckName;
    try {
      //Uses deck builder to build the red deck.
      redDeck = DeckBuilder.buildDeck(path);
      if (redDeck.isEmpty()) {
        throw new IllegalStateException("red Deck invalid.");
      }
      if (redDeck.size() != gameRows * gameCols) {
        throw new IllegalStateException("Red deck too small or big");
      }
      for (Card card : redDeck) {
        if (card == null) {
          throw new IllegalStateException("Card invalid.");
        }
      }
    } catch (IOException e) {
      throw new IOException(e);
    }
    path = "docs" + File.separator + blueDeckName;
    try {
      //Uses deck builder to build the blue deck.
      tempDeck = DeckBuilder.buildDeck(path);
      if (tempDeck.isEmpty()) {
        throw new IllegalStateException("Blue deck invalid.");
      }
      if (tempDeck.size() != gameRows * gameCols) {
        throw new IllegalStateException("Blue deck too small or big");
      }
      for (Card card : tempDeck) {
        if (card == null) {
          throw new IllegalStateException("Card invalid.");
        }
        //Builds a blue deck based on the redDeck.
        blueDeck.add(new BasicCard(card.getName(),
                card.getCost(), card.getValue(), card.toBlue(), PlayerColor.BLUE));
      }
    } catch (IOException e) {
      throw new IOException(e);
    }
    //Initializes model and a controller to play the game.
    return new BasicSanguine(redDeck, blueDeck,
            gameRows, gameCols, 5, false);
  }
}
