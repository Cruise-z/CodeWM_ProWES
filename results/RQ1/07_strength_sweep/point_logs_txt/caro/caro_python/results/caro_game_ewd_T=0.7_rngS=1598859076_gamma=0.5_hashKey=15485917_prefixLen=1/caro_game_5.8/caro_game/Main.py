"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board setup is:
    Row 7: X . . . . . . . . . . . . . .
    Row 8: . . . . . . . . . . . . . . .

    The moves proceed horizontally from (7, 0) to (7, 8), placing X stones.
    After the eighth move, the board looks like:
    Row 7: X X X X X . . . . . . . . . .
    Row 8: . . . . . . . . . . . . . . .

    On the ninth move, placing X at (7, 4) would create a win, but placement at
    (7, 4) would already have an X. Thus, the real canonical moves go:
    1. (7, 0) X
    2. (8, 0) O - fill the column vertically
    3. (7, 1) X
    4. (8, 1) O - fill the column vertically
    5. (7, 2) X
    6. (8, 2) O - fill the column vertically
    7. (7, 3) X
    8. (8, 3) O - fill the column vertically
    9. (7, 4) X - horizontal 5-line wins for X
    This is a simple but valid sequence to demonstrate a win condition.

    Returns:
        The Game state with final status X_WON and single print output.
    """
    game = CaroGame(size=15, first_player=Player.X)
    # Execute canonical moves: horizontal X wins at 5-in-a-row
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O - fills column 0
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O - fills column 1
    game.move(7, 2)  # Player X
    game.move(8, 2)  # Player O - fills column 2
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O - fills column 3
    game.move(7, 4)  # Player X - horizontal 5-line wins for X!
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")