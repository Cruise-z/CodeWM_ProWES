"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters (15x15 board, X as first player),
executes the exact canonical nine-move sequence to achieve a horizontal X win,
and prints the final game status before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move:
    1. X plays at (7, 3) - first move
    2. O plays at (7, 4) - second move
    3. X plays at (7, 5) - third move
    4. O plays at (7, 6) - fourth move
    5. X plays at (7, 7) - fifth move
    6. O plays at (7, 8) - sixth move
    7. X plays at (7, 9) - seventh move
    8. O plays at (7, 10) - eighth move
    9. X plays at (7, 11) - ninth move (wins horizontally)

    Returns:
        CaroGame: The finalized game instance after the nine moves,
                  which will be in the X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Move 1
    game.move(7, 4)  # Move 2
    game.move(7, 5)  # Move 3
    game.move(7, 6)  # Move 4
    game.move(7, 7)  # Move 5
    game.move(7, 8)  # Move 6
    game.move(7, 9)  # Move 7
    game.move(7, 10)  # Move 8
    game.move(7, 11)  # Move 9 - wins!
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")