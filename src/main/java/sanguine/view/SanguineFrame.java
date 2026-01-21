package sanguine.view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import sanguine.model.PlayerColor;
import sanguine.model.ReadOnlySanguineModel;

/**
 * Implements the GUIView interface and extends the java given JFrame class.
 * Creates a general view based on JFrame for the player.
 */
public class SanguineFrame extends JFrame implements GuiView {

  private final SanguinePanel panel;

  /**
   * Initializes an instance of a SanguineFrame.
   * Sets the size of the board and creates a panel that edits the view.
   *
   * @param model A readonly version of the model so that the view can't change anything.
   */
  public SanguineFrame(ReadOnlySanguineModel model, PlayerColor playerColor) {
    super();
    int width = 750;
    int height = 900;
    setSize(width, height);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    panel = new SanguinePanel(model, playerColor, width, height);
    this.add(panel);
  }

  @Override
  public void addClickListener(ClickHandler observer) {
    panel.addClickListener(observer);
  }

  @Override
  public void refresh() {
    panel.repaint();
  }

  @Override
  public void addKeyListener(ClickHandler observer) {
    panel.addKeyListener(observer);
  }

  @Override
  public void showMessageDialog(String message, String title, int messageType) {
    JOptionPane.showMessageDialog(this, message, title, messageType);
  }

  @Override
  public void makeVisible() {
    setVisible(true);
  }

}
