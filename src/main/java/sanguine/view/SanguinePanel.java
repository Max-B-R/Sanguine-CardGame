package sanguine.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JPanel;
import sanguine.model.Card;
import sanguine.model.Cell;
import sanguine.model.PlayerColor;
import sanguine.model.ReadOnlySanguineModel;

/**
 * Extends the Java given JPanel class to create a panel that edits the board's GUI view.
 */
public class SanguinePanel extends JPanel {

  private final ReadOnlySanguineModel model;
  private final int rows;
  private final int cols;
  private final int width;
  private final int height;
  private int clickedCardIndex;
  private int cellClickedRow;
  private int cellClickedCol;
  private final Color click;
  private MouseListener mouseListener;
  private KeyListener keyListener;
  private final PlayerColor playerColor;
  List<Card> drawnCards;

  /**
   * Initializes an instance of the SanguinePanel created for the SanguineFrame.
   *
   * @param model  Read only version of the model so that the view can't change anything.
   * @param width  Width of the board's view in pixels.
   * @param height Height of the board's view in pixels.
   */
  public SanguinePanel(ReadOnlySanguineModel model, PlayerColor playerColor,
                       int width, int height) {
    super();
    if (model == null) {
      throw new NullPointerException("Model is null");
    }
    this.playerColor = playerColor;
    this.model = model;
    rows = model.getBoard().size();
    cols = model.getBoard().getFirst().size();
    this.width = width;
    this.height = height;
    clickedCardIndex = -1;
    cellClickedRow = -1;
    cellClickedCol = -1;
    click = new Color(78, 177, 36, 128);
    setFocusable(true);
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;
    Font customFont = new Font("Serif", Font.BOLD, 15);
    g2d.setFont(customFont);
    if (PlayerColor.RED.equals(playerColor)) {
      drawnCards = model.getRedDrawnCards();
    } else if (PlayerColor.BLUE.equals(playerColor)) {
      drawnCards = model.getBlueDrawnCards();
    }
    drawGrid(g2d);
    drawCells(g2d);
    drawPoints(g2d);
    drawHand(g2d);
    g2d.dispose();
  }

  /**
   * Draws the grid lines of the board and squares for each cell.
   *
   * @param g2d The graphics object used to edit the view.
   */
  private void drawGrid(Graphics2D g2d) {
    int lineY = (height / 2) / rows;
    int lineX = width / (cols + 2);
    for (int i = 0; i < rows; i++) {
      for (int j = 1; j <= cols; j++) {
        g2d.setColor(new Color(101, 101, 101, 128));
        if (i == cellClickedRow && j - 1 == cellClickedCol) {
          g2d.setColor(click);
        }
        g2d.fillRect((lineX) * j + 4, (lineY) * i + 4, lineX - 4, lineY - 4);
      }
    }
    g2d.setColor(Color.black);

    for (int i = 0; i <= rows; i++) {
      g2d.fillRect(0, (lineY) * i, width, 4);
    }
    for (int i = 1; i < cols + 2; i++) {
      g2d.fillRect((lineX) * i, 0, 4, height / 2);
    }

  }

  /**
   * Draws the contents of each cell, be it pawns, cards, or nothing.
   *
   * @param g2d The graphics object used to edit the view.
   */
  private void drawCells(Graphics2D g2d) {
    //draw cells
    for (int i = 0; i < rows; i++) {
      int index = 0;
      for (Cell cell : model.getBoard().get(i)) {
        if (cell.getPlayerColor() != null) {
          if (cell.getPlayerColor().equals(PlayerColor.RED)) {
            g2d.setColor(new Color(161, 55, 55));
          } else if (cell.getPlayerColor().equals(PlayerColor.BLUE)) {
            g2d.setColor(new Color(77, 152, 253));
          }
        }
        index++;
        int minusY = (height / 2) / (rows * 2);
        int universalY = ((height / 2) / rows) * (i + 1) - minusY;
        int minusX = (width) / ((cols + 2) * 2);
        int universalX = (width / (cols + 2)) * (index) + minusX;
        if (cell.hasCard()) {
          g2d.drawString(cell.getCard().toBoardString(), universalX - minusX + 5, universalY);
        }

        if (cell.getPawns() > 0) {
          switch (cell.getPawns()) {
            case 1:
              g2d.fillOval(universalX - 10, universalY - 10, 20, 20);
              break;

            case 2:
              g2d.fillOval(universalX - 25, universalY - 10, 20, 20);
              g2d.fillOval(universalX + 5, universalY - 10, 20, 20);
              break;

            case 3:
              g2d.fillOval(universalX - 25, universalY + 5, 20, 20);
              g2d.fillOval(universalX + 5, universalY + 5, 20, 20);
              g2d.fillOval(universalX - 10, universalY - 25, 20, 20);
              break;

            default:
              break;
          }
        }
      }
    }

  }

  /**
   * Draws the points on the ends of each row for each player.
   *
   * @param g2d The graphics object used to edit the view.
   */
  private void drawPoints(Graphics2D g2d) {
    int uniY = (height / 2) / (rows);
    for (int i = 0; i < model.getRedPoints().size(); i++) {
      if (model.getRedPoints().get(i) > model.getBluePoints().get(i)) {
        g2d.setColor(new Color(255, 64, 64, 128));
        g2d.fillOval((width) / ((cols + 2) * 2) - 15,
                ((height / 2) / (rows * 2)) - 15 + i * uniY, 30, 30);
      }
      g2d.setColor(Color.black);
      g2d.drawString(String.valueOf(model.getRedPoints().get(i)),
              (width) / ((cols + 2) * 2) - 5,
              ((height / 2) / (rows * 2)) + 5 + i * uniY);
    }
    for (int i = 0; i < model.getBluePoints().size(); i++) {
      if (model.getRedPoints().get(i) < model.getBluePoints().get(i)) {
        g2d.setColor(new Color(77, 152, 253, 128));
        g2d.fillOval(width - ((width) / ((cols + 2) * 2)) - 15,
                ((height / 2) / (rows * 2)) - 15 + i * uniY, 30, 30);
      }
      g2d.setColor(Color.black);
      g2d.drawString(String.valueOf(model.getBluePoints().get(i)),
              width - ((width) / ((cols + 2) * 2)) - 5,
              ((height / 2) / (rows * 2)) + 5 + i * uniY);
    }
  }

  /**
   * Draws the hand of the given player.
   * This means the card backgrounds and the card contents.
   *
   * @param g2d The graphics object used to edit the view.
   */
  private void drawHand(Graphics2D g2d) {
    g2d.setColor(new Color(101, 101, 101, 128));
    g2d.fillRect(0, height / 2 + 25, width, height / 2 - 25);
    for (int i = 0; i < drawnCards.size(); i++) {
      if (i == clickedCardIndex) {
        g2d.setColor(click);
      } else {
        if (playerColor.equals(PlayerColor.RED)) {
          g2d.setColor(new Color(255, 64, 64, 128));
        } else if (playerColor.equals(PlayerColor.BLUE)) {
          g2d.setColor(new Color(77, 152, 253, 128));
        }
      }
      g2d.fillRect(i * width / (drawnCards.size()) + 10, height / 2 + 50,
              width / (drawnCards.size()) - 20, height / 2 - 80);
      g2d.setColor(Color.black);
      String[] cardFull = drawnCards.get(i).toString().split("\n");
      int indexX = i * width / (drawnCards.size());
      int indexY = height / 2 + 80;
      for (String card : cardFull) {
        Font handFont = new Font("Serif", Font.BOLD, 10);
        g2d.setFont(handFont);
        Font customFont = new Font("Serif", Font.BOLD, 15);
        g2d.setFont(customFont);
        g2d.drawString(card, indexX + 10, indexY);
        indexY += 15;
      }
    }
  }


  /**
   * Creates a mouseListener to track every input from mouse clicks.
   *
   * @param observer The clickhandler in charge of interpreting the mouse clicks.
   */
  public void addClickListener(ClickHandler observer) {

    this.addMouseListener(mouseListener = new MouseListener() {
      @Override
      public void mouseClicked(MouseEvent e) {
        if (model.getPlayer() != playerColor) {
          return;
        }
        if (e.getY() > height / 2 + 50) {
          for (int i = 0; i < drawnCards.size(); i++) {
            if (e.getX() > i * width / (drawnCards.size()) + 10
                    && e.getX() < ((i + 1) * width / (drawnCards.size())) - 20) {
              if (clickedCardIndex == i) {
                clickedCardIndex = -1;
              } else {
                clickedCardIndex = i;
              }
              observer.handleCardClick(clickedCardIndex);
            }
          }

        }
        int lineY = (height / 2) / rows;
        int lineX = width / (cols + 2);
        if (e.getY() < height / 2) {
          for (int i = 0; i < rows; i++) {
            for (int j = 1; j <= cols; j++) {
              if (e.getY() > (lineY) * i + 4 && e.getY() < (lineY) * (i + 1) - 4) {
                if (e.getX() > (lineX) * j + 4 && e.getX() < lineX * (j + 1) - 4) {
                  if (cellClickedCol == i && cellClickedRow == (j - 1)) {
                    cellClickedRow = -1;
                    cellClickedCol = -1;
                  } else {
                    cellClickedRow = i;
                    cellClickedCol = j - 1;
                  }
                  observer.handleCellClick(cellClickedRow, cellClickedCol);
                }
              }
            }
          }
        }
      }


      @Override
      public void mousePressed(MouseEvent e) {

      }

      @Override
      public void mouseReleased(MouseEvent e) {

      }

      @Override
      public void mouseEntered(MouseEvent e) {

      }

      @Override
      public void mouseExited(MouseEvent e) {

      }
    });
  }

  /**
   * Creates a keyListener to track every input from mouse clicks.
   *
   * @param observer The clickhandler in charge of interpreting the mouse clicks.
   */
  public void addKeyListener(ClickHandler observer) {
    requestFocusInWindow();
    this.addKeyListener(keyListener = new KeyListener() {
      @Override
      public void keyTyped(KeyEvent e) {
      }

      @Override
      public void keyPressed(KeyEvent e) {
        if (model.getPlayer() != playerColor) {
          return;
        }
        if (e.getKeyCode() == 16) {
          cellClickedRow = -1;
          cellClickedCol = -1;
          clickedCardIndex = -1;
          observer.handlePass();
        } else if (e.getKeyCode() == 10) {
          observer.handleConfirm(clickedCardIndex, cellClickedRow, cellClickedCol);
          clickedCardIndex = -1;
          cellClickedCol = -1;
          cellClickedRow = -1;
        }
      }

      @Override
      public void keyReleased(KeyEvent e) {
      }
    });
    requestFocusInWindow();
  }
}