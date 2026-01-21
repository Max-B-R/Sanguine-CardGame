package sanguine.view;

/**
 * Interface that tracks when a cell or card is clicked or a certain button is pressed.
 * For now (HW6), it only prints out the action in the console, rather than preforming it.
 */
public interface ClickHandler {

  /**
   * Reads what card is clicked from the hand and prints out that it was clicked.
   *
   * @param cardIndex Gives the card index read in the panel.
   */
  void handleCardClick(int cardIndex);

  /**
   * Reads what cell is clicked from the hand and prints out that it was clicked.
   *
   * @param row Row of cell clicked.
   * @param col Column of cell clicked.
   */
  void handleCellClick(int row, int col);

  /**
   * Reads if pass key (SHIFT) has been clicked.
   */
  void handlePass();

  /**
   * Reads if confirm key (ENTER) has been clicked. Only works if card and cell are clicked.
   *
   * @param clickedCardIndex The clicked card's index.
   * @param cellClickedRow The clicked cell's row.
   * @param cellClickedCol The clicked cell's column.
   */
  void handleConfirm(int clickedCardIndex, int cellClickedRow, int cellClickedCol);
}
