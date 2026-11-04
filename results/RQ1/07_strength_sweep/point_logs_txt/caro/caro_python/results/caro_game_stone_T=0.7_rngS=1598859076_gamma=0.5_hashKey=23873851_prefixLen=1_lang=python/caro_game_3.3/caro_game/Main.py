"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win for player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The game instance in its final state after the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves: (row, col)
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - Win!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")