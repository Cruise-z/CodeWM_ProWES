"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for X
    # This sequence places X stones in a horizontal line
    moves: List[tuple[int, int]] = [
        (7, 5),  # X first
        (8, 5),  # O second
        (7, 6),  # X third
        (8, 6),  # O fourth
        (7, 7),  # X fifth
        (8, 7),  # O sixth
        (7, 8),  # X seventh
        (8, 8),  # O eighth
        (7, 9),  # X ninth - completes five in a row horizontally, X wins
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")