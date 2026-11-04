"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    The board is 15x15 with Player X starting first.

    Returns:
        The final CaroGame instance after nine moves.
    """
    # Create a new game with default settings
    game: Final[CaroGame] = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence to create a horizontal win for X
    # These are hardcoded coordinates for a reproducible test case
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - this should result in a win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")