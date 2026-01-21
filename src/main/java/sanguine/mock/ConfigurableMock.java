//package sanguine.mock;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import sanguine.model.Card;
//import sanguine.model.Cell;
//import sanguine.model.PlayerColor;
//import sanguine.model.ReadOnlySanguineModel;
//
///**
// * This is a mock that can be configured to return values
// * for the legality of moves and scoring. This allows for testing
// * that strategies can make the correct decisions when only certain
// * moves are valid.
// */
//public class ConfigurableMock implements ReadOnlySanguineModel {
//  private final ReadOnlySanguineModel delegate;
//  private final Map<String, Boolean> legalityOverrides;
//  private final Map<Integer, Integer> redPointsOverrides;
//  private final Map<Integer, Integer> bluePointsOverrides;
//  private PlayerColor playerOverride;
//  private List<Card> cardsOverride;
//  private List<List<Cell>> boardOverride;
//
//  /**
//   * Initializes an instance of a ConfigurableMock that
//   * changes the model in order to test effectively.
//   *
//   * @param delegate wraps around model
//   */
//  public ConfigurableMock(ReadOnlySanguineModel delegate) {
//    this.delegate = delegate;
//    this.legalityOverrides = new HashMap<>();
//    this.redPointsOverrides = new HashMap<>();
//    this.bluePointsOverrides = new HashMap<>();
//    this.playerOverride = null;
//    this.cardsOverride = null;
//    this.boardOverride = null;
//  }
//
//  /**
//   * Makes the mock record that a specific move is legal or illegal.
//   *
//   * @param cardName the name of the card
//   * @param row      specifically row coordinate
//   * @param col      specifically column coordinate
//   * @param isLegal  whether the move should be reported as legal or illegal
//   */
//  public void setMoveLegality(String cardName, int row, int col, boolean isLegal) {
//    legalityOverrides.put(cardName + ":" + row + ":" + col, isLegal);
//  }
//
//  /**
//   * Makes the mock record a specific row score for red player.
//   *
//   * @param row    the row index
//   * @param points the points to record
//   */
//  public void setRedRowPoints(int row, int points) {
//    redPointsOverrides.put(row, points);
//  }
//
//  /**
//   * Makes the mock record a specific row score for blue player.
//   *
//   * @param row    the row index
//   * @param points the points to record
//   */
//  public void setBlueRowPoints(int row, int points) {
//    bluePointsOverrides.put(row, points);
//  }
//
//  /**
//   * Override which player is current.
//   */
//  public void setCurrentPlayer(PlayerColor player) {
//    this.playerOverride = player;
//  }
//
//  /**
//   * Override the hand of cards.
//   */
//  public void setDrawnCards(List<Card> cards) {
//    this.cardsOverride = new ArrayList<>(cards);
//  }
//
//  /**
//   * Override the board state.
//   */
//  public void setBoard(List<List<Cell>> board) {
//    this.boardOverride = board;
//  }
//
//  @Override
//  public PlayerColor getPlayer() {
//    return playerOverride != null ? playerOverride : delegate.getPlayer();
//  }
//
//  @Override
//  public List<List<Cell>> getBoard() {
//    return boardOverride != null ? boardOverride : delegate.getBoard();
//  }
//
//  @Override
//  public List<Card> getDrawnCards() {
//    return cardsOverride != null ? cardsOverride : delegate.getDrawnCards();
//  }
//
//  @Override
//  public boolean isGameOver() {
//    return delegate.isGameOver();
//  }
//
//  @Override
//  public List<Integer> getRedPoints() {
//    if (redPointsOverrides.isEmpty()) {
//      return delegate.getRedPoints();
//    }
//    List<Integer> points = new ArrayList<>(delegate.getRedPoints());
//    for (Map.Entry<Integer, Integer> entry : redPointsOverrides.entrySet()) {
//      if (entry.getKey() < points.size()) {
//        points.set(entry.getKey(), entry.getValue());
//      }
//    }
//    return points;
//  }
//
//  /**
//   * Gets the points of the blue player.
//   *
//   * @return the integer list of blue points
//   */
//  @Override
//  public List<Integer> getBluePoints() {
//    return List.of();
//  }
//
//  @Override
//  public List<Integer> currentPoints() {
//    return delegate.currentPoints();
//  }
//
//  @Override
//  public boolean isMoveLegal(String name, int row, int col) {
//    String key = name + ":" + ":" + col;
//    if (legalityOverrides.containsKey(key)) {
//      return legalityOverrides.get(key);
//    }
//    return delegate.isMoveLegal(name, row, col);
//  }
//}
