package sanguine.controller;

import java.io.IOException;
import sanguine.model.SanguineModel;

/**
 * Interface for a SanguineController which is implemented in SanguineTextualController.
 */
public interface SanguineController {

  /**
   * Starts the game and keeps playing until the game can't be played anymore.
   *
   * @throws IllegalArgumentException If the model given is null.
   * @throws IOException              if anything is caught during the game's duration.
   */
  void playGame() throws IllegalArgumentException, IOException;
}
