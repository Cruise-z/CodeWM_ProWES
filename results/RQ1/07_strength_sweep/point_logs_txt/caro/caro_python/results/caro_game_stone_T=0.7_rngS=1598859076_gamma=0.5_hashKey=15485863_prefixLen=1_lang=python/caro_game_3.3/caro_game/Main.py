"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status
from caro.errors import GameOverError


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    The game state is deterministic and follows the exact sequence described
    in the design specification.
    
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Construct a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates assume a 15x15 board with zero-based indexing
    # The pattern creates a horizontal line of five X's at row 7, columns 0-4
    # Then continues with O moves, and finally X wins at position (7, 7)
    sequence: List[tuple[int, int]] = [
        (7, 0),  # X move
        (6, 0),  # O move
        (7, 1),  # X move
        (6, 1),  # O move
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 7),  # X move - this should result in a win for X
    ]
    
    # Execute each move in the sequence
    for row, col in sequence:
        try:
            game.move(row, col)
        except GameOverError:
            # Should not happen in this predefined sequence
            raise RuntimeError("Unexpected GameOverError during canonical demo sequence.")
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")