package sanguine;

import java.io.IOException;
import sanguine.controller.SanguineController;
import sanguine.controller.SanguineFinalController;

/**
 * The main class of Sanguine that starts the entire game and initializes everything else.
 */
public final class Sanguine {
  /**
   * Main method of Sanguine which starts a game of Sanguine based on the arguments passed in.
   *
   * @param args A String of arguments which should be in the following format: the number of board
   *             rows, the number of board columns, red deck name, blue deck name, red deck
   *             description, and the blue deck description.
   * @throws IOException If one is caught when the game is played in SanguineTextualController.
   */

  public static void main(String[] args) throws IOException {
    //Checks for invalid arguments.
    if (args.length == 0) {
      throw new IllegalArgumentException("need to specify decks used.");
    }
    if (args.length > 6) {
      throw new IllegalArgumentException("Too many arguments.");
    }
    SanguineController gameController = new SanguineFinalController(args);
    gameController.playGame();
  }
}
