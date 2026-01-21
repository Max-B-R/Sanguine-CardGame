//package sanguine.mock;
//
//import java.util.ArrayList;
//import java.util.List;
//import sanguine.model.Card;
//import sanguine.model.Cell;
//import sanguine.model.PlayerColor;
//import sanguine.model.ReadOnlySanguineModel;
//
///**
// * Mock model that records a transcript of all
// * the method calls. This is used to verify that
// * the strategies check coordinates in the correct
// * order (top to bottom, left to right). Uses a decorator
// * pattern to record each method call. All methods record
// * that it was called, call the real model (ReadOnlySanguineModel),
// * and return the real answer.
// */
//public class RecordMethodMock implements ReadOnlySanguineModel {
//  private final List<String> transcript;
//  private final ReadOnlySanguineModel delegate;
//
//  /**
//   * Initializes an instance of RecordMethod Mock.
//   *
//   * @param delegate wraps around real model
//   */
//  public RecordMethodMock(ReadOnlySanguineModel delegate) {
//    this.transcript = new ArrayList<>(); // transcribes what model does
//    this.delegate = delegate; // wraps around real model
//  }
//
//  /**
//   * Gets the transcript of all method calls.
//   *
//   * @return list of method calls as strings
//   */
//  public List<String> getTranscript() {
//    return new ArrayList<>(transcript); // returns a copy
//  }
//
//  /**
//   * Clears the transcript.
//   */
//  public void clearTranscript() {
//    transcript.clear();
//  }
//
//  /**
//   * Returns the transcript as a single string.
//   *
//   * @return the transcript as a single string.
//   */
//  public String getTranscriptAsString() {
//    StringBuilder sb = new StringBuilder();
//    for (String entry : transcript) {
//      sb.append(entry).append("\n");
//    }
//    return sb.toString();
//  }
//
//  @Override
//  public PlayerColor getPlayer() {
//    transcript.add("getPlayer()");
//    return delegate.getPlayer();
//  }
//
//  @Override
//  public List<List<Cell>> getBoard() {
//    transcript.add("getBoard()");
//    return delegate.getBoard();
//  }
//
//  @Override
//  public List<Card> getDrawnCards() {
//    transcript.add("getDrawnCards()");
//    return delegate.getDrawnCards();
//  }
//
//  @Override
//  public boolean isGameOver() {
//    transcript.add("isGameOver()");
//    return delegate.isGameOver();
//  }
//
//  @Override
//  public List<Integer> getRedPoints() {
//    transcript.add("getRedPoints()");
//    return delegate.getRedPoints();
//  }
//
//  @Override
//  public List<Integer> getBluePoints() {
//    transcript.add("getBluePoints()");
//    return delegate.getBluePoints();
//  }
//
//  @Override
//  public List<Integer> currentPoints() {
//    transcript.add("currentPoints()");
//    return delegate.currentPoints();
//  }
//
//  @Override
//  public boolean isMoveLegal(String name, int row, int col) {
//    transcript.add("isMoveLegal(" + name + ", " + row + ", " + col + ")");
//    return delegate.isMoveLegal(name, row, col);
//  }
//}
