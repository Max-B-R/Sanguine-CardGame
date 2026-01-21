package sanguine.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.JOptionPane;
import sanguine.model.Card;
import sanguine.model.HumanPlayer;
import sanguine.model.Humanity;
import sanguine.model.PlayerActions;
import sanguine.model.PlayerColor;
import sanguine.model.SanguineModel;
import sanguine.model.Strategy1;
import sanguine.model.Strategy2;
import sanguine.model.Strategy3;
import sanguine.model.Strategy4;
import sanguine.model.Strategy5;
import sanguine.view.ClickHandler;
import sanguine.view.GuiView;
import sanguine.view.SanguineFrame;

/**
 * A controller that only controls a certain player. Two are created each game.
 */
public class SanguinePlayerController implements SanguineController, ClickHandler {
  private final PlayerColor playerColor;
  private PlayerActions player;
  private SanguineModel model;
  private GuiView view;
  private int playTimes;


  /**
   * Constructs an instance of SanguinePlayerController.
   *
   * @param descrip     The description of the player. Either "human" or one of the 5 strategies.
   * @param playerColor The color of the player being controlled.
   * @param model       The model of the game being played.
   * @throws IOException If one is thrown throughout the turn being controlled.
   */
  public SanguinePlayerController(String descrip, PlayerColor playerColor, SanguineModel model)
          throws IOException {
    this.playerColor = playerColor;
    this.model = model;
    readPlayer(descrip);
    createViews();
    playTimes = 0;
  }


  /**
   * Reads the arguments passed into main to make the player either a human or an AI.
   *
   * @param descrip the argument passed into main describing the player.
   */
  private void readPlayer(String descrip) {
    switch (descrip) {
      case "human" -> player = new HumanPlayer();
      case "strategy1" -> player = new Strategy1(model);
      case "strategy2" -> player = new Strategy2(model);
      case "strategy3" -> player = new Strategy3(model);
      case "strategy4" -> player = new Strategy4(model);
      case "strategy5" -> player = new Strategy5(model);
      default -> throw new IllegalStateException("Invalid red player description.");
    }
  }

  /**
   * Creates a view of the game for this specific player.
   */
  private void createViews() {
    view = new SanguineFrame(model, playerColor);
    view.makeVisible();
    view.refresh();
    view.addClickListener(this);
    view.addKeyListener(this);
  }


  @Override
  public void playGame() throws IllegalArgumentException, IOException {
    view.refresh();
    playTimes++;
    if (model.isGameOver()) {
      String winnerMessage = getWinner(model);
      view.showMessageDialog(winnerMessage, "Game Over", JOptionPane.INFORMATION_MESSAGE);
      view.refresh();
    } else {
      //Continues until game ends.
      if (player.getHumanity().equals(Humanity.AI)) {
        String[] input = player.strategyDecider();
        System.out.println(Arrays.toString(input));
        move(input);
        view.refresh();
        playTimes = 0;
      } else {
        if (playTimes == 1 && model.getPlayer().equals(playerColor)) {
          view.showMessageDialog("It is your turn.",
                  "Turn Change",
                  JOptionPane.INFORMATION_MESSAGE);
          view.refresh();
        }
      }
      //Renders what the current board looks like.
      view.refresh();
    }
  }

  @Override
  public void handleCardClick(int cardIndex) {
    if (model.getPlayer().equals(playerColor)) {
      if (cardIndex == -1) {
        System.out.println("Select a card first!");
      } else {
        System.out.println("Card clicked: " + cardIndex + " from " + " hand ");
      }
      view.refresh();
    }
  }

  @Override
  public void handleCellClick(int row, int col) {
    if (model.getPlayer().equals(playerColor)) {
      if (row == -1 || col == -1) {
        System.out.println("Select a cell to play in!");
      } else {
        System.out.println("Cell clicked: " + row + ", " + col + " ");
      }
      view.refresh();
    }
  }

  @Override
  public void handlePass() {
    if (model.getPlayer().equals(playerColor)) {
      System.out.println("PlayerColor pressed pass");


      model.pass();

      PlayerColor nextPlayer = model.getPlayer();
      view.showMessageDialog("It is now " + nextPlayer + "'s turn.",
              "Turn Change",
              JOptionPane.INFORMATION_MESSAGE);
      view.refresh();
      playTimes = 0;
    }
  }

  @Override
  public void handleConfirm(int cardIndex, int cellRow, int cellCol) {
    if (!model.getPlayer().equals(playerColor)) {
      return;
    }
    System.out.println("PlayerColor pressed confirm");
    if (cardIndex == -1 && (cellRow == -1 || cellCol == -1)) {
      view.showMessageDialog("Please select both a card and a cell before confirming.",
              "Invalid Selection",
              JOptionPane.ERROR_MESSAGE);
      return;
    }

    if (cardIndex == -1) {
      view.showMessageDialog("Please select a card from your hand.",
              "No Card Selected",
              JOptionPane.ERROR_MESSAGE);
      return;
    }

    if (cellRow == -1 || cellCol == -1) {
      view.showMessageDialog("Please select a cell on the board.",
              "No Cell Selected",
              JOptionPane.WARNING_MESSAGE);
      return;
    }
    List<Card> drawnCards = new ArrayList<>();
    if (model.getPlayer().equals(PlayerColor.RED)) {
      drawnCards = model.getRedDrawnCards();
    } else {
      drawnCards = model.getBlueDrawnCards();
    }
    if (!model.isMoveLegal(drawnCards.get(cardIndex).getName(), cellRow, cellCol)) {
      view.showMessageDialog("Your move was invalid. Please try again.",
              "Invalid Move",
              JOptionPane.WARNING_MESSAGE);
      return;
    }
    try {

      model.placeCard(drawnCards.get(cardIndex).getName(), cellRow, cellCol);
      view.refresh();

      if (model.isGameOver()) {
        String winnerMessage = getWinner(model);
        view.showMessageDialog(winnerMessage, "Game Over", JOptionPane.INFORMATION_MESSAGE);
      }

    } catch (IllegalArgumentException e) {
      view.showMessageDialog("Invalid move: " + e.getMessage(),
              "Error Message",
              JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
      view.showMessageDialog("An error occurred: " + e.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE);
    }
    playTimes = 0;
  }

  /**
   * Reads a move from the console and performs it in the model.
   *
   * @param input The input passed in by the player with the move and move parameters.
   * @throws IOException if the model is null.
   */
  public void move(String[] input) throws IOException {
    switch (input[0].toLowerCase()) {
      //Places a card with a name, row, and column.
      case "place":
        if (input.length != 4) {
          break;
        }
        String name = input[1].toLowerCase();
        int row = Integer.parseInt(input[2]);
        int col = Integer.parseInt(input[3]);
        if (!model.placeCard(name, row, col)) {
          break;
        }
        break;

      //Passes a turn.
      case "pass":
        model.pass();
        break;

      //If neither option is played, asks to try again.
      default:
    }
  }


  /**
   * Determines the winner of the game at the end.
   *
   * @param model Model of the game being played.
   * @return A String describing the winner and how much they won by.
   * @throws IllegalArgumentException If the model is null.
   */
  public String getWinner(SanguineModel model) throws IllegalArgumentException {
    if (model == null) {
      throw new IllegalArgumentException("No model provided");
    }
    int red = model.currentPoints().get(0);
    int blue = model.currentPoints().get(1);
    if (red > blue) {
      return "Red: " + red + " points\nBlue: " + blue + " points\n\nRED WINS THE GAME!!!";
    } else if (blue > red) {
      return "Red: " + red + " points\nBlue: " + blue + " points\n\nBLUE WINS THE GAME!!!";
    } else {
      return "Red and blue both got " + blue + " points. THE GAME IS TIED.";
    }

  }
}
