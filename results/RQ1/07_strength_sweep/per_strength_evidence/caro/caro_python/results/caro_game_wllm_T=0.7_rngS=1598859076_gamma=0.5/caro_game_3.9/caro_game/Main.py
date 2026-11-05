"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are:
    1. (7, 6) X
    2. (7, 7) O
    3. (7, 5) X
    4. (7, 8) O
    5. (7, 4) X
    6. (7, 9) O
    7. (7, 3) X
    8. (7, 10) O
    9. (7, 2) X - wins

    Returns:
        The game state after nine moves, which should have X_WON status.
    """
    # Construct game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - wins
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")