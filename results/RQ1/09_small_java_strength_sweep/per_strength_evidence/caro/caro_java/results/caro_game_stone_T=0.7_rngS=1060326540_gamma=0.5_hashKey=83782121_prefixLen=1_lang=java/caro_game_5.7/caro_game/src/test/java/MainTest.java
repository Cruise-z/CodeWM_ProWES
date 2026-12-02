import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

public class MainTest {

  @Test
  public void testRowWinHorizontally() {
    Main.CaroGame caroGame = new Main.CaroGame(10);

    assertTrue(caroGame.play(0, 0));
    assertTrue(caroGame.play(1, 0));
    assertTrue(caroGame.play(0, 1));
    assertTrue(caroGame.play(1, 1));
    assertTrue(caroGame.play(0, 2));
    assertTrue(caroGame.play(1, 2));
    assertTrue(caroGame.play(0, 3));
    assertTrue(caroGame.play(1, 3));
    assertTrue(caroGame.play(0, 4));

    assertEquals(Character.valueOf('X'), caroGame.getWinner(), "Expected 'X' as the winner");
    assertFalse(caroGame.isDraw(), "Expected no draw");
    assertEquals(9, caroGame.getHistorySize(), "Expected 9 moves played");

    assertEquals('X', caroGame.getCell(0, 0));
    assertEquals('X', caroGame.getCell(0, 1));
    assertEquals('X', caroGame.getCell(0, 2));
    assertEquals('X', caroGame.getCell(0, 3));
    assertEquals('X', caroGame.getCell(0, 4));

    assertNull(caroGame.getCellValue(1, 0));
  }

  @Test
  public void testInvalidMoveInvariance() {
    Main.CaroGame caroGame = new Main.CaroGame(3);

    assertTrue(caroGame.play(0, 0));
    assertFalse(caroGame.play(0, 0));

    assertEquals(Character.valueOf('O'), caroGame.getCurrentPlayer(), "'O' should remain the next player due to an illegal play.");
    assertEquals(1, caroGame.getHistorySize(), "'X's single play should leave history at 1.");
    assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCell(0, 0)));
    assertNull(caroGame.getWinner(), "'X's single play should not result in winning the game");
  }

  @Test
  public void testMainEntrypoint() {
    assertDoesNotThrow(() -> Main.main(new String[0]), "Main method call should not throw any exceptions.");
  }

  @Test
  public void testReset() {
    Main.CaroGame caroGame = new Main.CaroGame(3);

    assertTrue(caroGame.play(0, 0));
    assertTrue(caroGame.play(1, 0));
    assertTrue(caroGame.play(2, 0));

    assertNull(caroGame.getWinner(), "'X's vertical win condition is yet to be met");
    assertEquals(3, caroGame.getHistorySize(), "'X's vertical win condition is yet to be met");
    assertEquals(Character.valueOf('O'), Character.valueOf(caroGame.getCell(1, 0)));

    caroGame.reset();

    assertNull(caroGame.getWinner(), "'X's vertical win condition is now irrelevant due to reset");
    assertEquals(0, caroGame.getHistorySize(), "'X's vertical win condition is now irrelevant due to reset");
    assertEquals(Character.valueOf(' '), Character.valueOf(caroGame.getCell(1, 0)));
    assertEquals(Character.valueOf('X'), Character.valueOf(caroGame.getCurrentPlayer()));

  }
}