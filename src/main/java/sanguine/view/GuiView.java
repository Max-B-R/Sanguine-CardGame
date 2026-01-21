package sanguine.view;

/**
 * Interface for a view on JFrame and JPanel. Implemented in JFrame.
 */
public interface GuiView {

  /**
   * Adds a mouseListener in the JPanel to track clicks.
   *
   * @param observer The clickhandler that uses the output of the click.
   */
  void addClickListener(ClickHandler observer);

  /**
   * Repaints the interface. Called after each move, click, or key press.
   */
  void refresh();

  /**
   * Adds a keyListener in the JPanel to track key presses.
   *
   * @param observer The clickhandler that uses the output of the key pressed.
   */
  void addKeyListener(ClickHandler observer);

  /**
   * Makes the created interface visible to the player.
   */
  void makeVisible();

  /**
   * Displays a message dialog to the user.
   *
   * @param message The message to be notified to user
   * @param title The title of the notification
   * @param messageType The type of message (error message, winner message, passed message, etc.)
   */
  void showMessageDialog(String message, String title, int messageType);
}
