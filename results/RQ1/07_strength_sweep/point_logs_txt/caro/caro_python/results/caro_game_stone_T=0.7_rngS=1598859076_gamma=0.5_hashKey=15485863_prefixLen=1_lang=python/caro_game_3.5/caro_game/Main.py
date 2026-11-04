"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence resulting in X win
    # Positions: (row, col) for a horizontal win starting at row 7, col 0
    moves: list[tuple[int, int]] = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")