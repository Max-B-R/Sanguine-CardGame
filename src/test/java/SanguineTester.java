import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import sanguine.model.BasicCard;
import sanguine.model.BasicCell;
import sanguine.model.Card;
import sanguine.model.Cell;
import sanguine.model.PlayerColor;


/**
 * Class for testing the Sanguine.
 * It is split up into testing each individual class.
 */
public class SanguineTester {

  /**
   * Class for testing the Sanguine.
   * * It is split up into testing each individual class.
   *
   * @throws IOException In case a test throws an error.
   */
  public SanguineTester() throws IOException {
  }

  /**
   * Begins the tests and wipes the slate clean.
   */
  @Before
  public void init() {
  }


  /**
   * TESTING BASIC CARD:
   * 1.
   */
  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionLowCost() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard("hi", -1, 1, influence, PlayerColor.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionLowValue() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard("hi", 2, -1, influence, PlayerColor.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionNoName() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard(null, 2, 1, influence, PlayerColor.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionBigInfluence() {
    boolean[][] influence = new boolean[6][5];
    for (int i = 0; i < 6; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard("hi", 2, 1, influence, PlayerColor.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionBigInfluenceJ() {
    boolean[][] influence = new boolean[5][6];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 6; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard("hi", 2, 1, influence, PlayerColor.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidConstructionNoInfluence() {
    Card card = new BasicCard("hi", 2, 1, null, PlayerColor.RED);
  }

  @Test
  public void testValidConstruction() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = true;
      }
    }
    Card card = new BasicCard("hi", 2, 1, influence, PlayerColor.RED);
    assertEquals("hi", card.getName());
    assertEquals(2, card.getCost());
    assertEquals(1, card.getValue());
    assertEquals(PlayerColor.RED, card.getColor());
    for (int i = 0; i < influence.length; i++) {
      for (int j = 0; j < influence[i].length; j++) {
        assertEquals(influence[i][j], card.getInfluence()[i][j]);
      }
    }
  }

  @Test
  public void testCardToString() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        if (i % 2 + j % 2 == 1) {
          influence[i][j] = true;
        } else {
          influence[i][j] = false;
        }
      }
    }
    Card card = new BasicCard("hi", 1, 2, influence, PlayerColor.RED);
    assertEquals("hi 1 2\nXIXIX\nIXIXI\nXICIX\nIXIXI\nXIXIX", card.toString());
  }

  @Test
  public void testCardToBlue() {
    boolean[][] influence = new boolean[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        if (j == 3) {
          influence[i][j] = true;
        } else {
          influence[i][j] = false;
        }
      }
    }
    Card card = new BasicCard("hi", 1, 2, influence, PlayerColor.RED);
    Card c2 = new BasicCard("hi", 1, 2, card.toBlue(), PlayerColor.BLUE);
    assertEquals("hi 1 2\nXIXXX\nXIXXX\nXICXX\nXIXXX\nXIXXX", c2.toString());
  }

  /**
   * Creates influence grid for testing.
   *
   * @return Boolean influence grid.
   */
  private boolean[][] createInfluence() {
    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    return influence;
  }

  /**
   * Creates an empty board for testing.
   *
   * @param rows Number of rows in board.
   * @param cols Number of columns in board.
   * @return empty board.
   */
  private List<List<Cell>> createEmptyBoard(int rows, int cols) {
    List<List<Cell>> board = new ArrayList<>();
    for (int i = 0; i < rows; i++) {
      List<Cell> row = new ArrayList<>();
      for (int j = 0; j < cols; j++) {
        row.add(new BasicCell());
      }
      board.add(row);
    }
    return board;
  }

}

