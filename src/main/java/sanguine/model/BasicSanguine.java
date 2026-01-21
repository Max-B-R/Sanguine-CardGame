package sanguine.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Initializes a model of the game Sanguine using the SanguineModel interface.
 * Holds a blueDeck and a redDeck with each player's deck.
 * redDrawn and blueDrawn represent the hands of each player (the top n cards).
 * Holds a gameBoard grid that holds cells.
 * Boolean is gameOn checks if the game is still going.
 * current checks the color of the player whose turn it is.
 * passes holds how many passes in a row there's been (2 or more and the game ends).
 * redPoints and bluePoints hold the amount of points in each row each player has.
 */
public class BasicSanguine implements SanguineModel {

  private List<Card> blueDeck;
  private List<Card> redDeck;
  private List<Card> redDrawn;
  private List<Card> blueDrawn;
  private boolean isGameOn;
  private int passes;

  //INVARIANT: board must always be a rectangle grid with same rows and columns.
  private List<List<Cell>> gameBoard;
  //INVARIANT: player must always be either red or blue, never null.
  private PlayerColor current;

  private List<Integer> redPoints;
  private List<Integer> bluePoints;

  /**
   * Public Constructor for a model of Sanguine. Constructed in Sanguine Class.
   *
   * @param redDeck  the deck for the red player.
   * @param blueDeck the deck for the blue player.
   * @param boardRow the height of the board (how many rows).
   * @param boardCol the length of the board (how many columns).
   * @param handSize the size of the hand / drawn cards
   *                 (Must be less than or equal to 1/3 of total hand).
   * @param shuffle  If the decks should be shuffled or not.
   */
  public BasicSanguine(List<Card> redDeck, List<Card> blueDeck, int boardRow,
                       int boardCol, int handSize, boolean shuffle) {
    //Initializes on attributes of the model.
    this.redDeck = new ArrayList<>(redDeck);
    this.blueDeck = new ArrayList<>(blueDeck);
    passes = 0;
    redDrawn = new ArrayList<>();
    blueDrawn = new ArrayList<>();
    for (int i = 0; i < handSize; i++) {
      blueDrawn.add(this.blueDeck.removeFirst());
      redDrawn.add(this.redDeck.removeFirst());
    }
    gameBoard = new ArrayList<>();
    if (shuffle) {
      //Shuffles if shuffle is true.
      Collections.shuffle(redDeck);
      Collections.shuffle(blueDeck);
    }
    gameBoard = createBoard(boardRow, boardCol);
    redPoints = new ArrayList<>();
    bluePoints = new ArrayList<>();
    isGameOn = true;
    //Red always starts.
    current = PlayerColor.RED;
    calcPoints();
  }

  /**
   * Initializer for a readOnly version of the model.
   *
   * @param drawn      current drawn cards.
   * @param current    current player color.
   * @param gameBoard  current board.
   * @param redPoints  current points of red player.
   * @param bluePoints current points of blue player.
   */
  public BasicSanguine(List<Card> drawn,
                       PlayerColor current, List<List<Cell>> gameBoard,
                       List<Integer> redPoints, List<Integer> bluePoints) {
    isGameOn = true;
    this.current = current;
    if (current == PlayerColor.RED) {
      redDrawn = new ArrayList<>(drawn);
    } else {
      blueDrawn = new ArrayList<>(drawn);
    }
    this.gameBoard = new ArrayList<>(gameBoard);
    this.redPoints = new ArrayList<>(redPoints);
    this.bluePoints = new ArrayList<>(bluePoints);
  }

  @Override
  public List<List<Cell>> createBoard(int rows, int cols) {
    List<List<Cell>> board = new ArrayList<>();
    for (int i = 0; i < rows; i++) {
      board.add(new ArrayList<>());
      for (int j = 0; j < cols; j++) {
        board.get(i).add(new BasicCell());
        if (j == 0) {
          //Every cell on the left side starts with 1 red pawn.
          board.get(i).get(j).addPawns(1);
          board.get(i).get(j).setPlayerColor(PlayerColor.RED);
        }
        if (j == cols - 1) {
          //Every cell on the right side starts with 1 blue pawn.
          board.get(i).get(j).addPawns(1);
          board.get(i).get(j).setPlayerColor(PlayerColor.BLUE);
        }
      }
    }
    return board;
  }

  @Override
  public PlayerColor getPlayer() {
    return current;
  }

  @Override
  public void switchPlayer() {
    if (!isGameOn) {
      throw new IllegalStateException("Game is not on.");
    }
    //After every turn, switchPlayer() is enacted, which is why it calls calcPoints().
    calcPoints();
    if (current.equals(PlayerColor.RED)) {
      current = PlayerColor.BLUE;
    } else {
      current = PlayerColor.RED;
    }
  }

  @Override
  public boolean placeCard(String name, int row, int col) {
    if (!isGameOn) {
      throw new IllegalStateException("Game is not on.");
    }
    if (isMoveLegal(name, row, col)) {
      if (current.equals(PlayerColor.RED)) {
        for (Card card : redDrawn) {
          if (card.getName().equalsIgnoreCase(name)) {
            passes = 0;
            gameBoard.get(row).get(col).placeCard(card);
            card.cardPlace(row, col);
            setInfluence(row - 2, col - 2, card);
            redDrawn.remove(card);
            if (!redDeck.isEmpty()) {
              redDrawn.add(redDeck.removeFirst());
            }
            switchPlayer();
            return true;
          }
        }
        //Checks through blue deck if blue player's turn
      } else {
        for (Card card : blueDrawn) {
          if (card.getName().equalsIgnoreCase(name)) {
            passes = 0;
            gameBoard.get(row).get(col).placeCard(card);
            card.cardPlace(row, col);
            setInfluence(row - 2, col - 2, card);
            blueDrawn.remove(card);
            if (!blueDeck.isEmpty()) {
              blueDrawn.add(blueDeck.removeFirst());
            }
            switchPlayer();
            return true;
          }
        }
      }
    }
    //Method was too long so abstracted rest into playCard().
    return false;
  }

  @Override
  public void setInfluence(int row, int col, Card card) {
    //Checks through every cell in card's influence grid for influence.
    for (int i = row; i < row + 5; i++) {
      for (int j = col; j < col + 5; j++) {
        if (i >= 0 && i < gameBoard.size() && j >= 0 && j < gameBoard.get(i).size()) {
          if (card.hasInfluence(i, j)) {
            if (gameBoard.get(i).get(j).getPlayerColor() == current) {
              //If card does have influence on the cell with the same color, a pawn is added.
              gameBoard.get(i).get(j).addPawns(1);
            } else if (gameBoard.get(i).get(j).getPlayerColor() == null) {
              //If card does have influence on the cell with no color,
              // a pawn is added and the color is set to the card's color.
              gameBoard.get(i).get(j).setPlayerColor(current);
              gameBoard.get(i).get(j).addPawns(1);
            } else {
              //If card does have influence on the cell with a different color,
              // the cell is set to the card's color.
              gameBoard.get(i).get(j).setPlayerColor(current);
            }


          }
        }
      }
    }
  }

  @Override
  public void pass() {
    if (!isGameOn) {
      throw new IllegalStateException("Game is not on.");
    }
    passes++;
    if (passes >= 2) {
      //Game ends if more than two passes are played in a row.
      isGameOn = false;
    } else {
      switchPlayer();
    }

  }

  @Override
  public List<List<Cell>> getBoard() {
    return gameBoard;
  }

  @Override
  public List<Card> getBlueDrawnCards() {
    return blueDrawn;
  }

  @Override
  public List<Card> getRedDrawnCards() {
    return redDrawn;
  }

  @Override
  public boolean isGameOver() {
    if (passes >= 2) {
      isGameOn = false;
      return true;
    }
    //Checks if any card in either player's hand can be played.
    for (int i = 0; i < gameBoard.size(); i++) {
      for (int j = 0; j < gameBoard.get(i).size(); j++) {
        if (!gameBoard.get(i).get(j).hasCard()) {
          for (Card card : redDrawn) {
            if (card.getCost() <= gameBoard.get(i).get(j).getPawns()) {
              isGameOn = true;
              return false;
            }
          }
          for (Card card : blueDrawn) {
            if (card.getCost() <= gameBoard.get(i).get(j).getPawns()) {
              isGameOn = true;
              return false;
            }
          }
        }
      }
    }
    //If no cards can be played:
    isGameOn = false;
    return true;
  }

  @Override
  public List<Integer> getRedPoints() {
    return redPoints;
  }

  @Override
  public List<Integer> getBluePoints() {
    return bluePoints;
  }

  @Override
  public List<Integer> currentPoints() {
    int red = 0;
    int blue = 0;
    for (int i = 0; i < gameBoard.size(); i++) {
      //Only get the points for a row if you had more points in that row.
      if (redPoints.get(i) > bluePoints.get(i)) {
        red += redPoints.get(i);
      } else if (redPoints.get(i) < bluePoints.get(i)) {
        blue += bluePoints.get(i);
      }
    }
    List<Integer> points = new ArrayList<>();
    points.add(red);
    points.add(blue);
    return points;
  }

  /**
   * Runs every turn to calculate the current points of each character.
   */
  public void calcPoints() {
    //Is run after every turn, so most clear last turn's points.
    redPoints.clear();
    bluePoints.clear();
    for (int i = 0; i < gameBoard.size(); i++) {
      int red = 0;
      int blue = 0;
      for (int j = 0; j < gameBoard.get(i).size(); j++) {
        if (getBoard().get(i).get(j).hasCard()) {
          //If there are cards, adds up value of each one for each color
          if (gameBoard.get(i).get(j).getPlayerColor() == PlayerColor.RED) {
            red += gameBoard.get(i).get(j).getCard().getValue();
          } else {
            blue += gameBoard.get(i).get(j).getCard().getValue();
          }
        }
      }
      redPoints.add(red);
      bluePoints.add(blue);
    }
  }

  @Override
  public boolean isMoveLegal(String name, int row, int col) {
    //Checks for invalid inputs.
    if (row < 0 || row >= gameBoard.size()) {
      return false;
    }
    if (col < 0 || col >= gameBoard.get(row).size()) {
      return false;
    }
    if (gameBoard.get(row).get(col).hasCard()) {
      return false;
    }
    if (current.equals(PlayerColor.RED)) {
      for (Card card : redDrawn) {
        if (card.getName().equalsIgnoreCase(name)) {
          if (card.getColor().equals(gameBoard.get(row).get(col).getPlayerColor())) {
            if (gameBoard.get(row).get(col).getPawns() >= card.getCost()) {
              return true;
            }
          }
        }
      }
      //Checks through blue deck if blue player's turn
    } else {
      for (Card card : blueDrawn) {
        if (card.getName().equalsIgnoreCase(name)) {
          if (card.getColor().equals(gameBoard.get(row).get(col).getPlayerColor())) {
            if (gameBoard.get(row).get(col).getPawns() >= card.getCost()) {
              return true;
            }
          }
        }
      }
    }
    //If no card can be placed, returns false.
    return false;
  }

}
