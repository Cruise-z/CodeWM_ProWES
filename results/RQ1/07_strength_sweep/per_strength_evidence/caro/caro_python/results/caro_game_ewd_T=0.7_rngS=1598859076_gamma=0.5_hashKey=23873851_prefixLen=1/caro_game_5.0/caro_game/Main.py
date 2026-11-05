"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize game with default settings (15x15 board, X starts)
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal winning sequence
    # Each move places an X, starting at row 7, col 3 (index-based)
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - wins horizontally
    ]

    # Execute each move
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print final game status as required
    print(f"Status: {final_game.status().value}")