"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for X
    # Position: (7, 0) through (7, 8) - placing X pieces horizontally
    moves: List[tuple[int, int]] = [
        (7, 0),  # X first
        (6, 0),  # O second
        (7, 1),  # X third
        (6, 1),  # O fourth
        (7, 2),  # X fifth
        (6, 2),  # O sixth
        (7, 3),  # X seventh
        (6, 3),  # O eighth
        (7, 4),  # X ninth - completes five in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and get final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")